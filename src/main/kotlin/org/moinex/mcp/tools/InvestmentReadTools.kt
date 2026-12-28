/*
 * Filename: InvestmentReadTools.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp.tools

import org.moinex.mcp.McpJson
import org.moinex.model.dto.BondComparisonDTO
import org.moinex.model.dto.BondComparisonRequest
import org.moinex.model.dto.BondMonthlyDTO
import org.moinex.model.dto.ComparisonPeriod
import org.moinex.model.dto.PerformancePeriod
import org.moinex.model.dto.TickerRowDTO
import org.moinex.model.enums.AssetType
import org.moinex.model.investment.Bond
import org.moinex.service.investment.BondComparisonService
import org.moinex.service.investment.BondService
import org.moinex.service.investment.FundamentalAnalysisService
import org.moinex.service.investment.FundamentalParser
import org.moinex.service.investment.FundamentalPriceOverlay
import org.moinex.service.investment.FundamentalScoringService
import org.moinex.service.investment.InvestmentPerformanceService
import org.moinex.service.investment.InvestmentTargetService
import org.moinex.service.investment.MarketService
import org.moinex.service.investment.PerformanceBenchmarkService
import org.moinex.service.investment.PortfolioAnalyticsService
import org.moinex.service.investment.TickerService
import org.springframework.stereotype.Component

/** Stocks, funds, crypto, bonds, the portfolio and market data. Nothing here goes to the internet. */
@Component
class InvestmentReadTools(
    private val tickerService: TickerService,
    private val bondService: BondService,
    private val analyticsService: PortfolioAnalyticsService,
    private val performanceService: InvestmentPerformanceService,
    private val benchmarkService: PerformanceBenchmarkService,
    private val comparisonService: BondComparisonService,
    private val targetService: InvestmentTargetService,
    private val marketService: MarketService,
    private val fundamentalService: FundamentalAnalysisService,
    private val scoringService: FundamentalScoringService,
) : McpToolProvider {
    private companion object {
        const val DEFAULT_PRICE_MONTHS = 12
        const val MAX_PRICE_MONTHS = 60
    }

    override fun tools() =
        listOf(
            listTickers(),
            getTicker(),
            listTickerOperations(),
            listBonds(),
            getBond(),
            compareBonds(),
            getPortfolio(),
            getPerformance(),
            listInvestmentTargets(),
            getMarketIndicators(),
            getFundamentalAnalysis(),
        )

    private fun listTickers() =
        McpTool(
            name = "list_tickers",
            description = "Stocks, funds, REITs, ETFs and cryptocurrencies, with position and last price.",
            inputSchema =
                schema {
                    enum<AssetType>("type", "Only this asset type.")
                    boolean("includeArchived", "Also list archived tickers.")
                },
            covers =
                listOf(
                    "TickerService.getAllTickers",
                    "TickerService.getAllNonArchivedTickers",
                    "TickerService.getAllArchivedTickers",
                    "TickerService.getAllNonArchivedTickersByType",
                ),
        ) { args ->
            val type = args.enum<AssetType>("type")
            val all = args.boolean("includeArchived") == true
            mapOf(
                "currency" to CURRENCY,
                "items" to
                    tickerService
                        .getAllTickers()
                        .filter { (all || !it.isArchived) && (type == null || it.type == type) }
                        .map { it.view() },
            )
        }

    private fun getTicker() =
        McpTool(
            name = "get_ticker",
            description =
                "One ticker in detail: position, result, dividends, trades and daily prices of the last months.",
            inputSchema =
                schema {
                    integer("id", "Ticker id.", required = true)
                    integer("months", "Months of prices, default $DEFAULT_PRICE_MONTHS, at most $MAX_PRICE_MONTHS.")
                },
            covers = listOf("PortfolioAnalyticsService.tickerDetail"),
        ) { args ->
            val id = args.requiredInt("id")
            val months = (args.int("months") ?: DEFAULT_PRICE_MONTHS).coerceIn(1, MAX_PRICE_MONTHS)
            val detail =
                analyticsService.tickerDetail(id, months)
                    ?: throw McpToolException("No ticker with id $id", "NOT_FOUND")
            mapOf(
                "currency" to CURRENCY,
                "ticker" to detail.ticker.view(),
                "quantity" to detail.quantity,
                "averagePrice" to detail.averagePrice,
                "profitLoss" to detail.profitLoss,
                "returnPct" to detail.returnPct,
                "dayChangePct" to detail.dayChangePct,
                "position" to detail.position,
                "income" to detail.income,
                "trades" to detail.trades,
                "prices" to detail.prices.map { mapOf("date" to it.date, "price" to it.price) },
            )
        }

    private enum class TickerOperationKind {
        PURCHASE,
        SALE,
        DIVIDEND,
        CRYPTO_EXCHANGE,
    }

    private fun listTickerOperations() =
        McpTool(
            name = "list_ticker_operations",
            description = "Purchases, sales, dividends or crypto exchanges, newest first.",
            inputSchema =
                schema {
                    enum<TickerOperationKind>("kind", "Which operations to list.", required = true)
                    integer("tickerId", "Only this ticker.")
                    paging()
                },
            covers =
                listOf(
                    "TickerService.getAllPurchases",
                    "TickerService.getAllSales",
                    "TickerService.getAllDividends",
                    "TickerService.getAllCryptoExchanges",
                    "TickerService.getAllPurchasesByTicker",
                    "TickerService.getAllSalesByTicker",
                ),
        ) { args ->
            val kind =
                args.enum<TickerOperationKind>("kind") ?: throw McpToolException("kind is required")
            val tickerId = args.int("tickerId")
            val result =
                when (kind) {
                    TickerOperationKind.PURCHASE ->
                        Page.of(
                            args,
                            tickerService
                                .getAllPurchases()
                                .filter { tickerId == null || it.ticker.id == tickerId }
                                .sortedByDescending { it.walletTransaction?.date },
                        ) { it.view() }
                    TickerOperationKind.SALE ->
                        Page.of(
                            args,
                            tickerService
                                .getAllSales()
                                .filter { tickerId == null || it.ticker.id == tickerId }
                                .sortedByDescending { it.walletTransaction?.date },
                        ) { it.view() }
                    TickerOperationKind.DIVIDEND ->
                        Page.of(
                            args,
                            tickerService
                                .getAllDividends()
                                .filter { tickerId == null || it.ticker.id == tickerId }
                                .sortedByDescending { it.walletTransaction?.date },
                        ) { it.view() }
                    TickerOperationKind.CRYPTO_EXCHANGE ->
                        Page.of(
                            args,
                            tickerService
                                .getAllCryptoExchanges()
                                .filter {
                                    tickerId == null ||
                                        it.soldCrypto.id == tickerId ||
                                        it.receivedCrypto.id == tickerId
                                }.sortedByDescending { it.date },
                        ) { it.view() }
                }
            mapOf("currency" to CURRENCY, "kind" to kind) + result
        }

    private fun bondSummary(bond: Bond) =
        bond.view() +
            mapOf(
                "quantity" to bondService.getCurrentQuantity(bond),
                "averageUnitPrice" to bondService.getAverageUnitPrice(bond),
                "invested" to bondService.getTotalInvestedValue(bond),
                "accumulatedInterest" to bondService.getTotalAccumulatedInterestByBondId(bond.id!!),
            )

    private fun listBonds() =
        McpTool(
            name = "list_bonds",
            description = "Fixed income investments with quantity held, amount invested and interest so far.",
            inputSchema = schema { boolean("includeArchived", "Also list archived bonds.") },
            covers =
                listOf(
                    "BondService.getAllNonArchivedBonds",
                    "BondService.getAllArchivedBonds",
                    "BondService.getCurrentQuantity",
                    "BondService.getAverageUnitPrice",
                    "BondService.getTotalInvestedValue",
                    "BondService.getTotalAccumulatedInterestByBondId",
                ),
        ) { args ->
            val bonds =
                bondService.getAllNonArchivedBonds() +
                    if (args.boolean("includeArchived") == true) bondService.getAllArchivedBonds() else emptyList()
            mapOf("currency" to CURRENCY, "items" to bonds.map(::bondSummary))
        }

    private fun getBond() =
        McpTool(
            name = "get_bond",
            description =
                "One bond in detail: current value, interest, estimated tax on redemption, monthly balance, " +
                    "operations and monthly interest.",
            inputSchema = schema { integer("id", "Bond id.", required = true) },
            covers =
                listOf(
                    "BondService.getBondById",
                    "BondService.detail",
                    "BondService.getOperationsByBond",
                    "BondService.getMonthlyInterestHistory",
                    "BondService.getTotalProfit",
                ),
        ) { args ->
            val bond = bondService.getBondById(args.requiredInt("id"))
            val detail = bondService.detail(bond)
            bondSummary(bond) +
                mapOf(
                    "currency" to CURRENCY,
                    "currentValue" to detail.currentValue,
                    "realizedProfit" to bondService.getTotalProfit(bond),
                    "monthInterest" to detail.monthInterest,
                    "redemptionEstimate" to
                        mapOf(
                            "interestShare" to detail.netInterest.interestShare,
                            "estimatedTax" to detail.netInterest.estimatedTax,
                            "netInterest" to detail.netInterest.netInterest,
                            "taxApplicable" to detail.netInterest.taxApplicable,
                        ),
                    "monthlyBalance" to detail.monthlyBalance,
                    "operations" to bondService.getOperationsByBond(bond).map { it.view() },
                    "monthlyInterest" to
                        bondService.getMonthlyInterestHistory(bond.id!!).map {
                            mapOf(
                                "month" to it.referenceMonth,
                                "interest" to it.monthlyInterest,
                                "accumulatedInterest" to it.accumulatedInterest,
                                "finalValue" to it.finalValue,
                            )
                        },
                )
        }

    private fun compareBonds() =
        McpTool(
            name = "compare_bonds",
            description = "Return of the bonds over a period compared with the benchmarks, and interest by month.",
            inputSchema =
                schema {
                    enum<ComparisonPeriod>("period", "Period, default M12.")
                    boolean("net", "Discount the estimated taxes.")
                    boolean("includeArchived", "Include archived bonds.")
                },
            covers = listOf("BondComparisonService.comparison", "BondComparisonService.monthly"),
        ) { args ->
            val request =
                BondComparisonRequest(
                    period = args.enum<ComparisonPeriod>("period") ?: ComparisonPeriod.M12,
                    net = args.boolean("net") == true,
                    includeArchived = args.boolean("includeArchived") == true,
                )
            mapOf(
                "comparison" to comparisonView(comparisonService.comparison(request)),
                "monthly" to monthlyView(comparisonService.monthly(request)),
            )
        }

    private fun comparisonView(comparison: BondComparisonDTO) =
        mapOf(
            "bonds" to
                comparison.lines.map {
                    mapOf("bond" to ref(it.bond.id, it.bond.name), "resultPct" to it.resultPct, "points" to it.points)
                },
            "cdi" to comparison.cdi,
            "excludedForLackOfData" to comparison.excluded.map { ref(it.id, it.name) },
        )

    private fun monthlyView(monthly: BondMonthlyDTO) =
        mapOf(
            "months" to monthly.months,
            "bonds" to monthly.series.map { mapOf("bond" to ref(it.bond.id, it.bond.name), "interest" to it.values) },
            "excludedForLackOfData" to monthly.excluded.map { ref(it.id, it.name) },
        )

    private fun row(row: TickerRowDTO) =
        mapOf(
            "ticker" to row.ticker.view(),
            "value" to row.value,
            "profitLoss" to row.profitLoss,
            "returnPct" to row.returnPct,
            "weightPct" to row.weightPct,
            "dividendYieldOnCostPct" to row.dyOnCostPct,
            "dayChangePct" to row.dayChangePct,
        )

    private fun getPortfolio() =
        McpTool(
            name = "get_portfolio",
            description =
                "The stock, fund and crypto portfolio: each position with its value, result and weight, the total " +
                    "of dividends and the dividends of the last twelve months. Bonds are in list_bonds.",
            inputSchema = schema(),
            covers =
                listOf(
                    "PortfolioAnalyticsService.portfolioSnapshot",
                    "PortfolioAnalyticsService.tickerRows",
                    "PortfolioAnalyticsService.dividendPanel",
                    "PortfolioAnalyticsService.topPerformers",
                ),
        ) {
            val snapshot = analyticsService.portfolioSnapshot()
            mapOf(
                "currency" to CURRENCY,
                "totalValue" to snapshot.rows.sumOf { it.value },
                "totalDividends" to snapshot.totalDividends,
                "positions" to snapshot.rows.map(::row),
                "dividends12m" to analyticsService.dividendPanel(),
            )
        }

    private fun getPerformance() =
        McpTool(
            name = "get_performance",
            description =
                "Portfolio value, money invested and gains by month, the return compared with benchmarks and how " +
                    "much each ticker contributed.",
            inputSchema = schema { enum<PerformancePeriod>("period", "Period of the comparison, default M12.") },
            covers =
                listOf(
                    "InvestmentPerformanceService.getPerformanceData",
                    "PerformanceBenchmarkService.benchmarkSeries",
                    "PerformanceBenchmarkService.contributions",
                ),
        ) { args ->
            val period = args.enum<PerformancePeriod>("period") ?: PerformancePeriod.M12
            mapOf(
                "currency" to CURRENCY,
                "byMonth" to performanceService.getPerformanceData(),
                "benchmarks" to benchmarkService.benchmarkSeries(period),
                "contributions" to
                    benchmarkService.contributions(period).map {
                        mapOf("ticker" to ref(it.ticker.id, it.ticker.symbol), "amount" to it.amount)
                    },
            )
        }

    private fun listInvestmentTargets() =
        McpTool(
            name = "list_investment_targets",
            description = "The target share of each asset type in the portfolio.",
            inputSchema = schema(),
            covers = listOf("InvestmentTargetService.getAllActiveTargets", "InvestmentTargetService.getTargetByType"),
        ) {
            mapOf(
                "items" to
                    targetService.getAllActiveTargets().map {
                        mapOf("assetType" to it.assetType, "targetPercentage" to it.targetPercentage)
                    },
            )
        }

    private fun getMarketIndicators() =
        McpTool(
            name = "get_market_indicators",
            description =
                "Stored Selic, IPCA, currencies, indexes and commodities, with the moment of the last update.",
            inputSchema = schema(),
            covers =
                listOf(
                    "MarketService.findStoredBrazilianMarketIndicators",
                    "MarketService.findStoredMarketQuotesAndCommodities",
                ),
        ) {
            mapOf(
                "brazil" to
                    marketService.findStoredBrazilianMarketIndicators()?.let {
                        mapOf(
                            "selicTarget" to it.selicTarget,
                            "ipcaLastMonth" to it.ipcaLastMonth,
                            "ipcaLastMonthReference" to it.ipcaLastMonthReference,
                            "ipca12Months" to it.ipca12Months,
                            "updatedAt" to it.lastUpdate,
                        )
                    },
                "quotes" to
                    marketService.findStoredMarketQuotesAndCommodities()?.let {
                        mapOf(
                            "dollar" to it.dollar,
                            "euro" to it.euro,
                            "ibovespa" to it.ibovespa,
                            "bitcoin" to it.bitcoin,
                            "ethereum" to it.ethereum,
                            "gold" to it.gold,
                            "soybean" to it.soybean,
                            "coffee" to it.coffee,
                            "wheat" to it.wheat,
                            "oilBrent" to it.oilBrent,
                            "updatedAt" to it.lastUpdate,
                        )
                    },
            )
        }

    private fun getFundamentalAnalysis() =
        McpTool(
            name = "get_fundamental_analysis",
            description = "The stored fundamental analyses of a ticker, with the valuation verdict and quality score.",
            inputSchema = schema { integer("tickerId", "Ticker id.", required = true) },
            covers =
                listOf(
                    "FundamentalAnalysisService.getAllAnalysesForTicker",
                    "FundamentalScoringService.valuation",
                    "FundamentalScoringService.quality",
                    "FundamentalScoringService.sectorComparisons",
                ),
        ) { args ->
            val id = args.requiredInt("tickerId")
            val ticker =
                tickerService.getAllTickers().firstOrNull { it.id == id }
                    ?: throw McpToolException("No ticker with id $id", "NOT_FOUND")
            mapOf(
                "ticker" to ref(ticker.id, ticker.symbol),
                "items" to
                    fundamentalService.getAllAnalysesForTicker(id).map { analysis ->
                        val data =
                            FundamentalPriceOverlay.apply(
                                analysis.dataJson,
                                ticker.currentUnitValue,
                                ticker.lastUpdate,
                            )
                        val snapshot = runCatching { FundamentalParser.parse(data) }.getOrNull()
                        mapOf(
                            "periodType" to analysis.periodType,
                            "companyName" to analysis.companyName,
                            "sector" to analysis.sector,
                            "industry" to analysis.industry,
                            "currency" to analysis.currency,
                            "updatedAt" to analysis.lastUpdate,
                            "valuation" to snapshot?.let(scoringService::valuation),
                            "quality" to snapshot?.let(scoringService::quality),
                            "sectorComparisons" to scoringService.sectorComparisons(analysis),
                            "data" to McpJson.mapper.readTree(data),
                        )
                    },
            )
        }
}
