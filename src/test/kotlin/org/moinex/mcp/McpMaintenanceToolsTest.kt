/*
 * Filename: McpMaintenanceToolsTest.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp

import com.fasterxml.jackson.databind.JsonNode
import io.kotest.assertions.withClue
import io.kotest.core.spec.style.BehaviorSpec
import io.kotest.matchers.shouldBe
import io.kotest.matchers.string.shouldContain
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkObject
import io.mockk.unmockkObject
import kotlinx.coroutines.Job
import org.moinex.common.util.FxUtils
import org.moinex.repository.wallettransaction.WalletTypeRepository
import java.nio.file.Files
import java.time.LocalDate
import java.time.YearMonth

class McpMaintenanceToolsTest :
    BehaviorSpec({
        lateinit var source: McpTestApp
        lateinit var target: McpTestApp
        val directory = Files.createTempDirectory("moinex-mcp-exchange")
        val file = directory.resolve("data.xlsx")
        val nextMonth = YearMonth.now().plusMonths(1)

        beforeSpec {
            mockkObject(FxUtils)
            every { FxUtils.launchOnFxThread(any()) } returns mockk<Job>(relaxed = true)
            source = McpTestApp()
            target = McpTestApp()
        }

        afterSpec {
            source.close()
            target.close()
            directory.toFile().deleteRecursively()
            unmockkObject(FxUtils)
        }

        fun McpTestApp.ok(
            tool: String,
            arguments: String = "{}",
        ): JsonNode {
            val result = call(tool, arguments, readOnly = false)
            withClue("$tool $arguments -> ${result.text}") { result.isError shouldBe false }
            return McpJson.mapper.readTree(result.text)
        }

        fun McpTestApp.error(
            tool: String,
            arguments: String = "{}",
            readOnly: Boolean = false,
        ): String {
            val result = call(tool, arguments, readOnly)
            withClue("$tool $arguments -> ${result.text}") { result.isError shouldBe true }
            return result.text
        }

        Given("a database with a wallet and a recurring expense") {
            When("its data is exported and imported into an empty one") {
                Then("the preview asks for confirmation and the records arrive once") {
                    val typeId =
                        source
                            .get<WalletTypeRepository>()
                            .findAll()
                            .first()
                            .id!!
                    val wallet =
                        source
                            .ok("create_wallet", """{"name":"Exported","walletTypeId":$typeId,"balance":"100.00"}""")
                            .get("result")["id"]
                            .asInt()
                    val category = source.ok("create_category", """{"name":"Test rent"}""")["result"]["id"].asInt()
                    source.ok(
                        "create_recurring_transaction",
                        """{"walletId":$wallet,"categoryId":$category,"type":"EXPENSE","amount":"10.00",
                            "frequency":"MONTHLY","startDate":"${LocalDate.now().plusDays(1)}"}""",
                    )

                    val forecast = source.ok("get_forecast", """{"fromMonth":"$nextMonth"}""")
                    forecast["transactions"][0]["amount"].asText() shouldBe "10.00"

                    source.ok("list_exportable_data")["items"].size() shouldBe 24
                    source.error("export_data", """{"path":"$file"}""", readOnly = true) shouldContain "READ_ONLY"
                    source.error("export_data", """{"path":"data.xlsx"}""") shouldContain "absolute"
                    source.ok("export_data", """{"path":"$file"}""")
                    source.error("export_data", """{"path":"$file"}""") shouldContain "already exists"

                    val plan = target.ok("plan_import", """{"path":"$file"}""")
                    plan["hasErrors"].asBoolean() shouldBe false
                    val preview = target.error("apply_import", """{"path":"$file"}""")
                    preview shouldContain "CONFIRMATION_REQUIRED"
                    preview shouldContain "totalToAdd"
                    target.ok("list_wallets")["items"].size() shouldBe 0

                    target.ok("apply_import", """{"path":"$file","confirm":true}""")
                    target.ok("list_wallets")["items"][0]["name"].asText() shouldBe "Exported"
                    target.ok("plan_import", """{"path":"$file"}""")["totalToAdd"].asInt() shouldBe 0
                }
            }

            When("the checks and recalculations are asked for") {
                Then("they run over the data") {
                    source.ok("check_integrity")["issues"].size() shouldBe 0
                    source.ok("process_due_recurring")
                    source.ok("recalculate_net_worth")["result"]["recalculated"].asBoolean() shouldBe true
                    source.ok("recalculate_investment_performance")

                    val bond =
                        source
                            .ok(
                                "create_bond",
                                """{"name":"Test LCI","type":"LCI","interestType":"FLOATING","interestIndex":"CDI","interestRate":"100"}""",
                            )["result"]["id"]
                            .asInt()
                    source.ok("preview_bond_interest_recalculation", """{"bondId":$bond}""")
                    source.ok("estimate_bond_redemption", """{"bondId":$bond,"gross":"10.00"}""")
                    source.ok("recalculate_bond_interest", """{"bondId":$bond,"confirm":true}""")
                }
            }

            When("a tool that reaches the internet is asked for a dry run or has no confirmation") {
                Then("it is refused before doing anything") {
                    source.error("update_market_data", """{"dryRun":true}""") shouldContain "dryRun"

                    val ticker =
                        source
                            .ok(
                                "create_ticker",
                                """{"name":"Test","symbol":"TST3","type":"STOCK","currentPrice":"1"}""",
                            )["result"]["id"]
                            .asInt()
                    source.error("rebuild_price_history", """{"tickerId":$ticker}""") shouldContain "TST3"
                }
            }
        }
    })
