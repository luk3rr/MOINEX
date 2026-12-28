/*
 * Filename: McpReadToolsTest.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp

import com.fasterxml.jackson.databind.JsonNode
import io.kotest.assertions.withClue
import io.kotest.core.spec.style.BehaviorSpec
import io.kotest.matchers.collections.shouldContainExactly
import io.kotest.matchers.shouldBe
import io.kotest.matchers.string.shouldContain
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkObject
import io.mockk.unmockkObject
import kotlinx.coroutines.Job
import org.moinex.common.util.FxUtils
import org.moinex.model.Category
import org.moinex.model.creditcard.CreditCard
import org.moinex.model.creditcard.CreditCardDebt
import org.moinex.model.creditcard.CreditCardOperator
import org.moinex.model.enums.WalletTransactionStatus
import org.moinex.model.enums.WalletTransactionType
import org.moinex.model.wallettransaction.Wallet
import org.moinex.model.wallettransaction.WalletTransaction
import org.moinex.model.wallettransaction.WalletType
import org.moinex.repository.creditcard.CreditCardOperatorRepository
import org.moinex.repository.wallettransaction.WalletTypeRepository
import org.moinex.service.CategoryService
import org.moinex.service.creditcard.CreditCardService
import org.moinex.service.wallet.WalletService
import java.math.BigDecimal
import java.time.LocalDate
import java.time.YearMonth

class McpReadToolsTest :
    BehaviorSpec({
        lateinit var app: McpTestApp
        var walletId = 0
        var cardId = 0
        var debtId = 0
        val today = LocalDate.now()
        val month = YearMonth.from(today)

        beforeSpec {
            mockkObject(FxUtils)
            every { FxUtils.launchOnFxThread(any()) } returns mockk<Job>(relaxed = true)
            app = McpTestApp()

            val type =
                app.get<WalletTypeRepository>().findAll().firstOrNull()
                    ?: app.get<WalletTypeRepository>().save(WalletType(name = "Test type"))
            val wallets = app.get<WalletService>()
            walletId = wallets.createWallet(Wallet(type = type, name = "Checking", balance = BigDecimal("1000.00")))
            val categoryId = app.get<CategoryService>().createCategory(Category(name = "Groceries"))
            val category: Category = app.get<CategoryService>().getCategories().first { it.id == categoryId }
            val wallet = wallets.getWalletById(walletId)
            listOf("Market" to "10.50", "Bakery" to "4.20", "Pharmacy" to "30.00").forEach { (name, amount) ->
                wallets.createWalletTransaction(
                    WalletTransaction(
                        date = today.atStartOfDay(),
                        status = WalletTransactionStatus.CONFIRMED,
                        wallet = wallet,
                        category = category,
                        type = WalletTransactionType.EXPENSE,
                        amount = BigDecimal(amount),
                        description = name,
                        includeInAnalysis = true,
                    ),
                )
            }

            val operator =
                app.get<CreditCardOperatorRepository>().findAll().firstOrNull()
                    ?: app.get<CreditCardOperatorRepository>().save(CreditCardOperator(name = "Test operator"))
            val cards = app.get<CreditCardService>()
            cardId =
                cards.createCreditCard(
                    CreditCard(
                        operator = operator,
                        name = "Test card",
                        billingDueDay = 10,
                        closingDay = 3,
                        maxDebt = BigDecimal("5000.00"),
                    ),
                )
            debtId =
                cards.createDebt(
                    CreditCardDebt(
                        category = category,
                        installments = 3,
                        creditCard = cards.getAllNonArchivedCreditCardsOrderedByName().first(),
                        date = today.atStartOfDay(),
                        amount = BigDecimal("300.00"),
                        description = "Headphones",
                    ),
                    invoiceMonth = month,
                    publishNotification = false,
                )
        }

        afterSpec {
            app.close()
            unmockkObject(FxUtils)
        }

        fun json(
            tool: String,
            arguments: String = "{}",
        ): JsonNode {
            val result = app.call(tool, arguments)
            withClue("$tool: ${result.text}") { result.isError shouldBe false }
            return McpJson.mapper.readTree(result.text)
        }

        Given("a database with fictitious records") {
            When("every read tool is called with its simplest arguments") {
                val calls =
                    mapOf(
                        "server_info" to "{}",
                        "get_overview" to "{}",
                        "get_net_worth" to "{}",
                        "get_annual_summary" to """{"from":"$today","to":"$today"}""",
                        "summarize_transactions" to """{"from":"$today","to":"$today"}""",
                        "list_wallets" to "{}",
                        "list_wallet_types" to "{}",
                        "list_categories" to "{}",
                        "list_transactions" to "{}",
                        "list_transfers" to "{}",
                        "list_recurring_transactions" to "{}",
                        "list_credit_cards" to "{}",
                        "list_card_operators" to "{}",
                        "list_card_debts" to "{}",
                        "get_card_debt" to """{"id":$debtId}""",
                        "get_card_invoice" to """{"creditCardId":$cardId}""",
                        "list_card_credits" to "{}",
                        "list_recurring_card_debts" to "{}",
                        "list_tickers" to "{}",
                        "list_ticker_operations" to """{"kind":"PURCHASE"}""",
                        "list_bonds" to "{}",
                        "compare_bonds" to "{}",
                        "get_portfolio" to "{}",
                        "get_performance" to "{}",
                        "list_investment_targets" to "{}",
                        "get_market_indicators" to "{}",
                        "list_goals" to "{}",
                        "list_plans" to "{}",
                        "get_fire" to "{}",
                        "list_wishlist" to "{}",
                        "list_calendar_events" to "{}",
                        "list_notifications" to "{}",
                        "list_ai_chats" to "{}",
                    )

                Then("none fails") {
                    calls.forEach { (tool, arguments) -> json(tool, arguments) }
                }
            }

            When("the wallets are listed") {
                val wallets = json("list_wallets")

                Then("money is a decimal string with its currency") {
                    wallets["currency"].asText() shouldBe "BRL"
                    wallets["items"][0]["balance"].isTextual shouldBe true
                    BigDecimal(wallets["items"][0]["balance"].asText()).compareTo(BigDecimal("955.30")) shouldBe 0
                }
            }

            When("transactions are filtered and paged") {
                val page = json("list_transactions", """{"minAmount":"5","limit":1,"walletId":$walletId}""")
                val byText = json("list_transactions", """{"query":"bak"}""")

                Then("the total counts every match and only the page is returned") {
                    page["total"].asInt() shouldBe 2
                    page["items"].size() shouldBe 1
                    byText["items"].map { it["description"].asText() } shouldContainExactly listOf("Bakery")
                }
            }

            When("a card purchase is read") {
                val debt = json("get_card_debt", """{"id":$debtId}""")

                Then("its installments come with it") {
                    debt["payments"].size() shouldBe 3
                }
            }

            When("the arguments are wrong") {
                val unknown = app.call("list_transactions", """{"wallet":1}""")
                val badDate = app.call("list_transactions", """{"from":"yesterday"}""")
                val missing = app.call("get_card_debt", """{"id":999999}""")

                Then("the error says what to change") {
                    unknown.isError shouldBe true
                    unknown.text shouldContain "Unknown argument(s): wallet"
                    badDate.text shouldContain "from must be a date as YYYY-MM-DD"
                    missing.isError shouldBe true
                }
            }
        }
    })
