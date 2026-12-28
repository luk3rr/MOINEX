/*
 * Filename: WalletReadTools.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp.tools

import org.moinex.common.ClockProvider
import org.moinex.model.enums.WalletTransactionStatus
import org.moinex.model.enums.WalletTransactionType
import org.moinex.model.goal.Goal
import org.moinex.model.wallettransaction.Transfer
import org.moinex.model.wallettransaction.WalletTransaction
import org.moinex.service.CategoryService
import org.moinex.service.wallet.RecurringTransactionService
import org.moinex.service.wallet.WalletService
import org.springframework.stereotype.Component
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime

/** Wallets, categories, transactions, transfers and recurring transactions. */
@Component
class WalletReadTools(
    private val walletService: WalletService,
    private val categoryService: CategoryService,
    private val recurringTransactionService: RecurringTransactionService,
    private val clockProvider: ClockProvider,
) : McpToolProvider {
    override fun tools() =
        listOf(
            listWallets(),
            listWalletTypes(),
            listCategories(),
            listTransactions(),
            getTransaction(),
            listTransfers(),
            listRecurringTransactions(),
        )

    private fun listWallets() =
        McpTool(
            name = "list_wallets",
            description =
                "Wallets (accounts) with their balances and ids. Goals are wallets too: see list_goals for them.",
            inputSchema = schema { boolean("includeArchived", "Also list archived wallets.") },
            covers =
                listOf(
                    "WalletService.getAllWalletsOrderedByName",
                    "WalletService.getAllNonArchivedWalletsOrderedByName",
                    "WalletService.getAllArchivedWallets",
                    "WalletService.getWalletById",
                ),
        ) { args ->
            val all = args.boolean("includeArchived") == true
            val wallets =
                walletService
                    .getAllWalletsOrderedByName()
                    .filter { (all || !it.isArchived) && it !is Goal }
            mapOf(
                "currency" to CURRENCY,
                "totalBalance" to
                    wallets.filter { it.isMaster() && !it.isArchived }.sumOf { it.balance },
                "items" to wallets.map { it.view() },
            )
        }

    private fun listWalletTypes() =
        McpTool(
            name = "list_wallet_types",
            description = "The kinds of wallet that exist, with their ids.",
            inputSchema = schema(),
            covers = listOf("WalletService.getAllWalletTypes"),
        ) {
            mapOf("items" to walletService.getAllWalletTypes().map { ref(it.id, it.name) })
        }

    private fun listCategories() =
        McpTool(
            name = "list_categories",
            description = "Categories of transactions and card purchases, with how many transactions use each.",
            inputSchema = schema { boolean("includeArchived", "Also list archived categories.") },
            covers = listOf("CategoryService.getCategories", "CategoryService.getTransactionCountByCategory"),
        ) { args ->
            val all = args.boolean("includeArchived") == true
            mapOf(
                "items" to
                    categoryService
                        .getCategories()
                        .filter { all || !it.isArchived }
                        .sortedBy { it.name.lowercase() }
                        .map { it.view() + ("usageCount" to categoryService.getTransactionCountByCategory(it.id!!)) },
            )
        }

    private fun listTransactions() =
        McpTool(
            name = "list_transactions",
            description =
                "Income and expenses of the wallets, newest first. Card purchases are not here: see " +
                    "list_card_debts. Use summarize_transactions for totals.",
            inputSchema =
                schema {
                    date("from", "First day, inclusive.")
                    date("to", "Last day, inclusive.")
                    integer("walletId", "Only this wallet.")
                    integer("categoryId", "Only this category.")
                    enum<WalletTransactionType>("type", "Only income or only expenses.")
                    enum<WalletTransactionStatus>("status", "Only pending or only confirmed.")
                    string("query", "Text contained in the description, ignoring case.")
                    decimal("minAmount", "Smallest amount.")
                    decimal("maxAmount", "Largest amount.")
                    paging()
                },
            covers =
                listOf(
                    "WalletService.getAllWalletTransactions",
                    "WalletService.getAllNonArchivedWalletTransactionsBetweenDates",
                ),
        ) { args ->
            val filtered = filterTransactions(args)
            mapOf("currency" to CURRENCY) + Page.of(args, filtered) { it.view() }
        }

    private fun filterTransactions(args: McpArgs): List<WalletTransaction> {
        val range = DateRange.of(args)
        val walletId = args.int("walletId")
        val categoryId = args.int("categoryId")
        val type = args.enum<WalletTransactionType>("type")
        val status = args.enum<WalletTransactionStatus>("status")
        val query = args.string("query")
        val amounts = AmountRange.of(args)
        return walletService
            .getAllWalletTransactions()
            .filter {
                it.date in range &&
                    (walletId == null || it.wallet.id == walletId) &&
                    (categoryId == null || it.category.id == categoryId) &&
                    (type == null || it.type == type) &&
                    (status == null || it.status == status) &&
                    it.description.matches(query) &&
                    it.amount in amounts
            }.sortedWith(compareByDescending<WalletTransaction> { it.date }.thenByDescending { it.id })
    }

    private fun getTransaction() =
        McpTool(
            name = "get_transaction",
            description = "One wallet transaction by id.",
            inputSchema = schema { integer("id", "Transaction id.", required = true) },
            covers = listOf("WalletService.getWalletTransactionById"),
        ) { args ->
            walletService.getWalletTransactionById(args.requiredInt("id")).view() + ("currency" to CURRENCY)
        }

    private fun listTransfers() =
        McpTool(
            name = "list_transfers",
            description = "Money moved between wallets, newest first.",
            inputSchema =
                schema {
                    date("from", "First day, inclusive.")
                    date("to", "Last day, inclusive.")
                    integer("walletId", "Transfers sent or received by this wallet.")
                    string("query", "Text contained in the description, ignoring case.")
                    paging()
                },
            covers = listOf("WalletService.getAllTransfers"),
        ) { args ->
            val range = DateRange.of(args)
            val walletId = args.int("walletId")
            val query = args.string("query")
            val transfers =
                walletService
                    .getAllTransfers()
                    .filter {
                        it.date in range &&
                            (walletId == null || it.senderWallet.id == walletId || it.receiverWallet.id == walletId) &&
                            it.description.matches(query)
                    }.sortedWith(compareByDescending<Transfer> { it.date }.thenByDescending { it.id })
            mapOf("currency" to CURRENCY) + Page.of(args, transfers) { it.view() }
        }

    private fun listRecurringTransactions() =
        McpTool(
            name = "list_recurring_transactions",
            description = "Transactions that repeat, such as salary and rent, with their next due date.",
            inputSchema = schema(),
            covers = listOf("RecurringTransactionService.getAllRecurringTransactions"),
        ) {
            mapOf(
                "currency" to CURRENCY,
                "today" to clockProvider.today(),
                "items" to
                    recurringTransactionService
                        .getAllRecurringTransactions()
                        .sortedBy { it.nextDueDate }
                        .map { it.view() },
            )
        }
}

internal const val CURRENCY = "BRL"

internal fun String?.matches(query: String?): Boolean =
    query.isNullOrBlank() || this?.contains(query, ignoreCase = true) == true

/** The optional `from` and `to` days of a call. */
internal class DateRange(
    private val from: LocalDate?,
    private val to: LocalDate?,
) {
    operator fun contains(moment: LocalDateTime): Boolean = contains(moment.toLocalDate())

    operator fun contains(day: LocalDate): Boolean =
        (from == null || !day.isBefore(from)) && (to == null || !day.isAfter(to))

    companion object {
        fun of(args: McpArgs) = DateRange(args.date("from"), args.date("to"))
    }
}

internal class AmountRange(
    private val min: BigDecimal?,
    private val max: BigDecimal?,
) {
    operator fun contains(amount: BigDecimal): Boolean =
        (min == null || amount >= min) && (max == null || amount <= max)

    companion object {
        fun of(args: McpArgs) = AmountRange(args.decimal("minAmount"), args.decimal("maxAmount"))
    }
}
