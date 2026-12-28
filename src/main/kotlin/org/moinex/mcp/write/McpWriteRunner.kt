/*
 * Filename: McpWriteRunner.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp.write

import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.node.ObjectNode
import jakarta.persistence.EntityManager
import org.moinex.common.ClockProvider
import org.moinex.mcp.McpJson
import org.moinex.mcp.tools.McpArgs
import org.moinex.mcp.tools.McpTool
import org.moinex.mcp.tools.McpToolException
import org.moinex.service.NotificationService
import org.springframework.context.ApplicationEventPublisher
import org.springframework.stereotype.Component
import org.springframework.transaction.PlatformTransactionManager
import org.springframework.transaction.support.TransactionTemplate
import java.time.LocalDateTime

/** Published after a write of the MCP server is committed, so that the open screen can be refreshed. */
class McpDataChangedEvent(
    val tool: String,
)

data class McpWriteResult(
    val json: String,
    val dryRun: Boolean,
    val changesJson: String?,
)

/**
 * Runs the tools that change data. A dry run executes the real operation inside a transaction and rolls it back, so
 * the preview follows exactly the rules of the app. Tools that reach the internet or files run outside a transaction. Destructive tools require a confirmation, and a repeated
 * idempotency key returns the first answer without doing the operation again.
 */
@Component
class McpWriteRunner(
    transactionManager: PlatformTransactionManager,
    private val entityManager: EntityManager,
    private val recorder: McpChangeRecorder,
    private val notificationService: NotificationService,
    private val eventPublisher: ApplicationEventPublisher,
    private val clockProvider: ClockProvider,
) {
    private class Remembered(
        val fingerprint: String,
        val result: McpWriteResult,
        val at: LocalDateTime,
    )

    private val transaction = TransactionTemplate(transactionManager)
    private val remembered = LinkedHashMap<String, Remembered>()

    @Synchronized
    fun run(
        tool: McpTool,
        arguments: JsonNode,
    ): McpWriteResult {
        val args = McpArgs(arguments)
        val dryRun = args.boolean(DRY_RUN) == true
        val key = args.string(IDEMPOTENCY_KEY)?.takeIf { it.isNotBlank() && !dryRun }
        val fingerprint = fingerprint(tool, arguments)

        if (dryRun && !tool.transactional) throw McpToolException("${tool.name} has no dry run")

        key?.let { replay(it, fingerprint) }?.let { return it }

        if (tool.destructive && !dryRun && args.boolean(CONFIRM) != true) {
            val preview =
                if (tool.transactional) {
                    execute(tool, args, dryRun = true).json
                } else {
                    tool.preview?.let { McpJson.write(it(args)) } ?: "none"
                }
            throw McpToolException(
                "${tool.name} cannot be undone. Show the user this preview and repeat the call with " +
                    "\"confirm\": true if they agree. Preview: $preview",
                "CONFIRMATION_REQUIRED",
            )
        }

        val result = if (tool.transactional) execute(tool, args, dryRun) else executeOutsideTransaction(tool, args)
        key?.let { remembered[it] = Remembered(fingerprint, result, clockProvider.now()) }
        if (!dryRun) eventPublisher.publishEvent(McpDataChangedEvent(tool.name))
        return result
    }

    private fun execute(
        tool: McpTool,
        args: McpArgs,
        dryRun: Boolean,
    ): McpWriteResult {
        val operation = {
            transaction.execute { status ->
                val (value, changes) =
                    recorder.record {
                        val value = tool.handler(args)
                        entityManager.flush()
                        McpJson.plain(value)
                    }
                if (dryRun) status.setRollbackOnly()
                val answer = linkedMapOf("dryRun" to dryRun, "result" to value, "changes" to changes)
                McpWriteResult(
                    json = McpJson.write(McpJson.plain(answer)),
                    dryRun = dryRun,
                    changesJson = changes.takeIf { it.isNotEmpty() }?.let { McpJson.write(McpJson.plain(it)) },
                )
            }!!
        }
        return if (dryRun) notificationService.withoutNotifications { operation() } else operation()
    }

    private fun executeOutsideTransaction(
        tool: McpTool,
        args: McpArgs,
    ): McpWriteResult {
        val answer = linkedMapOf("dryRun" to false, "result" to McpJson.plain(tool.handler(args)))
        return McpWriteResult(McpJson.write(answer), dryRun = false, changesJson = null)
    }

    private fun replay(
        key: String,
        fingerprint: String,
    ): McpWriteResult? {
        val limit = clockProvider.now().minusMinutes(REMEMBER_MINUTES)
        remembered.values.removeIf { it.at.isBefore(limit) }
        val previous = remembered[key] ?: return null
        if (previous.fingerprint != fingerprint) {
            throw McpToolException(
                "This idempotencyKey was already used for a different call. Use a new key.",
                "IDEMPOTENCY_CONFLICT",
            )
        }
        return previous.result.copy(json = previous.result.json.replaceFirst("{", "{\"replayed\":true,"))
    }

    private fun fingerprint(
        tool: McpTool,
        arguments: JsonNode,
    ): String {
        val relevant = (arguments.deepCopy<JsonNode>() as? ObjectNode)?.remove(CONTROL_ARGUMENTS) ?: arguments
        return "${tool.name}:$relevant"
    }

    companion object {
        const val DRY_RUN = "dryRun"
        const val CONFIRM = "confirm"
        const val IDEMPOTENCY_KEY = "idempotencyKey"
        private val CONTROL_ARGUMENTS = listOf(DRY_RUN, CONFIRM, IDEMPOTENCY_KEY)
        private const val REMEMBER_MINUTES = 10L
    }
}
