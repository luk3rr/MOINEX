/*
 * Filename: McpCallExecutor.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp

import com.fasterxml.jackson.databind.JsonNode
import jakarta.persistence.EntityExistsException
import jakarta.persistence.EntityNotFoundException
import org.moinex.common.ClockProvider
import org.moinex.dataexchange.imports.ImportExecutionException
import org.moinex.dataexchange.spec.DataExchangeException
import org.moinex.exception.MoinexException
import org.moinex.mcp.tools.McpArgs
import org.moinex.mcp.tools.McpTool
import org.moinex.mcp.tools.McpToolException
import org.moinex.mcp.write.McpWriteRunner
import org.moinex.model.mcp.McpCallOutcome
import org.moinex.service.NotificationService
import org.moinex.service.mcp.McpAuditService
import org.slf4j.LoggerFactory
import org.springframework.dao.DataIntegrityViolationException
import org.springframework.stereotype.Component
import org.springframework.transaction.PlatformTransactionManager
import org.springframework.transaction.support.TransactionTemplate

data class McpCallResult(
    val text: String,
    val isError: Boolean,
)

/** Runs one tool call: checks the arguments, applies the read-only mode, runs it and records what happened. */
@Component
class McpCallExecutor(
    transactionManager: PlatformTransactionManager,
    private val auditService: McpAuditService,
    private val notificationService: NotificationService,
    private val clockProvider: ClockProvider,
    private val writeRunner: McpWriteRunner,
) {
    private val logger = LoggerFactory.getLogger(McpCallExecutor::class.java)
    private val transaction = TransactionTemplate(transactionManager)

    fun execute(
        tool: McpTool,
        arguments: JsonNode,
        readOnly: Boolean,
    ): McpCallResult {
        if (readOnly && tool.writes) {
            return failure(
                tool,
                McpCallOutcome.REFUSED,
                "READ_ONLY",
                "The server is in read-only mode. The user can change it in MOINEX, Settings, MCP server.",
            )
        }
        return try {
            checkArgumentNames(tool, arguments)
            if (tool.writes) {
                val written = writeRunner.run(tool, arguments)
                audit(tool, McpCallOutcome.OK, dryRun = written.dryRun, changesJson = written.changesJson)
                McpCallResult(written.json, isError = false)
            } else {
                val value = read(tool, McpArgs(arguments))
                audit(tool, McpCallOutcome.OK)
                McpCallResult(McpJson.write(value), isError = false)
            }
        } catch (e: McpToolException) {
            failure(tool, McpCallOutcome.ERROR, e.code, e.message.orEmpty())
        } catch (e: IllegalArgumentException) {
            failure(tool, McpCallOutcome.ERROR, "VALIDATION_ERROR", e.message.orEmpty())
        } catch (e: IllegalStateException) {
            failure(tool, McpCallOutcome.ERROR, "VALIDATION_ERROR", e.message.orEmpty())
        } catch (e: NoSuchElementException) {
            failure(tool, McpCallOutcome.ERROR, "NOT_FOUND", e.message.orEmpty())
        } catch (e: EntityNotFoundException) {
            failure(tool, McpCallOutcome.ERROR, "NOT_FOUND", e.message.orEmpty())
        } catch (e: EntityExistsException) {
            failure(tool, McpCallOutcome.ERROR, "VALIDATION_ERROR", e.message.orEmpty())
        } catch (e: ImportExecutionException) {
            failure(tool, McpCallOutcome.ERROR, "VALIDATION_ERROR", e.message.orEmpty())
        } catch (e: DataExchangeException) {
            failure(tool, McpCallOutcome.ERROR, "VALIDATION_ERROR", e.message.orEmpty())
        } catch (e: MoinexException) {
            failure(tool, McpCallOutcome.ERROR, "VALIDATION_ERROR", e.message.orEmpty())
        } catch (e: DataIntegrityViolationException) {
            failure(tool, McpCallOutcome.ERROR, "VALIDATION_ERROR", e.mostSpecificCause.message.orEmpty())
        } catch (e: Exception) {
            logger.warn("MCP tool {} failed", tool.name, e)
            failure(tool, McpCallOutcome.ERROR, "INTERNAL_ERROR", e.message ?: e.javaClass.simpleName)
        }
    }

    /**
     * Reads run inside a transaction that is always rolled back, so that related records load and nothing a service
     * computes or caches along the way is written.
     */
    private fun read(
        tool: McpTool,
        args: McpArgs,
    ): Any {
        if (!tool.transactional) return McpJson.plain(tool.handler(args))!!
        return notificationService.withoutNotifications {
            transaction.execute { status ->
                status.setRollbackOnly()
                McpJson.plain(tool.handler(args))
            }!!
        }
    }

    private fun checkArgumentNames(
        tool: McpTool,
        arguments: JsonNode,
    ) {
        val known = (tool.inputSchema["properties"] as? Map<*, *>)?.keys.orEmpty()
        val unknown =
            arguments
                .fieldNames()
                .asSequence()
                .filterNot { it in known }
                .toList()
        if (unknown.isNotEmpty()) {
            throw McpToolException(
                "Unknown argument(s): ${unknown.joinToString()}. Accepted: ${known.joinToString().ifEmpty { "none" }}",
            )
        }
    }

    private fun failure(
        tool: McpTool,
        outcome: McpCallOutcome,
        code: String,
        message: String,
    ): McpCallResult {
        audit(tool, outcome, "$code: $message")
        return McpCallResult("$code: $message", isError = true)
    }

    private fun audit(
        tool: McpTool,
        outcome: McpCallOutcome,
        message: String? = null,
        dryRun: Boolean = false,
        changesJson: String? = null,
    ) {
        runCatching {
            auditService.record(tool.name, outcome, tool.writes, dryRun, message, changesJson)
        }.onFailure { logger.warn("Could not record the MCP call at {}: {}", clockProvider.now(), it.message) }
    }
}
