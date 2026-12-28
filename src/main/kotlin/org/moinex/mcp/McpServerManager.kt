/*
 * Filename: McpServerManager.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp

import jakarta.annotation.PreDestroy
import org.moinex.mcp.protocol.McpProtocol
import org.moinex.mcp.server.McpHttpServer
import org.moinex.mcp.settings.McpConfig
import org.moinex.mcp.settings.McpSettingsStore
import org.moinex.service.mcp.McpAuditService
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Component

data class McpServerStatus(
    val running: Boolean,
    val url: String,
    val error: String? = null,
)

/** Starts and stops the MCP server according to the user's settings, and applies their changes. */
@Component
class McpServerManager(
    private val settingsStore: McpSettingsStore,
    protocol: McpProtocol,
    private val auditService: McpAuditService,
) {
    private val logger = LoggerFactory.getLogger(McpServerManager::class.java)

    @Volatile
    private var current: McpConfig? = null

    private var lastError: String? = null

    private val server = McpHttpServer(protocol) { current ?: settingsStore.load() }

    fun config(): McpConfig = current ?: settingsStore.load().also { current = it }

    fun status(): McpServerStatus {
        val port = server.port ?: config().port
        return McpServerStatus(server.port != null, "http://127.0.0.1:$port${McpHttpServer.PATH}", lastError)
    }

    /** Called once when the app starts. */
    @Synchronized
    fun startIfEnabled() {
        runCatching { auditService.purgeExpired() }
            .onFailure { logger.warn("Could not remove old MCP calls: {}", it.message) }
        apply(config())
    }

    @Synchronized
    fun setEnabled(enabled: Boolean) = update(config().copy(enabled = enabled))

    @Synchronized
    fun setReadOnly(readOnly: Boolean) = update(config().copy(readOnly = readOnly))

    @Synchronized
    fun regenerateToken() {
        current = settingsStore.regenerateToken()
    }

    @PreDestroy
    @Synchronized
    fun stop() = server.close()

    private fun update(config: McpConfig) {
        settingsStore.save(config)
        current = config
        apply(config)
    }

    private fun apply(config: McpConfig) {
        lastError = null
        if (!config.enabled) {
            server.close()
            return
        }
        if (server.port != null) return
        runCatching { server.start(config.port) }
            .onSuccess { logger.info("MCP server listening on 127.0.0.1:{}", server.port) }
            .onFailure { e ->
                server.close()
                lastError = e.message
                logger.warn("Could not start the MCP server on port {}: {}", config.port, e.message)
            }
    }
}
