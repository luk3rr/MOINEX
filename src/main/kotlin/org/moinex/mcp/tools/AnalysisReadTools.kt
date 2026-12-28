/*
 * Filename: AnalysisReadTools.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp.tools

import org.moinex.common.ClockProvider
import org.moinex.model.enums.SpendAccountingMode
import org.moinex.model.enums.WalletTransactionStatus
import org.moinex.model.enums.WalletTransactionType
import org.moinex.model.goal.Goal
import org.moinex.model.wallettransaction.WalletTransaction
import org.moinex.service.PreferencesService
import org.moinex.service.creditcard.CreditCardService
import org.moinex.service.networth.NetWorthService
import org.moinex.service.summary.AnnualSummaryService
import org.moinex.service.wallet.WalletService
import org.springframework.stereotype.Component
import java.math.BigDecimal
import java.text.MessageFormat
import java.time.YearMonth

/** Totals and summaries, so that the model does not have to page through every record. */
@Component
class AnalysisReadTools(
    private val walletService: WalletService,
    private val creditCardService: CreditCardService,
    private val netWorthService: NetWorthService,
    private val annualSummaryService: AnnualSummaryService,
    private val preferencesService: PreferencesService,
    private val clockProvider: ClockProvider,
) : McpToolProvider {
    private companion object {
        const val DEFAULT_NET_WORTH_MONTHS = 12
        const val MAX_NET_WORTH_MONTHS = 120
    }

    override fun tools() = listOf(getOverview(), getNetWorth(), getAnnualSummary(), summarizeTransactions())

    private fun getOverview() =
        McpTool(
            name = "get_overview",
            description =
                "Start here: wallet balances, pending card total, income and expenses of the current month, " +
                    "pending transactions and the latest net worth.",
            inputSchema = schema(),
            covers = listOf("CreditCardService.getTotalPendingPayments"),
        ) {
            val month = clockProvider.currentMonth()
            val wallets =
                walletService
                    .getAllNonArchivedWalletsOrderedByName()
                    .filter { it.isMaster() && it !is Goal }
            val transactions = walletService.getAllNonArchivedWalletTransactionsByMonth(month)
            mapOf(
                "currency" to CURRENCY,
                "today" to clockProvider.today(),
                "totalWalletBalance" to wallets.sumOf { it.balance },
                "wallets" to wallets.map { mapOf("id" to it.id, "name" to it.name, "balance" to it.balance) },
                "creditCardPendingTotal" to creditCardService.getTotalPendingPayments(),
                "currentMonth" to
                    mapOf(
                        "month" to month,
                        "income" to total(transactions, WalletTransactionType.INCOME),
                        "expenses" to total(transactions, WalletTransactionType.EXPENSE),
                    ),
                "pendingTransactions" to transactions.count { it.status == WalletTransactionStatus.PENDING },
                "netWorth" to netWorthService.getSnapshot(month)?.let { netWorthView(month, it.netWorth) },
            )
        }

    private fun total(
        transactions: List<WalletTransaction>,
        type: WalletTransactionType,
    ): BigDecimal = transactions.filter { it.type == type }.sumOf { it.amount }

    private fun netWorthView(
        month: YearMonth,
        netWorth: BigDecimal,
    ) = mapOf("month" to month, "netWorth" to netWorth)

    private fun getNetWorth() =
        McpTool(
            name = "get_net_worth",
            description = "Net worth month by month: assets, liabilities and their parts, as last calculated.",
            inputSchema =
                schema {
                    month("to", "Last month, the current one when omitted.")
                    integer("months", "How many months, default $DEFAULT_NET_WORTH_MONTHS.")
                },
            covers = listOf("NetWorthService.getSnapshot", "NetWorthService.findByReferenceMonth"),
        ) { args ->
            val last = args.month("to") ?: clockProvider.currentMonth()
            val months = (args.int("months") ?: DEFAULT_NET_WORTH_MONTHS).coerceIn(1, MAX_NET_WORTH_MONTHS)
            val items =
                (months - 1 downTo 0).mapNotNull { back ->
                    netWorthService.getSnapshot(last.minusMonths(back.toLong()))?.let {
                        mapOf(
                            "month" to it.referenceMonth,
                            "netWorth" to it.netWorth,
                            "assets" to it.assets,
                            "liabilities" to it.liabilities,
                            "walletBalances" to it.walletBalances,
                            "investments" to it.investments,
                            "creditCardDebt" to it.creditCardDebt,
                            "negativeWalletBalances" to it.negativeWalletBalances,
                            "calculatedAt" to it.calculatedAt,
                        )
                    }
                }
            mapOf("currency" to CURRENCY, "items" to items)
        }

    private fun getAnnualSummary() =
        McpTool(
            name = "get_annual_summary",
            description =
                "Summary of any period: income, expenses, savings rate, totals by category and month, largest " +
                    "expenses and remarks. Includes card purchases.",
            inputSchema =
                schema {
                    date("from", "First day.", required = true)
                    date("to", "Last day.", required = true)
                    enum<SpendAccountingMode>(
                        "mode",
                        "ACCRUAL counts card purchases when made (default), CASH_FLOW when the invoice is paid.",
                    )
                },
            covers = listOf("AnnualSummaryService.buildSummary"),
        ) { args ->
            val from = args.requiredDate("from")
            val to = args.requiredDate("to")
            if (to.isBefore(from)) throw McpToolException("to must not be before from")
            val summary =
                annualSummaryService.buildSummary(
                    from,
                    to,
                    args.enum<SpendAccountingMode>("mode") ?: SpendAccountingMode.ACCRUAL,
                )
            mapOf(
                "currency" to CURRENCY,
                "from" to summary.startDate,
                "to" to summary.endDate,
                "mode" to summary.mode,
                "monthCount" to summary.monthCount,
                "totalIncome" to summary.totalIncome,
                "totalExpense" to summary.totalExpense,
                "netBalance" to summary.netBalance,
                "savingsRatePct" to summary.savingsRatePercentage,
                "expenseByCategory" to summary.expenseByCategory,
                "incomeByCategory" to summary.incomeByCategory,
                "monthlyFlows" to summary.monthlyFlows,
                "topExpenses" to summary.topExpenses,
                "insights" to
                    summary.insights.map {
                        mapOf(
                            "type" to it.type,
                            "severity" to it.severity,
                            "message" to
                                MessageFormat.format(
                                    preferencesService.translate(it.messageKey),
                                    *it.messageArgs.toTypedArray(),
                                ),
                        )
                    },
            )
        }

    private enum class Grouping {
        CATEGORY,
        WALLET,
        MONTH,
    }

    private fun summarizeTransactions() =
        McpTool(
            name = "summarize_transactions",
            description =
                "Income and expenses of the wallet transactions of a period, grouped by category, wallet or month. " +
                    "Card purchases are not included; see get_annual_summary for them.",
            inputSchema =
                schema {
                    date("from", "First day, inclusive.", required = true)
                    date("to", "Last day, inclusive.", required = true)
                    enum<Grouping>("groupBy", "Default CATEGORY.")
                    enum<WalletTransactionStatus>("status", "Only pending or only confirmed; both when omitted.")
                },
            covers = listOf("WalletService.getAllNonArchivedWalletTransactionsByMonth"),
        ) { args ->
            val range = DateRange(args.requiredDate("from"), args.requiredDate("to"))
            val status = args.enum<WalletTransactionStatus>("status")
            val grouping = args.enum<Grouping>("groupBy") ?: Grouping.CATEGORY
            val transactions =
                walletService.getAllWalletTransactions().filter {
                    it.date in range && (status == null || it.status == status)
                }
            val groups =
                transactions
                    .groupBy {
                        when (grouping) {
                            Grouping.CATEGORY -> it.category.name
                            Grouping.WALLET -> it.wallet.name
                            Grouping.MONTH -> YearMonth.from(it.date).toString()
                        }
                    }.toSortedMap()
                    .map { (key, items) ->
                        mapOf(
                            "key" to key,
                            "income" to total(items, WalletTransactionType.INCOME),
                            "expenses" to total(items, WalletTransactionType.EXPENSE),
                            "count" to items.size,
                        )
                    }
            mapOf(
                "currency" to CURRENCY,
                "groupBy" to grouping,
                "income" to total(transactions, WalletTransactionType.INCOME),
                "expenses" to total(transactions, WalletTransactionType.EXPENSE),
                "groups" to groups,
            )
        }
}
