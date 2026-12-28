/*
 * Filename: AppStartupRunner.kt (original filename: AppStartupRunner.java)
 * Created on: May 4, 2025
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 *
 * Migrate to Kotlin on 10/03/2026
 */

package org.moinex.app

import jakarta.annotation.PreDestroy
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import org.moinex.common.util.APIUtils
import org.moinex.common.util.FxUtils
import org.moinex.mcp.McpServerManager
import org.moinex.service.ai.AiChatHistoryService
import org.moinex.service.creditcard.RecurringCreditCardDebtService
import org.moinex.service.investment.BondInterestCalculationService
import org.moinex.service.investment.InvestmentPerformanceService
import org.moinex.service.investment.MarketIndicatorService
import org.moinex.service.investment.MarketService
import org.moinex.service.investment.PerformanceBenchmarkService
import org.moinex.service.investment.TickerPriceHistoryService
import org.moinex.service.investment.TickerService
import org.moinex.service.release.ReleaseUpdateScheduler
import org.moinex.service.wallet.RecurringTransactionService
import org.slf4j.LoggerFactory
import org.springframework.boot.ApplicationArguments
import org.springframework.boot.ApplicationRunner
import org.springframework.stereotype.Component
import java.time.Duration
import java.time.LocalDateTime
import kotlin.time.Duration.Companion.milliseconds

@Component
class AppStartupRunner(
    private val marketService: MarketService,
    private val recurringTransactionService: RecurringTransactionService,
    private val recurringCreditCardDebtService: RecurringCreditCardDebtService,
    private val tickerPriceHistoryService: TickerPriceHistoryService,
    private val performanceBenchmarkService: PerformanceBenchmarkService,
    private val tickerService: TickerService,
    private val investmentPerformanceService: InvestmentPerformanceService,
    private val marketIndicatorService: MarketIndicatorService,
    private val bondInterestCalculationService: BondInterestCalculationService,
    private val releaseUpdateScheduler: ReleaseUpdateScheduler,
    private val aiChatHistoryService: AiChatHistoryService,
    private val mcpServerManager: McpServerManager,
) : ApplicationRunner {
    private companion object {
        const val MAX_COOLDOWN_RETRIES = 3
        val COOLDOWN_RETRY_MARGIN: Duration = Duration.ofSeconds(5)
    }

    private val logger = LoggerFactory.getLogger(AppStartupRunner::class.java)

    @Volatile
    private var isShuttingDown = false

    @PreDestroy
    fun onShutdown() {
        isShuttingDown = true
        logger.info("AppStartupRunner shutdown signal received")
    }

    override fun run(args: ApplicationArguments) {
        if (ScreenshotRunner.isEnabled()) {
            logger.info("AppStartupRunner skipped: screenshot capture mode")
            return
        }

        logger.info("AppStartupRunner started")

        releaseUpdateScheduler.start()
        mcpServerManager.startIfEnabled()

        FxUtils.launchOnBackground {
            runCatching { aiChatHistoryService.applyConfiguredRetention() }
                .onSuccess {
                    if (it >
                        0
                    ) {
                        logger.info("Assistant conversations removed by the retention limits: {}", it)
                    }
                }.onFailure {
                    logger
                        .warn("Assistant conversation retention failed: {}", it.javaClass.simpleName)
                }

            logger.info("Processing recurring wallet transactions")
            recurringTransactionService.processRecurringTransactions()

            logger.info("Processing recurring credit card debts")
            recurringCreditCardDebtService.processRecurringDebts()

            logger.info("Startup pipeline beginning")
            startupPipeline()
            logger.info("Startup pipeline completed successfully")

            retryYahooStepsAfterCooldown()
        }
    }

    /**
     * When Yahoo limited the requests during startup, waits for the end of the cooldown announced to the user and
     * repeats only the steps that depend on Yahoo, up to [MAX_COOLDOWN_RETRIES] times. Those steps skip what is
     * still fresh, so each retry asks only for what is missing. The performance snapshots are rebuilt once at the
     * end, since they are derived from the prices.
     */
    private suspend fun retryYahooStepsAfterCooldown() {
        var retries = 0

        while (retries < MAX_COOLDOWN_RETRIES) {
            val until = APIUtils.yahooGateway.cooldownUntil() ?: break
            val wait = Duration.between(LocalDateTime.now(), until).plus(COOLDOWN_RETRY_MARGIN)

            logger.info("Yahoo cooldown during startup: retrying the Yahoo steps at {}", until)
            delay(wait.toMillis().coerceAtLeast(0).milliseconds)

            if (isShuttingDown || APIUtils.isShuttingDown()) return

            updateMarketQuotesAndCommodities()
            updateTickerPrices()
            updatePriceHistory()
            retries++
        }

        if (retries > 0) recalculateSnapshots()
    }

    private suspend fun startupPipeline() =
        coroutineScope {
            val marketIndicatorStep =
                async {
                    runStep("Updating market indicator history") {
                        marketIndicatorService.updateAllIndicators()
                    }
                }

            val brazilianMarketIndicatorsStep =
                async {
                    runStep("Updating Brazilian market indicators") {
                        marketService.updateBrazilianMarketIndicatorsIfStale()
                    }
                }

            val quotesAndCommoditiesStep = async { updateMarketQuotesAndCommodities() }

            marketIndicatorStep.await()
            brazilianMarketIndicatorsStep.await()
            quotesAndCommoditiesStep.await()

            val bondInterestCalculationStep =
                async {
                    runStep("Calculating bond interest") {
                        bondInterestCalculationService.calculateInterestForAllBondsIfNeeded()
                    }
                }

            val nonArchivedTickerPricesStep = async { updateTickerPrices() }

            nonArchivedTickerPricesStep.await()

            val tickerPriceHistoryStep = async { updatePriceHistory() }

            bondInterestCalculationStep.await()
            tickerPriceHistoryStep.await()

            recalculateSnapshots()
        }

    private suspend fun updateMarketQuotesAndCommodities() =
        runStep("Updating market quotes and commodities") {
            marketService.updateMarketQuotesAndCommoditiesIfStale()
        }

    private suspend fun updateTickerPrices() =
        runStep("Updating ticker prices") {
            tickerService.updateAllNonArchivedTickersPrices()
        }

    private suspend fun updatePriceHistory() =
        runStep("Initializing price history") {
            tickerPriceHistoryService.initializePriceHistory()
            tickerPriceHistoryService.syncDailyPriceHistory()
            performanceBenchmarkService.refreshBenchmarks()
        }

    private suspend fun recalculateSnapshots() =
        runStep("Recalculating investment performance snapshots") {
            investmentPerformanceService.recalculateAllSnapshots()
        }

    private suspend fun <T> runStep(
        name: String,
        block: suspend () -> T,
    ): T? {
        if (isShuttingDown) {
            logger.info("{} skipped: Application is shutting down", name)
            return null
        }

        return runCatching {
            logger.info("Starting {}", name)
            val result = block()

            if (isShuttingDown || APIUtils.isShuttingDown()) {
                logger.info("{} completed but application is shutting down", name)
                return null
            }

            logger.info("{} completed successfully", name)
            result
        }.getOrElse { e ->
            if (isShuttingDown || APIUtils.isShuttingDown()) {
                logger.info("{} cancelled: Application is shutting down", name)
            } else {
                logger.error("{} failed", name, e)
            }
            null
        }
    }
}
