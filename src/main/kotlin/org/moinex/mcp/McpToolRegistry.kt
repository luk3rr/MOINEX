/*
 * Filename: McpToolRegistry.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp

import org.moinex.mcp.tools.McpTool
import org.moinex.mcp.tools.McpToolProvider
import org.springframework.stereotype.Component

/** Every tool of the server, with unique names. */
@Component
class McpToolRegistry(
    providers: List<McpToolProvider>,
) {
    private val byName: Map<String, McpTool>

    init {
        val tools = providers.flatMap { it.tools() }
        val duplicated = tools.groupBy { it.name }.filterValues { it.size > 1 }.keys
        require(duplicated.isEmpty()) { "Duplicated MCP tool names: ${duplicated.joinToString()}" }
        byName = tools.sortedBy { it.name }.associateBy { it.name }
    }

    fun all(): List<McpTool> = byName.values.toList()

    fun available(readOnly: Boolean): List<McpTool> = all().filter { !readOnly || !it.writes }

    fun find(name: String): McpTool? = byName[name]
}
