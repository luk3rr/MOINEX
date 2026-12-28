/*
 * Filename: McpHttpServer.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp.server

import com.sun.net.httpserver.HttpExchange
import com.sun.net.httpserver.HttpServer
import org.moinex.mcp.protocol.McpProtocol
import org.moinex.mcp.settings.McpConfig
import org.slf4j.LoggerFactory
import java.net.InetAddress
import java.net.InetSocketAddress
import java.security.MessageDigest
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

/**
 * Streamable HTTP with plain JSON answers, on the loopback interface only. Every request needs the token; a page open
 * in a browser cannot use the server, because its Origin or, after DNS rebinding, its Host is not this computer.
 * Requests run one at a time, which also keeps writes in order and spares the single database connection.
 */
class McpHttpServer(
    private val protocol: McpProtocol,
    private val config: () -> McpConfig,
) : AutoCloseable {
    companion object {
        const val PATH = "/mcp"
        private const val MAX_BODY_BYTES = 1_000_000
        private const val BEARER = "Bearer "
        private val LOCAL_HOSTS = listOf("127.0.0.1", "localhost")
        private val logger = LoggerFactory.getLogger(McpHttpServer::class.java)
    }

    private var server: HttpServer? = null
    private var executor: ExecutorService? = null

    val port: Int? get() = server?.address?.port

    fun start(port: Int) {
        check(server == null) { "The MCP server is already running" }
        val created = HttpServer.create(InetSocketAddress(InetAddress.getByName("127.0.0.1"), port), 0)
        val worker =
            Executors.newSingleThreadExecutor { task -> Thread(task, "mcp-server").apply { isDaemon = true } }
        created.executor = worker
        created.createContext("/", ::handle)
        created.start()
        server = created
        executor = worker
    }

    override fun close() {
        server?.stop(0)
        executor?.shutdownNow()
        server = null
        executor = null
    }

    private fun handle(exchange: HttpExchange) {
        try {
            exchange.use(::respond)
        } catch (e: Exception) {
            logger.warn("MCP request failed: {}", e.javaClass.simpleName)
        }
    }

    private fun respond(exchange: HttpExchange) {
        val settings = config()
        when {
            !isLocalHost(exchange) || !isLocalOrigin(exchange) -> send(exchange, 403)
            !isAuthorized(exchange, settings.token) -> {
                exchange.responseHeaders.add("WWW-Authenticate", "Bearer")
                send(exchange, 401)
            }
            exchange.requestURI.path != PATH -> send(exchange, 404)
            exchange.requestMethod != "POST" -> {
                exchange.responseHeaders.add("Allow", "POST")
                send(exchange, 405)
            }
            else -> {
                val bytes = exchange.requestBody.readNBytes(MAX_BODY_BYTES + 1)
                if (bytes.size > MAX_BODY_BYTES) {
                    send(exchange, 413)
                } else {
                    val response = protocol.handle(String(bytes, Charsets.UTF_8), settings.readOnly)
                    if (response == null) send(exchange, 202) else send(exchange, 200, response)
                }
            }
        }
    }

    private fun isLocalHost(exchange: HttpExchange): Boolean {
        val host = exchange.requestHeaders.getFirst("Host") ?: return false
        return LOCAL_HOSTS.any { host.equals("$it:${port ?: 0}", ignoreCase = true) }
    }

    private fun isLocalOrigin(exchange: HttpExchange): Boolean {
        val origin = exchange.requestHeaders.getFirst("Origin") ?: return true
        return LOCAL_HOSTS.any { origin.equals("http://$it:${port ?: 0}", ignoreCase = true) }
    }

    private fun isAuthorized(
        exchange: HttpExchange,
        token: String,
    ): Boolean {
        val header = exchange.requestHeaders.getFirst("Authorization") ?: return false
        if (token.isBlank() || !header.startsWith(BEARER)) return false
        return MessageDigest.isEqual(header.removePrefix(BEARER).toByteArray(), token.toByteArray())
    }

    private fun send(
        exchange: HttpExchange,
        status: Int,
        body: String? = null,
    ) {
        if (body == null) {
            exchange.sendResponseHeaders(status, -1)
            return
        }
        val bytes = body.toByteArray(Charsets.UTF_8)
        exchange.responseHeaders.add("Content-Type", "application/json; charset=utf-8")
        exchange.sendResponseHeaders(status, bytes.size.toLong())
        exchange.responseBody.write(bytes)
    }
}
