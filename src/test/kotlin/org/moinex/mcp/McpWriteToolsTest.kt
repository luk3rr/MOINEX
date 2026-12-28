/*
 * Filename: McpWriteToolsTest.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp

import com.fasterxml.jackson.databind.JsonNode
import io.kotest.assertions.withClue
import io.kotest.core.spec.style.BehaviorSpec
import io.kotest.matchers.collections.shouldContainExactlyInAnyOrder
import io.kotest.matchers.shouldBe
import io.kotest.matchers.shouldNotBe
import io.kotest.matchers.string.shouldContain
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkObject
import io.mockk.unmockkObject
import kotlinx.coroutines.Job
import org.moinex.common.util.FxUtils
import org.moinex.repository.creditcard.CreditCardOperatorRepository
import org.moinex.repository.wallettransaction.WalletTypeRepository
import org.moinex.service.mcp.McpAuditService
import org.moinex.service.wallet.WalletService
import java.time.LocalDate
import java.time.YearMonth

class McpWriteToolsTest :
    BehaviorSpec({
        lateinit var app: McpTestApp
        val called = mutableSetOf<String>()
        val today = LocalDate.now()
        val nextYear = today.plusYears(1)
        val month = YearMonth.from(today)

        beforeSpec {
            mockkObject(FxUtils)
            every { FxUtils.launchOnFxThread(any()) } returns mockk<Job>(relaxed = true)
            app = McpTestApp()
        }

        afterSpec {
            app.close()
            unmockkObject(FxUtils)
        }

        fun ok(
            tool: String,
            arguments: String = "{}",
        ): JsonNode {
            val result = app.call(tool, arguments, readOnly = false)
            withClue("$tool $arguments -> ${result.text}") { result.isError shouldBe false }
            called += tool
            return McpJson.mapper.readTree(result.text)
        }

        fun error(
            tool: String,
            arguments: String = "{}",
            readOnly: Boolean = false,
        ): String {
            val result = app.call(tool, arguments, readOnly)
            withClue("$tool $arguments -> ${result.text}") { result.isError shouldBe true }
            return result.text
        }

        fun JsonNode.createdId(entity: String): Int =
            get("changes")
                .first { it["entity"].asText() == entity && it["action"].asText() == "created" }["id"]
                .asInt()

        fun balance(walletId: Int): String =
            app
                .get<WalletService>()
                .getWalletById(walletId)
                .balance
                .setScale(2)
                .toPlainString()

        fun walletCount() =
            app
                .get<WalletService>()
                .getAllWalletsOrderedByName()
                .size

        Given("the write tools over an empty database") {
            When("they are used to change the data") {
                Then("every change follows the rules of the app and is reported") {
                    val typeId =
                        app
                            .get<WalletTypeRepository>()
                            .findAll()
                            .first()
                            .id!!

                    val preview = ok("create_wallet", """{"name":"Checking","walletTypeId":$typeId,"dryRun":true}""")
                    preview["dryRun"].asBoolean() shouldBe true
                    preview["changes"][0]["action"].asText() shouldBe "created"
                    walletCount() shouldBe 0

                    val checking =
                        ok("create_wallet", """{"name":"Checking","walletTypeId":$typeId,"balance":"1000.00"}""")
                            .createdId("Wallet")
                    val savings =
                        ok("create_wallet", """{"name":"Savings","walletTypeId":$typeId}""").createdId("Wallet")
                    ok("update_wallet", """{"walletId":$savings,"name":"Reserve"}""")

                    val food = ok("create_category", """{"name":"Test food"}""").createdId("Category")
                    ok("rename_category", """{"categoryId":$food,"name":"Test meals"}""")
                    ok("archive_category", """{"categoryId":$food}""")
                    ok("unarchive_category", """{"categoryId":$food}""")

                    val expense =
                        """{"type":"EXPENSE","amount":"25.90","walletId":$checking,"categoryId":$food}"""
                    ok("create_transaction", expense.dropLast(1) + ""","dryRun":true}""")
                    balance(checking) shouldBe "1000.00"

                    val keyed = expense.dropLast(1) + ""","idempotencyKey":"lunch"}"""
                    val created = ok("create_transaction", keyed)
                    val transactionId = created.createdId("WalletTransaction")
                    balance(checking) shouldBe "974.10"
                    created["changes"]
                        .first { it["entity"].asText() == "Wallet" }["fields"]["balance"]
                        .map { it.asText() } shouldBe listOf("1000.00", "974.10")

                    ok("create_transaction", keyed)["replayed"].asBoolean() shouldBe true
                    balance(checking) shouldBe "974.10"
                    error("create_transaction", keyed.replace("25.90", "26.00")) shouldContain "IDEMPOTENCY_CONFLICT"

                    ok("update_transaction", """{"transactionId":$transactionId,"amount":"30.00"}""")
                    balance(checking) shouldBe "970.00"
                    ok("update_transaction", """{"transactionId":$transactionId,"status":"PENDING"}""")
                    balance(checking) shouldBe "1000.00"
                    ok("update_transaction", """{"transactionId":$transactionId,"walletId":$savings}""")
                    balance(checking) shouldBe "1000.00"
                    balance(savings) shouldBe "0.00"

                    val refused = error("delete_transaction", """{"transactionId":$transactionId}""")
                    refused shouldContain "CONFIRMATION_REQUIRED"
                    refused shouldContain "deleted"
                    ok("delete_transaction", """{"transactionId":$transactionId,"confirm":true}""")

                    val transfer =
                        ok(
                            "create_transfer",
                            """{"senderWalletId":$checking,"receiverWalletId":$savings,"amount":"100.00"}""",
                        ).createdId("Transfer")
                    ok("update_transfer", """{"transferId":$transfer,"amount":"150.00"}""")
                    balance(checking) shouldBe "850.00"
                    balance(savings) shouldBe "150.00"
                    ok("delete_transfer", """{"transferId":$transfer,"confirm":true}""")
                    balance(checking) shouldBe "1000.00"

                    ok("set_wallet_balance", """{"walletId":$savings,"balance":"5.00","confirm":true}""")
                    balance(savings) shouldBe "5.00"
                    ok("archive_wallet", """{"walletId":$savings}""")
                    ok("unarchive_wallet", """{"walletId":$savings}""")
                    val spare = ok("create_wallet", """{"name":"Spare","walletTypeId":$typeId}""").createdId("Wallet")
                    ok("delete_wallet", """{"walletId":$spare,"confirm":true}""")

                    val recurring =
                        ok(
                            "create_recurring_transaction",
                            """{"walletId":$checking,"categoryId":$food,"type":"EXPENSE","amount":"10.00",
                                "frequency":"MONTHLY","startDate":"$nextYear"}""",
                        ).createdId("RecurringTransaction")
                    ok("update_recurring_transaction", """{"recurringTransactionId":$recurring,"amount":"12.00"}""")
                    ok("delete_recurring_transaction", """{"recurringTransactionId":$recurring,"confirm":true}""")
                    val unused = ok("create_category", """{"name":"Test unused"}""").createdId("Category")
                    ok("delete_category", """{"categoryId":$unused,"confirm":true}""")

                    val operator =
                        app
                            .get<CreditCardOperatorRepository>()
                            .findAll()
                            .first()
                            .id!!
                    val card =
                        ok(
                            "create_credit_card",
                            """{"name":"Test card","operatorId":$operator,"closingDay":3,"dueDay":10,
                                "limit":"5000.00","billingWalletId":$checking}""",
                        ).createdId("CreditCard")
                    ok("update_credit_card", """{"creditCardId":$card,"limit":"6000.00"}""")
                    val debt =
                        ok(
                            "create_card_debt",
                            """{"creditCardId":$card,"categoryId":$food,"amount":"300.00","installments":3,
                                "invoiceMonth":"$month"}""",
                        ).createdId("CreditCardDebt")
                    val changedDebt = ok("update_card_debt", """{"debtId":$debt,"amount":"330.00"}""")
                    changedDebt["changes"].count { it["entity"].asText() == "CreditCardPayment" } shouldBe 3
                    ok(
                        "add_card_credit",
                        """{"creditCardId":$card,"type":"CASHBACK","amount":"10.00","confirm":true}""",
                    )
                    val paid =
                        ok(
                            "pay_card_invoice",
                            """{"creditCardId":$card,"invoiceMonth":"$month","rebate":"10.00","confirm":true}""",
                        )
                    paid["result"]["paid"].asText() shouldBe "110.00"
                    balance(checking) shouldBe "900.00"
                    val refunded =
                        ok(
                            "create_card_debt",
                            """{"creditCardId":$card,"categoryId":$food,"amount":"40.00"}""",
                        ).createdId("CreditCardDebt")
                    ok("refund_card_debt", """{"debtId":$refunded,"confirm":true}""")
                    val removed =
                        ok(
                            "create_card_debt",
                            """{"creditCardId":$card,"categoryId":$food,"amount":"15.00"}""",
                        ).createdId("CreditCardDebt")
                    ok("delete_card_debt", """{"debtId":$removed,"confirm":true}""")
                    val subscription =
                        ok(
                            "create_recurring_card_debt",
                            """{"creditCardId":$card,"categoryId":$food,"amount":"20.00","dayOfMonth":5,
                                "frequency":"MONTHLY","startDate":"$nextYear"}""",
                        ).createdId("RecurringCreditCardDebt")
                    ok("update_recurring_card_debt", """{"recurringDebtId":$subscription,"amount":"22.00"}""")
                    ok("delete_recurring_card_debt", """{"recurringDebtId":$subscription,"confirm":true}""")
                    val emptyCard =
                        ok(
                            "create_credit_card",
                            """{"name":"Spare card","operatorId":$operator,"closingDay":3,"dueDay":10,
                                "limit":"100.00"}""",
                        ).createdId("CreditCard")
                    ok("archive_credit_card", """{"creditCardId":$emptyCard}""")
                    ok("unarchive_credit_card", """{"creditCardId":$emptyCard}""")
                    ok("delete_credit_card", """{"creditCardId":$emptyCard,"confirm":true}""")

                    val movement = """"walletId":$checking,"categoryId":$food"""
                    val ticker =
                        ok(
                            "create_ticker",
                            """{"name":"Test stock","symbol":"TEST3","type":"STOCK","currentPrice":"10.00"}""",
                        ).createdId("Ticker")
                    ok("update_ticker", """{"tickerId":$ticker,"name":"Test company","confirm":true}""")
                    val purchase =
                        ok(
                            "create_ticker_purchase",
                            """{"tickerId":$ticker,"quantity":"10","unitPrice":"10.00",$movement}""",
                        ).createdId("TickerPurchase")
                    balance(checking) shouldBe "800.00"
                    ok("update_ticker_purchase", """{"purchaseId":$purchase,"unitPrice":"11.00"}""")
                    balance(checking) shouldBe "790.00"
                    val sale =
                        ok(
                            "create_ticker_sale",
                            """{"tickerId":$ticker,"quantity":"4","unitPrice":"12.00",$movement}""",
                        ).createdId("TickerSale")
                    ok("update_ticker_sale", """{"saleId":$sale,"quantity":"5"}""")
                    balance(checking) shouldBe "850.00"
                    val dividend =
                        ok("create_dividend", """{"tickerId":$ticker,"amount":"3.00",$movement}""")
                            .createdId("Dividend")
                    ok("update_dividend", """{"dividendId":$dividend,"amount":"4.00"}""")
                    balance(checking) shouldBe "854.00"
                    ok("delete_dividend", """{"dividendId":$dividend,"confirm":true}""")
                    ok("delete_ticker_sale", """{"saleId":$sale,"confirm":true}""")
                    ok("delete_ticker_purchase", """{"purchaseId":$purchase,"confirm":true}""")
                    balance(checking) shouldBe "900.00"

                    fun crypto(symbol: String) =
                        ok(
                            "create_ticker",
                            """{"name":"$symbol","symbol":"$symbol","type":"CRYPTOCURRENCY","currentPrice":"1.00",
                                "quantity":"10","averagePrice":"1.00"}""",
                        ).createdId("Ticker")
                    val sold = crypto("AAA")
                    val received = crypto("BBB")
                    val exchange =
                        ok(
                            "create_crypto_exchange",
                            """{"soldTickerId":$sold,"receivedTickerId":$received,"soldQuantity":"2",
                                "receivedQuantity":"3"}""",
                        ).createdId("CryptoExchange")
                    ok("update_crypto_exchange", """{"exchangeId":$exchange,"soldQuantity":"1"}""")
                    ok("delete_crypto_exchange", """{"exchangeId":$exchange,"confirm":true}""")
                    val spareTicker = crypto("CCC")
                    ok("delete_ticker", """{"tickerId":$spareTicker,"confirm":true}""")
                    ok("unarchive_ticker", """{"tickerId":$sold}""")

                    val bond =
                        ok(
                            "create_bond",
                            """{"name":"Test CDB","type":"CDB","interestType":"FIXED","interestRate":"10",
                                "maturityDate":"$nextYear"}""",
                        ).createdId("Bond")
                    ok("update_bond", """{"bondId":$bond,"issuer":"Test bank"}""")
                    val application =
                        ok(
                            "create_bond_operation",
                            """{"bondId":$bond,"operationType":"BUY","quantity":"100","unitPrice":"1",$movement}""",
                        ).createdId("BondOperation")
                    balance(checking) shouldBe "800.00"
                    ok("update_bond_operation", """{"operationId":$application,"quantity":"120"}""")
                    balance(checking) shouldBe "780.00"
                    val redemption =
                        ok(
                            "create_bond_operation",
                            """{"bondId":$bond,"operationType":"SELL","quantity":"20","unitPrice":"1",$movement}""",
                        ).createdId("BondOperation")
                    ok("delete_bond_operation", """{"operationId":$redemption,"confirm":true}""")
                    ok("delete_bond_operation", """{"operationId":$application,"confirm":true}""")
                    balance(checking) shouldBe "900.00"
                    ok("archive_bond", """{"bondId":$bond}""")
                    ok("unarchive_bond", """{"bondId":$bond}""")
                    ok("delete_bond", """{"bondId":$bond,"confirm":true}""")
                    ok(
                        "set_investment_targets",
                        """{"targets":[{"assetType":"STOCK","percentage":"60"},
                            {"assetType":"BOND","percentage":"40"}]}""",
                    )

                    val goal =
                        ok(
                            "create_goal",
                            """{"name":"Test trip","targetBalance":"500.00","targetDate":"$nextYear",
                                "masterWalletId":$checking,"initialBalance":"50.00",
                                "fundingStrategy":"ALLOCATE_FROM_EXISTING"}""",
                        ).createdId("Goal")
                    ok("update_goal", """{"goalId":$goal,"targetBalance":"600.00","balance":"600.00","confirm":true}""")
                    ok("complete_goal", """{"goalId":$goal}""")
                    ok("reopen_goal", """{"goalId":$goal}""")
                    ok("archive_goal", """{"goalId":$goal}""")
                    ok("unarchive_goal", """{"goalId":$goal}""")
                    ok("delete_goal", """{"goalId":$goal,"confirm":true}""")

                    val plan =
                        ok(
                            "create_financial_plan",
                            """{"name":"Test plan","baseIncome":"3000.00","groups":[
                                {"name":"Needs","targetPercentage":"60","categoryIds":[$food]},
                                {"name":"Rest","targetPercentage":"40","categoryIds":[1]}]}""",
                        ).createdId("FinancialPlan")
                    ok("update_financial_plan", """{"planId":$plan,"baseIncome":"3500.00","confirm":true}""")
                    ok(
                        "set_fire_settings",
                        """{"currentNetWorth":"1000","monthlyContribution":"100","annualReturnRate":"5",
                            "monthlyExpense":"2000","withdrawalRate":"4","currentAge":30}""",
                    )

                    val item =
                        ok(
                            "create_wishlist_item",
                            """{"title":"Test chair","estimatedPrice":"80.00","categoryId":$food,
                                "links":[{"url":"https://example.com","label":"Shop"}]}""",
                        ).createdId("WishlistItem")
                    ok("update_wishlist_item", """{"itemId":$item,"estimatedPrice":"90.00"}""")
                    val chairPayment =
                        ok("create_transaction", """{"type":"EXPENSE","amount":"90.00",$movement}""")
                            .createdId("WalletTransaction")
                    ok("mark_wishlist_item_purchased", """{"itemId":$item,"transactionId":$chairPayment}""")
                    ok("mark_wishlist_item_pending", """{"itemId":$item,"confirm":true}""")
                    balance(checking) shouldBe "1450.00"
                    ok("delete_wishlist_item", """{"itemId":$item,"confirm":true}""")

                    val event =
                        ok(
                            "create_calendar_event",
                            """{"title":"Test event","date":"$nextYear","eventType":"INCOME_RECEIPT_DATE"}""",
                        ).createdId("CalendarEvent")
                    ok("update_calendar_event", """{"eventId":$event,"title":"Test payday"}""")
                    ok("delete_calendar_event", """{"eventId":$event,"confirm":true}""")

                    ok("mark_notifications_read")
                    ok("delete_all_notifications", """{"confirm":true}""")
                    ok("delete_all_ai_chats", """{"confirm":true}""")

                    val uncalled =
                        app
                            .get<McpToolRegistry>()
                            .all()
                            .filter { it.writes && it.transactional && it.name !in called }
                            .map { it.name }
                    uncalled shouldContainExactlyInAnyOrder
                        listOf(
                            "delete_ai_chat",
                            "rename_ai_chat",
                            "reset_bond_monthly_interest",
                            "set_bond_monthly_interest",
                            "process_due_recurring",
                            "recalculate_bond_interest",
                        )
                }
            }

            When("a write is refused") {
                Then("nothing changes and the reason is returned") {
                    val before = walletCount()

                    error("create_wallet", """{"name":"Other","walletTypeId":1}""", readOnly = true) shouldContain
                        "READ_ONLY"
                    error("create_wallet", """{"name":"Checking","walletTypeId":1}""") shouldContain "VALIDATION_ERROR"
                    error("delete_wallet", """{"walletId":9999,"confirm":true}""") shouldContain "NOT_FOUND"

                    walletCount() shouldBe before
                }
            }

            When("the call log is read") {
                Then("it keeps the writes with what they changed") {
                    val calls = app.get<McpAuditService>().recent(500)

                    calls.first { it.dryRun }.write shouldBe true
                    calls.first { it.changesJson != null }.changesJson shouldNotBe null
                }
            }
        }
    })
