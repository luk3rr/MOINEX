/*
 * Filename: McpToolRegistry.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp

import org.moinex.mcp.tools.McpTool
import org.moinex.mcp.tools.McpToolProvider
import org.moinex.mcp.write.McpWriteRunner
import org.springframework.stereotype.Component

/** Every tool of the server, with unique names. */
@Component
class McpToolRegistry(
    providers: List<McpToolProvider>,
) {
    private val byName: Map<String, McpTool>

    init {
        val tools = providers.flatMap { it.tools() }.map { if (it.writes) withWriteArguments(it) else it }
        val duplicated = tools.groupBy { it.name }.filterValues { it.size > 1 }.keys
        require(duplicated.isEmpty()) { "Duplicated MCP tool names: ${duplicated.joinToString()}" }
        byName = tools.sortedBy { it.name }.associateBy { it.name }
    }

    fun all(): List<McpTool> = byName.values.toList()

    fun available(readOnly: Boolean): List<McpTool> = all().filter { !readOnly || !it.writes }

    fun find(name: String): McpTool? = byName[name]

    private fun withWriteArguments(tool: McpTool): McpTool {
        val properties = LinkedHashMap<Any?, Any?>(tool.inputSchema["properties"] as Map<*, *>)
        if (tool.transactional) {
            properties[McpWriteRunner.DRY_RUN] =
                mapOf("type" to "boolean", "description" to "Show what would change without changing anything.")
        }
        properties[McpWriteRunner.IDEMPOTENCY_KEY] =
            mapOf(
                "type" to "string",
                "description" to "Repeating a call with the same key does not do the operation again.",
            )
        if (tool.destructive) {
            properties[McpWriteRunner.CONFIRM] =
                mapOf(
                    "type" to "boolean",
                    "description" to "Required to really run this; without it the call returns a preview.",
                )
        }
        return tool.copy(inputSchema = tool.inputSchema + ("properties" to properties))
    }
}
