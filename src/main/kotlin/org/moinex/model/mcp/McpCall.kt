/*
 * Filename: McpCall.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.model.mcp

import jakarta.persistence.Column
import jakarta.persistence.Convert
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import org.moinex.common.converter.LocalDateTimeStringConverter
import java.time.LocalDateTime

enum class McpCallOutcome {
    OK,
    ERROR,
    REFUSED,
}

/** One call received by the MCP server. */
@Entity
@Table(name = "mcp_call")
class McpCall(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    var id: Int? = null,
    @Convert(converter = LocalDateTimeStringConverter::class)
    @Column(name = "created_at", nullable = false)
    var createdAt: LocalDateTime,
    @Column(name = "tool", nullable = false, length = 100)
    var tool: String,
    @Enumerated(EnumType.STRING)
    @Column(name = "outcome", nullable = false, length = 10)
    var outcome: McpCallOutcome,
    @Column(name = "is_write", nullable = false)
    var write: Boolean = false,
    @Column(name = "dry_run", nullable = false)
    var dryRun: Boolean = false,
    @Column(name = "message")
    var message: String? = null,
    @Column(name = "changes_json")
    var changesJson: String? = null,
)
