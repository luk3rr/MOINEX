/*
 * Filename: McpAuditService.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.service.mcp

import org.moinex.common.ClockProvider
import org.moinex.common.constant.Constants
import org.moinex.model.mcp.McpCall
import org.moinex.model.mcp.McpCallOutcome
import org.moinex.repository.mcp.McpCallRepository
import org.springframework.data.domain.PageRequest
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

/** The record of what was asked to the MCP server, kept for [RETENTION_DAYS] days. */
@Service
class McpAuditService(
    private val repository: McpCallRepository,
    private val clockProvider: ClockProvider,
) {
    companion object {
        const val RETENTION_DAYS = 90L
        private const val MESSAGE_LIMIT = 500
    }

    @Transactional
    fun record(
        tool: String,
        outcome: McpCallOutcome,
        write: Boolean = false,
        dryRun: Boolean = false,
        message: String? = null,
        changesJson: String? = null,
    ) {
        repository.save(
            McpCall(
                createdAt = clockProvider.now(),
                tool = tool.take(100),
                outcome = outcome,
                write = write,
                dryRun = dryRun,
                message = message?.take(MESSAGE_LIMIT),
                changesJson = changesJson,
            ),
        )
    }

    fun recent(limit: Int): List<McpCall> = repository.findAllByOrderByIdDesc(PageRequest.of(0, limit))

    @Transactional
    fun purgeExpired(): Int =
        repository.deleteCreatedBefore(
            clockProvider.now().minusDays(RETENTION_DAYS).format(Constants.DB_DATE_FORMATTER),
        )

    @Transactional
    fun clear() = repository.deleteAllInBatch()
}
