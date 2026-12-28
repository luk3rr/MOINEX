/*
 * Filename: McpHttpServerTest.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp

import io.kotest.core.spec.style.BehaviorSpec
import io.kotest.matchers.collections.shouldContain
import io.kotest.matchers.collections.shouldNotContain
import io.kotest.matchers.shouldBe
import io.kotest.matchers.string.shouldContain
import io.kotest.matchers.string.shouldNotContain
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkObject
import io.mockk.unmockkObject
import kotlinx.coroutines.Job
import org.moinex.common.util.FxUtils
import org.moinex.mcp.protocol.McpProtocol
import org.moinex.mcp.server.McpHttpServer
import org.moinex.mcp.settings.McpConfig
import org.moinex.mcp.tools.McpTool
import org.moinex.mcp.tools.McpToolProvider
import org.moinex.mcp.tools.schema
import org.moinex.service.mcp.McpAuditService
import java.net.Socket
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse

class McpHttpServerTest :
    BehaviorSpec({
        lateinit var app: McpTestApp
        lateinit var server: McpHttpServer
        var config = McpConfig(enabled = true, readOnly = true, port = 0, token = "test-token")
        var writes = 0
        val client = HttpClient.newHttpClient()

        beforeSpec {
            mockkObject(FxUtils)
            every { FxUtils.launchOnFxThread(any()) } returns mockk<Job>(relaxed = true)
            app = McpTestApp()
            val writer =
                object : McpToolProvider {
                    override fun tools() =
                        listOf(
                            McpTool(
                                name = "test_write",
                                description = "Writes",
                                inputSchema = schema(),
                                writes = true,
                            ) {
                                writes++
                                mapOf("done" to true)
                            },
                        )
                }
            val registry = McpToolRegistry(app.context.getBeansOfType(McpToolProvider::class.java).values + writer)
            server = McpHttpServer(McpProtocol(registry, app.get<McpCallExecutor>())) { config }
            server.start(0)
        }

        afterSpec {
            server.close()
            app.close()
            unmockkObject(FxUtils)
        }

        fun send(
            body: String = """{"jsonrpc":"2.0","id":1,"method":"ping"}""",
            token: String? = "test-token",
            origin: String? = null,
            method: String = "POST",
            path: String = McpHttpServer.PATH,
        ): HttpResponse<String> {
            val request =
                HttpRequest
                    .newBuilder(URI("http://127.0.0.1:${server.port}$path"))
                    .method(method, HttpRequest.BodyPublishers.ofString(body))
            token?.let { request.header("Authorization", "Bearer $it") }
            origin?.let { request.header("Origin", it) }
            return client.send(request.build(), HttpResponse.BodyHandlers.ofString())
        }

        fun rpc(
            method: String,
            params: String = "{}",
        ) = McpJson.mapper.readTree(send("""{"jsonrpc":"2.0","id":7,"method":"$method","params":$params}""").body())

        /** The Java client does not allow choosing the Host header, so this request is written by hand. */
        fun statusWithHost(host: String): String =
            Socket("127.0.0.1", server.port!!).use { socket ->
                socket.getOutputStream().write(
                    (
                        "POST /mcp HTTP/1.1\r\nHost: $host\r\nAuthorization: Bearer test-token\r\n" +
                            "Content-Length: 0\r\nConnection: close\r\n\r\n"
                    ).toByteArray(),
                )
                socket.getInputStream().bufferedReader().readLine()
            }

        Given("a running server") {
            Then("a request without the right token is refused") {
                send(token = null).statusCode() shouldBe 401
                send(token = "other-token").statusCode() shouldBe 401
                send(token = "").statusCode() shouldBe 401
            }

            Then("a web page of another origin is refused even with the token") {
                send(origin = "https://example.com").statusCode() shouldBe 403
                send(origin = "http://127.0.0.1:${server.port}").statusCode() shouldBe 200
            }

            Then("a request sent to another host name is refused") {
                statusWithHost("attacker.example:${server.port}") shouldContain "403"
                statusWithHost("localhost:${server.port}") shouldNotContain "403"
            }

            Then("only POST on the MCP path is served") {
                send(method = "GET").statusCode() shouldBe 405
                send(path = "/other").statusCode() shouldBe 404
            }

            Then("notifications get no body and bad messages get a JSON-RPC error") {
                send("""{"jsonrpc":"2.0","method":"notifications/initialized"}""").statusCode() shouldBe 202
                send("not json").body() shouldContain "-32700"
                rpc("unknown/method")["error"]["code"].asInt() shouldBe -32601
                rpc("tools/call", """{"name":"nothing"}""")["error"]["code"].asInt() shouldBe -32602
            }

            When("a client initializes") {
                val result = rpc("initialize", """{"protocolVersion":"2025-06-18"}""")["result"]

                Then("the version it asked for is kept and tools are announced") {
                    result["protocolVersion"].asText() shouldBe "2025-06-18"
                    result["serverInfo"]["name"].asText() shouldBe "moinex"
                    result["capabilities"].has("tools") shouldBe true
                }
            }

            When("the server is read-only") {
                val names = rpc("tools/list")["result"]["tools"].map { it["name"].asText() }
                val refused = rpc("tools/call", """{"name":"test_write"}""")["result"]

                Then("write tools are neither listed nor run") {
                    names shouldContain "list_wallets"
                    names shouldNotContain "test_write"
                    refused["isError"].asBoolean() shouldBe true
                    refused["content"][0]["text"].asText() shouldContain "READ_ONLY"
                    writes shouldBe 0
                }

                Then("the refusal is recorded") {
                    val call = app.get<McpAuditService>().recent(20).first { it.tool == "test_write" }
                    call.outcome.name shouldBe "REFUSED"
                    call.write shouldBe true
                }
            }

            When("the user allows writing") {
                config = config.copy(readOnly = false)
                val names = rpc("tools/list")["result"]["tools"].map { it["name"].asText() }

                Then("write tools appear") {
                    names shouldContain "test_write"
                }
            }

            When("the token is replaced") {
                config = config.copy(token = "new-token")

                Then("the old one stops working at once") {
                    send(token = "test-token").statusCode() shouldBe 401
                    send(token = "new-token").statusCode() shouldBe 200
                }
            }
        }
    })
