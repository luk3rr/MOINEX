/*
 * Filename: MaintenanceTools.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp.tools

import kotlinx.coroutines.runBlocking
import org.moinex.common.util.APIUtils
import org.moinex.model.enums.PeriodType
import org.moinex.model.investment.Bond
import org.moinex.model.investment.Ticker
import org.moinex.service.creditcard.RecurringCreditCardDebtService
import org.moinex.service.investment.BondInterestCalculationService
import org.moinex.service.investment.BondService
import org.moinex.service.investment.FundamentalAnalysisService
import org.moinex.service.investment.InvestmentPerformanceService
import org.moinex.service.investment.MarketIndicatorService
import org.moinex.service.investment.MarketService
import org.moinex.service.investment.PerformanceBenchmarkService
import org.moinex.service.investment.QuantityIntegrityService
import org.moinex.service.investment.TickerPriceHistoryService
import org.moinex.service.investment.TickerService
import org.moinex.service.networth.NetWorthCalculationService
import org.moinex.service.wallet.RecurringTransactionService
import org.springframework.stereotype.Component
import java.time.YearMonth

/** Market data updates, recalculations and checks. */
@Component
class MaintenanceTools(
    private val tickerService: TickerService,
    private val tickerPriceHistoryService: TickerPriceHistoryService,
    private val marketService: MarketService,
    private val marketIndicatorService: MarketIndicatorService,
    private val performanceBenchmarkService: PerformanceBenchmarkService,
    private val fundamentalAnalysisService: FundamentalAnalysisService,
    private val bondInterestCalculationService: BondInterestCalculationService,
    private val bondService: BondService,
    private val netWorthCalculationService: NetWorthCalculationService,
    private val investmentPerformanceService: InvestmentPerformanceService,
    private val recurringTransactionService: RecurringTransactionService,
    private val recurringCreditCardDebtService: RecurringCreditCardDebtService,
    private val quantityIntegrityService: QuantityIntegrityService,
    private val support: McpWriteSupport,
) : McpToolProvider {
    override fun tools() = marketTools() + calculationTools() + checkTools()

    private fun marketTools() =
        listOf(
            McpTool(
                name = "update_ticker_prices",
                description =
                    "Fetches current prices and price history from Yahoo Finance. It can take a few minutes. " +
                        "Returns the symbols that failed.",
                inputSchema = schema { integers("tickerIds", "Tickers to update, default all not archived.") },
                writes = true,
                transactional = false,
                covers =
                    listOf(
                        "TickerService.updateTickersPriceFromApi",
                        "TickerPriceHistoryService.syncDailyPriceHistory",
                    ),
            ) { args ->
                val tickers =
                    args.ints("tickerIds")?.map { support.get<Ticker>(it) }
                        ?: tickerService.getAllNonArchivedTickers()
                val failed =
                    runBlocking {
                        APIUtils.withoutYahooCooldown {
                            tickerService.updateTickersPriceFromApi(tickers).also {
                                tickerPriceHistoryService.syncDailyPriceHistory(tickers, force = true)
                            }
                        }
                    }
                mapOf("requested" to tickers.size, "failed" to failed.map { it.symbol })
            },
            McpTool(
                name = "rebuild_price_history",
                description = "Throws away the stored price history of one ticker and downloads it again.",
                inputSchema = schema { integer("tickerId", "Ticker.", required = true) },
                writes = true,
                destructive = true,
                transactional = false,
                covers = listOf("TickerPriceHistoryService.rebuildPriceHistory"),
                preview = { args ->
                    val ticker = support.required<Ticker>(args, "tickerId")
                    mapOf("ticker" to ticker.symbol, "action" to "replace the stored price history")
                },
            ) { args ->
                val ticker = support.required<Ticker>(args, "tickerId")
                runBlocking {
                    APIUtils.withoutYahooCooldown { tickerPriceHistoryService.rebuildPriceHistory(ticker) }
                }
                written(ticker.id)
            },
            McpTool(
                name = "update_market_data",
                description =
                    "Fetches Selic, IPCA, currencies, commodities and the benchmarks from the internet. It can take " +
                        "a few minutes.",
                inputSchema = schema(),
                writes = true,
                transactional = false,
                covers =
                    listOf(
                        "MarketService.updateBrazilianMarketIndicatorsFromApi",
                        "MarketService.updateMarketQuotesAndCommoditiesFromApi",
                        "MarketIndicatorService.updateAllIndicators",
                        "PerformanceBenchmarkService.refreshBenchmarks",
                    ),
            ) {
                runBlocking {
                    APIUtils.withoutYahooCooldown {
                        marketService.updateBrazilianMarketIndicatorsFromApi()
                        marketService.updateMarketQuotesAndCommoditiesFromApi()
                        marketIndicatorService.updateAllIndicators()
                        performanceBenchmarkService.refreshBenchmarks()
                    }
                }
                mapOf("updated" to true)
            },
            McpTool(
                name = "update_fundamental_analysis",
                description =
                    "Downloads the fundamental analysis of a ticker. Read it with get_fundamental_analysis.",
                inputSchema =
                    schema {
                        integer("tickerId", "Ticker.", required = true)
                        enum<PeriodType>("periodType", "Default ANNUAL.")
                    },
                writes = true,
                transactional = false,
                covers = listOf("FundamentalAnalysisService.fetchAndSaveAnalysis"),
            ) { args ->
                val ticker = support.required<Ticker>(args, "tickerId")
                val period = args.enum<PeriodType>("periodType") ?: PeriodType.ANNUAL
                runBlocking {
                    APIUtils.withoutYahooCooldown { fundamentalAnalysisService.fetchAndSaveAnalysis(ticker, period) }
                }
                written(ticker.id)
            },
        )

    private fun calculationTools() =
        listOf(
            McpTool(
                name = "get_forecast",
                description =
                    "What the recurring entries will add in the coming months: incomes, expenses and card purchases.",
                inputSchema =
                    schema {
                        month("fromMonth", "First month, default next month.")
                        month("toMonth", "Last month, default fromMonth; at most 24 months.")
                    },
                covers =
                    listOf(
                        "RecurringTransactionService.getFutureRecurringTransactionsByMonthForAnalysis",
                        "RecurringCreditCardDebtService.getProjectedOccurrencesForMonth",
                    ),
            ) { args ->
                val from = args.month("fromMonth") ?: YearMonth.from(support.today()).plusMonths(1)
                val to = args.month("toMonth") ?: from
                require(!to.isBefore(from) && to.isBefore(from.plusMonths(MAX_FORECAST_MONTHS))) {
                    "toMonth must be between fromMonth and 23 months after it"
                }
                mapOf(
                    "transactions" to
                        recurringTransactionService
                            .getFutureRecurringTransactionsByMonthForAnalysis(from, to)
                            .map {
                                mapOf(
                                    "date" to it.date.toLocalDate(),
                                    "type" to it.type.name,
                                    "amount" to it.amount,
                                    "description" to it.description,
                                    "wallet" to ref(it.wallet.id, it.wallet.name),
                                    "category" to ref(it.category.id, it.category.name),
                                )
                            },
                    "cardPurchases" to
                        generateSequence(from) { it.plusMonths(1) }
                            .takeWhile { !it.isAfter(to) }
                            .flatMap { recurringCreditCardDebtService.getProjectedOccurrencesForMonth(it) }
                            .toList(),
                )
            },
            McpTool(
                name = "estimate_bond_redemption",
                description =
                    "What redeeming from a bond would take out: principal, interest and estimated tax. Give gross, " +
                        "or quantity and unitPrice.",
                inputSchema =
                    schema {
                        integer("bondId", "Bond.", required = true)
                        decimal("gross", "Amount in reais, for bonds held in reais.")
                        decimal("quantity", "Units to redeem.")
                        decimal("unitPrice", "Price of each unit.")
                        date("date", "Date of the redemption, default today.")
                    },
                covers = listOf("BondService.estimateRedemption", "BondService.estimateRedemptionByGross"),
            ) { args ->
                val bond = support.required<Bond>(args, "bondId")
                val date = args.date("date") ?: support.today()
                val estimate =
                    args.decimal("gross")?.let { bondService.estimateRedemptionByGross(bond, it, date) }
                        ?: bondService.estimateRedemption(
                            bond,
                            args.requiredDecimal("quantity"),
                            args.requiredDecimal("unitPrice"),
                            date,
                        )
                mapOf(
                    "principal" to estimate.principal,
                    "interest" to estimate.interestShare,
                    "estimatedTax" to estimate.estimatedTax,
                    "taxApplicable" to estimate.taxApplicable,
                )
            },
            McpTool(
                name = "preview_bond_interest_recalculation",
                description = "What recalculating the interest of a bond would change, month by month.",
                inputSchema = schema { integer("bondId", "Bond.", required = true) },
                covers = listOf("BondInterestCalculationService.previewRecalculation"),
            ) { args ->
                val bond = support.required<Bond>(args, "bondId")
                mapOf("items" to bondInterestCalculationService.previewRecalculation(bond.id!!))
            },
            McpTool(
                name = "recalculate_bond_interest",
                description = "Recalculates every month of interest of a bond, replacing manual adjustments.",
                inputSchema = schema { integer("bondId", "Bond.", required = true) },
                writes = true,
                destructive = true,
                covers = listOf("BondInterestCalculationService.recalculateAllMonthlyInterest"),
            ) { args ->
                val bond = support.required<Bond>(args, "bondId")
                bondInterestCalculationService.recalculateAllMonthlyInterest(bond.id!!)
                written(bond.id)
            },
            McpTool(
                name = "recalculate_net_worth",
                description = "Rebuilds the month by month net worth history.",
                inputSchema = schema(),
                writes = true,
                transactional = false,
                covers = listOf("NetWorthCalculationService.recalculateAllSnapshots"),
            ) {
                runBlocking { netWorthCalculationService.recalculateAllSnapshots() }
                mapOf("recalculated" to true)
            },
            McpTool(
                name = "recalculate_investment_performance",
                description = "Rebuilds the month by month investment performance.",
                inputSchema = schema(),
                writes = true,
                transactional = false,
                covers = listOf("InvestmentPerformanceService.recalculateAllSnapshots"),
            ) {
                runBlocking { investmentPerformanceService.recalculateAllSnapshots() }
                mapOf("recalculated" to true)
            },
            McpTool(
                name = "process_due_recurring",
                description =
                    "Creates the transactions and card purchases that recurring entries owe by today. The app does " +
                        "this when it starts.",
                inputSchema = schema(),
                writes = true,
                covers =
                    listOf(
                        "RecurringTransactionService.processRecurringTransactions",
                        "RecurringCreditCardDebtService.processRecurringDebts",
                    ),
            ) {
                recurringTransactionService.processRecurringTransactions()
                recurringCreditCardDebtService.processRecurringDebts()
                mapOf("processed" to true)
            },
        )

    private companion object {
        const val MAX_FORECAST_MONTHS = 24L
    }

    private fun checkTools() =
        listOf(
            McpTool(
                name = "check_integrity",
                description = "Positions whose quantity does not match the recorded operations.",
                inputSchema = schema(),
                covers = listOf("QuantityIntegrityService.findIssues"),
            ) {
                mapOf("issues" to quantityIntegrityService.findIssues())
            },
        )
}
