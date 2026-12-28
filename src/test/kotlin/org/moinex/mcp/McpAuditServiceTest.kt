/*
 * Filename: McpAuditServiceTest.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp

import io.kotest.core.spec.style.BehaviorSpec
import io.kotest.matchers.shouldBe
import org.moinex.common.ClockProvider
import org.moinex.model.mcp.McpCallOutcome
import org.moinex.repository.mcp.McpCallRepository
import org.moinex.service.mcp.McpAuditService
import java.time.Clock
import java.time.Duration

class McpAuditServiceTest :
    BehaviorSpec({
        Given("calls recorded today and long ago") {
            McpTestApp().use { app ->
                val repository = app.get<McpCallRepository>()
                val longAgo =
                    McpAuditService(
                        repository,
                        ClockProvider(Clock.offset(Clock.systemDefaultZone(), Duration.ofDays(-200))),
                    )
                val service = app.get<McpAuditService>()
                longAgo.record("old_tool", McpCallOutcome.OK)
                service.record("new_tool", McpCallOutcome.ERROR, message = "x".repeat(2000))

                val removed = service.purgeExpired()
                val remaining = service.recent(10)
                service.clear()
                val afterClear = service.recent(10)

                Then("only the expired ones are removed, and long messages are cut") {
                    removed shouldBe 1
                    remaining.map { it.tool } shouldBe listOf("new_tool")
                    remaining.first().message!!.length shouldBe 500
                    afterClear.size shouldBe 0
                }
            }
        }
    })
