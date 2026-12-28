/*
 * Filename: McpProtocol.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp.protocol

import com.fasterxml.jackson.core.JsonProcessingException
import com.fasterxml.jackson.databind.JsonNode
import org.moinex.common.util.AppVersion
import org.moinex.mcp.McpCallExecutor
import org.moinex.mcp.McpJson
import org.moinex.mcp.McpToolRegistry
import org.moinex.mcp.tools.McpTool
import org.springframework.stereotype.Component

/** The MCP messages the server understands, as JSON-RPC 2.0. */
@Component
class McpProtocol(
    private val registry: McpToolRegistry,
    private val executor: McpCallExecutor,
) {
    companion object {
        val SUPPORTED_VERSIONS = listOf("2025-11-25", "2025-06-18", "2025-03-26", "2024-11-05")
        private const val PARSE_ERROR = -32700
        private const val INVALID_REQUEST = -32600
        private const val METHOD_NOT_FOUND = -32601
        private const val INVALID_PARAMS = -32602
        private const val INSTRUCTIONS =
            "MOINEX is the user's personal finance app. Money values are decimal strings in BRL, dates are " +
                "YYYY-MM-DD and months YYYY-MM. Prefer the summary tools over paging through raw records."
    }

    private class RpcError(
        val code: Int,
        override val message: String,
    ) : Exception(message)

    /** Returns the response text, or null when the message is a notification and expects none. */
    fun handle(
        body: String,
        readOnly: Boolean,
    ): String? {
        val request =
            try {
                McpJson.mapper.readTree(body)
            } catch (e: JsonProcessingException) {
                return error(null, PARSE_ERROR, "Parse error")
            }
        if (request == null || !request.isObject || !request.path("method").isTextual) {
            return error(null, INVALID_REQUEST, "Invalid request")
        }
        val id = request.get("id") ?: return null
        return try {
            val result = dispatch(request.get("method").asText(), request.path("params"), readOnly)
            McpJson.mapper.writeValueAsString(mapOf("jsonrpc" to "2.0", "id" to id, "result" to result))
        } catch (e: RpcError) {
            error(id, e.code, e.message)
        }
    }

    private fun dispatch(
        method: String,
        params: JsonNode,
        readOnly: Boolean,
    ): Map<String, Any> =
        when (method) {
            "initialize" -> initialize(params)
            "ping" -> emptyMap()
            "tools/list" -> mapOf("tools" to registry.available(readOnly).map(::describe))
            "tools/call" -> call(params, readOnly)
            else -> throw RpcError(METHOD_NOT_FOUND, "Method not found: $method")
        }

    private fun initialize(params: JsonNode): Map<String, Any> {
        val requested = params.path("protocolVersion").asText()
        return mapOf(
            "protocolVersion" to (requested.takeIf { it in SUPPORTED_VERSIONS } ?: SUPPORTED_VERSIONS.first()),
            "capabilities" to mapOf("tools" to mapOf("listChanged" to false)),
            "serverInfo" to mapOf("name" to "moinex", "version" to AppVersion.installedText()),
            "instructions" to INSTRUCTIONS,
        )
    }

    private fun describe(tool: McpTool): Map<String, Any> =
        mapOf(
            "name" to tool.name,
            "description" to tool.description,
            "inputSchema" to tool.inputSchema,
            "annotations" to mapOf("readOnlyHint" to !tool.writes, "destructiveHint" to tool.destructive),
        )

    private fun call(
        params: JsonNode,
        readOnly: Boolean,
    ): Map<String, Any> {
        val name = params.path("name").asText()
        val tool = registry.find(name) ?: throw RpcError(INVALID_PARAMS, "Unknown tool: $name")
        val arguments =
            params.get("arguments")?.takeUnless { it.isNull } ?: McpJson.mapper.createObjectNode()
        if (!arguments.isObject) throw RpcError(INVALID_PARAMS, "arguments must be an object")
        val result = executor.execute(tool, arguments, readOnly)
        return mapOf(
            "content" to listOf(mapOf("type" to "text", "text" to result.text)),
            "isError" to result.isError,
        )
    }

    private fun error(
        id: JsonNode?,
        code: Int,
        message: String,
    ): String =
        McpJson.mapper.writeValueAsString(
            mapOf("jsonrpc" to "2.0", "id" to id, "error" to mapOf("code" to code, "message" to message)),
        )
}
