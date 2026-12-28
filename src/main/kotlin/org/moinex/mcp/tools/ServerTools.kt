/*
 * Filename: ServerTools.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp.tools

import org.moinex.common.ClockProvider
import org.moinex.common.util.AppVersion
import org.springframework.stereotype.Component

/** What the server is, so that a client can check the connection. */
@Component
class ServerTools(
    private val clockProvider: ClockProvider,
) : McpToolProvider {
    override fun tools() =
        listOf(
            McpTool(
                name = "server_info",
                description = "Version of MOINEX, the currency of every amount and today's date on this computer.",
                inputSchema = schema(),
            ) {
                mapOf(
                    "app" to "moinex",
                    "version" to AppVersion.installedText(),
                    "currency" to CURRENCY,
                    "today" to clockProvider.today(),
                )
            },
        )
}
