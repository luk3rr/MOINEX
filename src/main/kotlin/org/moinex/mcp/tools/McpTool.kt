/*
 * Filename: McpTool.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp.tools

/** A wrong argument or a request the app refuses; the message tells the model what to change. */
class McpToolException(
    message: String,
    val code: String = "VALIDATION_ERROR",
) : RuntimeException(message)

/**
 * One tool of the MCP server.
 *
 * @property writes true when the tool changes data; such tools disappear in read-only mode
 * @property destructive true when what it does cannot be undone from the app
 * @property covers the service functions this tool gives access to, as `Service.function`
 * @property transactional false for tools that reach the internet or files: they cannot hold the only database
 * connection while they wait, so they run outside a transaction and have no dry run
 * @property preview what a destructive tool that is not transactional would do, shown before the confirmation
 */
data class McpTool(
    val name: String,
    val description: String,
    val inputSchema: Map<String, Any>,
    val writes: Boolean = false,
    val destructive: Boolean = false,
    val covers: List<String> = emptyList(),
    val transactional: Boolean = true,
    val preview: ((McpArgs) -> Any)? = null,
    val handler: (McpArgs) -> Any,
)

/** A component that contributes tools to the server. */
interface McpToolProvider {
    fun tools(): List<McpTool>
}
