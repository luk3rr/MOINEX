/*
 * Filename: SavingsStocksFundsController.kt (original filename: SavingsStocksFundsController.java)
 * Created on: February 18, 2025
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 *
 * Migrate to Kotlin on 17/03/2026
 */

package org.moinex.ui.main

import atlantafx.base.controls.SegmentedControl
import jakarta.persistence.EntityNotFoundException
import javafx.animation.Interpolator
import javafx.animation.RotateTransition
import javafx.beans.property.SimpleObjectProperty
import javafx.beans.property.SimpleStringProperty
import javafx.fxml.FXML
import javafx.geometry.Pos
import javafx.scene.control.Button
import javafx.scene.control.TableCell
import javafx.scene.control.TableColumn
import javafx.scene.control.TableView
import javafx.scene.control.TextField
import javafx.scene.image.ImageView
import javafx.scene.input.MouseButton
import javafx.scene.layout.HBox
import javafx.scene.paint.Color
import javafx.scene.text.Text
import javafx.util.Callback
import javafx.util.Duration
import org.kordamp.ikonli.javafx.FontIcon
import org.moinex.common.constant.Constants
import org.moinex.common.constant.Files
import org.moinex.common.constant.Styles
import org.moinex.common.constant.TranslationKeys
import org.moinex.common.extension.isValidForFundamentalAnalysis
import org.moinex.common.ui.RowAction
import org.moinex.common.ui.RowContextMenu
import org.moinex.common.ui.ScreenActionProvider
import org.moinex.common.ui.SegmentedFilter
import org.moinex.common.ui.SparklineCell
import org.moinex.common.ui.SparklineGeometry
import org.moinex.common.util.APIUtils
import org.moinex.common.util.FxUtils
import org.moinex.common.util.UIUtils
import org.moinex.common.util.WindowUtils
import org.moinex.exception.MoinexException
import org.moinex.model.dto.PortfolioSnapshotDTO
import org.moinex.model.dto.TickerRowDTO
import org.moinex.model.dto.TickerSort
import org.moinex.model.enums.AssetType
import org.moinex.model.enums.NotificationType
import org.moinex.model.investment.Ticker
import org.moinex.service.NotificationService
import org.moinex.service.PreferencesService
import org.moinex.service.investment.PortfolioAnalyticsService
import org.moinex.service.investment.TickerPriceHistoryService
import org.moinex.service.investment.TickerService
import org.moinex.service.investment.YahooCooldownMessage
import org.moinex.ui.dialog.investment.create.AddCryptoExchangeController
import org.moinex.ui.dialog.investment.create.AddDividendController
import org.moinex.ui.dialog.investment.create.AddTickerController
import org.moinex.ui.dialog.investment.create.AddTickerPurchaseController
import org.moinex.ui.dialog.investment.create.AddTickerSaleController
import org.moinex.ui.dialog.investment.update.EditTickerController
import org.moinex.ui.dialog.investment.view.ArchivedTickersController
import org.moinex.ui.dialog.investment.view.FundamentalAnalysisController
import org.moinex.ui.dialog.investment.view.InvestmentTransactionsController
import org.moinex.ui.dialog.investment.view.TickerDetailController
import org.slf4j.LoggerFactory
import org.springframework.context.ConfigurableApplicationContext
import org.springframework.stereotype.Controller
import java.math.BigDecimal
import java.math.RoundingMode
import java.text.MessageFormat

@Controller
class SavingsStocksFundsController(
    private val tickerService: TickerService,
    private val tickerPriceHistoryService: TickerPriceHistoryService,
    private val portfolioAnalyticsService: PortfolioAnalyticsService,
    private val springContext: ConfigurableApplicationContext,
    private val preferencesService: PreferencesService,
    private val notificationService: NotificationService,
) : ScreenActionProvider {
    @FXML
    private lateinit var stocksFundsNetCapitalLabel: Text

    @FXML
    private lateinit var stocksFundsTabNetCapitalInvestedField: Text

    @FXML
    private lateinit var stocksFundsCurrentValueLabel: Text

    @FXML
    private lateinit var stocksFundsTabCurrentValueField: Text

    @FXML
    private lateinit var stocksFundsProfitLossLabel: Text

    @FXML
    private lateinit var stocksFundsTabProfitLossField: Text

    @FXML
    private lateinit var stocksFundsDividendsLabel: Text

    @FXML
    private lateinit var stocksFundsTabDividendsReceivedField: Text

    @FXML
    private lateinit var stocksFundsTabTickerTable: TableView<Ticker>

    @FXML
    private lateinit var stocksFundsTabTickerSearchField: TextField

    @FXML
    private lateinit var stocksFundsFilterGroup: HBox

    @FXML
    private lateinit var stocksFundsTypeSegment: SegmentedControl

    @FXML
    private lateinit var stocksFundsSortSegment: SegmentedControl

    @FXML
    private lateinit var updatePortfolioPricesButton: Button

    @FXML
    private lateinit var updatePricesButtonIcon: FontIcon

    private lateinit var typeFilter: SegmentedFilter<AssetType?>
    private lateinit var sortFilter: SegmentedFilter<TickerSort>
    private var rowsById: Map<Int, TickerRowDTO> = emptyMap()
    private var snapshot: PortfolioSnapshotDTO? = null
    private var refreshSequence = 0
    private var isUpdatingPortfolioPrices = false
    private var updatePricesRotation: RotateTransition? = null

    @FXML
    override fun screenContext(): String = preferencesService.translate(TranslationKeys.SAVINGS_TAB_STOCKS_FUNDS)

    override fun screenActions(): List<RowAction> =
        listOf(
            RowAction(preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_BUTTON_DETAIL)) {
                handleViewTickerDetail()
            },
            RowAction(preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_BUTTON_REGISTER_TICKER)) {
                handleRegisterTicker()
            },
            RowAction(preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_BUTTON_TICKER_ARCHIVE)) {
                handleOpenTickerArchive()
            },
            RowAction(preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_BUTTON_EXCHANGE_CRYPTOS)) {
                handleAddCryptoExchange()
            },
            RowAction(preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_BUTTON_SHOW_TRANSACTIONS)) {
                handleShowTransactions()
            },
        )

    fun initialize() {
        RowContextMenu.install(
            stocksFundsTabTickerTable,
            listOf(
                RowAction(preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_BUTTON_DETAIL)) {
                    handleViewTickerDetail()
                },
                RowAction(
                    preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_BUTTON_EDIT),
                ) { handleEditTicker() },
                RowAction(
                    preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_BUTTON_REFRESH_DATA),
                ) { handleRefreshTickerData() },
                RowAction(
                    preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_BUTTON_RESET_HISTORY),
                ) { handleResetTickerHistory() },
                RowAction(
                    preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_BUTTON_DELETE),
                ) { handleDeleteTicker() },
                RowAction(
                    preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_BUTTON_BUY_TICKER),
                ) { handleBuyTicker() },
                RowAction(
                    preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_BUTTON_SELL_TICKER),
                ) { handleSellTicker() },
                RowAction(preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_BUTTON_ADD_DIVIDEND)) {
                    handleAddDividend()
                },
                RowAction(
                    preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_BUTTON_FUNDAMENTAL_ANALYSIS),
                ) {
                    handleViewFundamentalAnalysis()
                },
            ),
        )
        val searchWidth = stocksFundsFilterGroup.widthProperty()
        stocksFundsTabTickerSearchField.prefWidthProperty().bind(searchWidth)
        stocksFundsTabTickerSearchField.minWidthProperty().bind(searchWidth)
        stocksFundsTabTickerSearchField.maxWidthProperty().bind(searchWidth)
        configureTableView()
        populateFilters()
        openDetailOnDoubleClick()

        updatePortfolioIndicators()

        if (isUpdatingPortfolioPrices) {
            setOffUpdatePortfolioPricesButton()
        } else {
            setOnUpdatePortfolioPricesButton()
        }

        configureListeners()
        applyThemeColors()
    }

    private fun applyThemeColors() {
        val color = if (preferencesService.isDarkMode()) Color.web("#F8F8F2") else Color.BLACK
        listOf(
            stocksFundsNetCapitalLabel,
            stocksFundsTabNetCapitalInvestedField,
            stocksFundsCurrentValueLabel,
            stocksFundsTabCurrentValueField,
            stocksFundsProfitLossLabel,
            stocksFundsTabProfitLossField,
            stocksFundsDividendsLabel,
            stocksFundsTabDividendsReceivedField,
        ).forEach { it.fill = color }
    }

    @FXML
    fun handleRegisterTicker() {
        WindowUtils.openModalWindow(
            Files.ADD_TICKER_FXML,
            preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_ADD_TICKER_TITLE),
            springContext,
            { _: AddTickerController -> },
            listOf(Runnable { updatePortfolioIndicators() }),
        )
    }

    @FXML
    fun handleBuyTicker() {
        val selectedTicker = stocksFundsTabTickerTable.selectionModel.selectedItem

        if (selectedTicker == null) {
            WindowUtils.showInformationDialog(
                preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_NO_SELECTION_TITLE),
                preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_NO_SELECTION_BUY_MESSAGE),
            )
            return
        }

        WindowUtils.openModalWindow(
            Files.BUY_TICKER_FXML,
            preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_BUY_TICKER_TITLE),
            springContext,
            { controller: AddTickerPurchaseController -> controller.initializeTicker(selectedTicker) },
            listOf(Runnable { updatePortfolioIndicators() }),
        )
    }

    @FXML
    fun handleSellTicker() {
        val selectedTicker = stocksFundsTabTickerTable.selectionModel.selectedItem

        if (selectedTicker == null) {
            WindowUtils.showInformationDialog(
                preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_NO_SELECTION_TITLE),
                preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_NO_SELECTION_SELL_MESSAGE),
            )
            return
        }

        WindowUtils.openModalWindow(
            Files.SALE_TICKER_FXML,
            preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_SELL_TICKER_TITLE),
            springContext,
            { controller: AddTickerSaleController -> controller.initializeTicker(selectedTicker) },
            listOf(Runnable { updatePortfolioIndicators() }),
        )
    }

    @FXML
    fun handleAddDividend() {
        val selectedTicker = stocksFundsTabTickerTable.selectionModel.selectedItem

        if (selectedTicker == null) {
            WindowUtils.showInformationDialog(
                preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_NO_SELECTION_TITLE),
                preferencesService.translate(
                    TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_NO_SELECTION_ADD_DIVIDEND_MESSAGE,
                ),
            )
            return
        }

        WindowUtils.openModalWindow(
            Files.ADD_DIVIDEND_FXML,
            preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_ADD_DIVIDEND_TITLE),
            springContext,
            { controller: AddDividendController -> controller.initializeTicker(selectedTicker) },
            listOf(Runnable { updatePortfolioIndicators() }),
        )
    }

    @FXML
    fun handleAddCryptoExchange() {
        val selectedTicker = stocksFundsTabTickerTable.selectionModel.selectedItem

        WindowUtils.openModalWindow(
            Files.ADD_CRYPTO_EXCHANGE_FXML,
            preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_ADD_CRYPTO_EXCHANGE_TITLE),
            springContext,
            { controller: AddCryptoExchangeController ->
                selectedTicker?.let { controller.setFromCryptoComboBox(it) }
            },
            listOf(Runnable { updatePortfolioIndicators() }),
        )
    }

    @FXML
    fun handleOpenTickerArchive() {
        WindowUtils.openModalWindow(
            Files.ARCHIVED_TICKERS_FXML,
            preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_TICKER_ARCHIVE_TITLE),
            springContext,
            { _: ArchivedTickersController -> },
            listOf(Runnable { updatePortfolioIndicators() }),
        )
    }

    @FXML
    fun handleShowTransactions() {
        WindowUtils.openModalWindow(
            Files.INVESTMENT_TRANSACTIONS_FXML,
            preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_INVESTMENT_TRANSACTIONS_TITLE),
            springContext,
            { _: InvestmentTransactionsController -> },
            listOf(Runnable { updatePortfolioIndicators() }),
        )
    }

    @FXML
    fun handleUpdatePortfolioPrices() {
        setOffUpdatePortfolioPricesButton()

        FxUtils.launchBackgroundThenUI(
            background = {
                runCatching {
                    val tickers = stocksFundsTabTickerTable.items.toList()
                    APIUtils.withoutYahooCooldown {
                        tickerService.updateTickersPriceFromApi(tickers).also {
                            tickerPriceHistoryService.syncDailyPriceHistory(tickers, force = true)
                        }
                    }
                }
            },
            onUI = { result ->
                result
                    .onSuccess { failed ->
                        when {
                            failed.isEmpty() -> {
                                notificationService.send(
                                    type = NotificationType.SUCCESS,
                                    title =
                                        preferencesService.translate(
                                            TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_UPDATE_PRICES_SUCCESS_TITLE,
                                        ),
                                    message =
                                        preferencesService.translate(
                                            TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_UPDATE_PRICES_SUCCESS_MESSAGE,
                                        ),
                                )
                            }
                            failed.size == stocksFundsTabTickerTable.items.size -> {
                                notificationService.send(
                                    type = NotificationType.ERROR,
                                    title =
                                        preferencesService.translate(
                                            TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_UPDATE_PRICES_ERROR_TITLE,
                                        ),
                                    message =
                                        preferencesService.translate(
                                            TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_UPDATE_PRICES_ERROR_ALL_FAILED,
                                        ),
                                )
                            }
                            else -> {
                                val failedSymbols = failed.joinToString(", ") { it.symbol }
                                notificationService.send(
                                    type = NotificationType.INFO,
                                    title =
                                        preferencesService.translate(
                                            TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_UPDATE_PRICES_ERROR_TITLE,
                                        ),
                                    message =
                                        preferencesService.translate(
                                            TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_UPDATE_PRICES_ERROR_SOME_FAILED,
                                        ) + "\n$failedSymbols",
                                )
                            }
                        }
                    }.onFailure { e ->
                        notificationService.send(
                            type = NotificationType.ERROR,
                            title = preferencesService.translate(TranslationKeys.DIALOG_ERROR_TITLE),
                            message = failureMessage(e),
                        )
                    }

                setOnUpdatePortfolioPricesButton()
                updatePortfolioIndicators()
            },
        )
    }

    private fun failureMessage(error: Throwable): String =
        if (error is MoinexException.YahooCooldownException) {
            YahooCooldownMessage.text(
                preferencesService.translate(TranslationKeys.YAHOO_COOLDOWN_MESSAGE),
                error.until,
            )
        } else {
            error.message ?: ""
        }

    fun handleRefreshTickerData() {
        val selectedTicker = stocksFundsTabTickerTable.selectionModel.selectedItem ?: return
        refreshTicker(selectedTicker, rebuildHistory = false)
    }

    fun handleResetTickerHistory() {
        val selectedTicker = stocksFundsTabTickerTable.selectionModel.selectedItem ?: return

        val confirmed =
            WindowUtils.showConfirmationDialog(
                "${preferencesService.translate(
                    TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_RESET_HISTORY_CONFIRM_TITLE,
                )} ${selectedTicker.name} (${selectedTicker.symbol})",
                preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_RESET_HISTORY_CONFIRM_MESSAGE),
                preferencesService.bundle,
                danger = true,
            )

        if (confirmed) {
            refreshTicker(selectedTicker, rebuildHistory = true)
        }
    }

    private fun refreshTicker(
        ticker: Ticker,
        rebuildHistory: Boolean,
    ) {
        if (isUpdatingPortfolioPrices) return

        setOffUpdatePortfolioPricesButton()

        FxUtils.launchBackgroundThenUI(
            background = {
                runCatching {
                    APIUtils.withoutYahooCooldown {
                        check(tickerService.updateTickersPriceFromApi(listOf(ticker)).isEmpty()) {
                            preferencesService.translate(
                                TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_REFRESH_TICKER_ERROR_MESSAGE,
                            )
                        }

                        if (rebuildHistory) {
                            tickerPriceHistoryService.rebuildPriceHistory(ticker)
                        } else {
                            tickerPriceHistoryService.syncDaily(ticker)
                        }
                    }
                }
            },
            onUI = { result ->
                result
                    .onSuccess {
                        notificationService.send(
                            type = NotificationType.SUCCESS,
                            title =
                                preferencesService.translate(
                                    TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_UPDATE_PRICES_SUCCESS_TITLE,
                                ),
                            message =
                                preferencesService.translate(
                                    if (rebuildHistory) {
                                        TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_RESET_HISTORY_SUCCESS_MESSAGE
                                    } else {
                                        TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_REFRESH_TICKER_SUCCESS_MESSAGE
                                    },
                                ) + "\n${ticker.symbol}",
                        )
                    }.onFailure { e ->
                        logger.warn("Failed to refresh {}: {}", ticker.symbol, e.message)
                        notificationService.send(
                            type = NotificationType.ERROR,
                            title =
                                preferencesService.translate(
                                    TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_UPDATE_PRICES_ERROR_TITLE,
                                ),
                            message = "${failureMessage(e)}\n${ticker.symbol}",
                        )
                    }

                setOnUpdatePortfolioPricesButton()
                updatePortfolioIndicators()
            },
        )
    }

    @FXML
    fun handleEditTicker() {
        val selectedTicker = stocksFundsTabTickerTable.selectionModel.selectedItem

        if (selectedTicker == null) {
            WindowUtils.showInformationDialog(
                preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_NO_SELECTION_TITLE),
                preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_NO_SELECTION_EDIT_MESSAGE),
            )
            return
        }

        WindowUtils.openModalWindow(
            Files.EDIT_TICKER_FXML,
            preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_EDIT_TICKER_TITLE),
            springContext,
            { controller: EditTickerController -> controller.setTicker(selectedTicker) },
            listOf(Runnable { updatePortfolioIndicators() }),
        )
    }

    @FXML
    fun handleViewTickerDetail() {
        val selectedTicker = stocksFundsTabTickerTable.selectionModel.selectedItem

        if (selectedTicker == null) {
            WindowUtils.showInformationDialog(
                preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_NO_SELECTION_TITLE),
                preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_NO_SELECTION_MESSAGE),
            )
            return
        }

        WindowUtils.openModalWindow(
            Files.TICKER_DETAIL_FXML,
            MessageFormat.format(
                preferencesService.translate(TranslationKeys.TICKER_DETAIL_TITLE),
                selectedTicker.symbol,
            ),
            springContext,
            { controller: TickerDetailController ->
                controller.setTicker(
                    selectedTicker,
                    if (selectedTicker.isValidForFundamentalAnalysis()) {
                        { openFundamentalAnalysis(selectedTicker) }
                    } else {
                        null
                    },
                )
            },
            emptyList(),
        )
    }

    private fun openDetailOnDoubleClick() {
        stocksFundsTabTickerTable.setOnMouseClicked { event ->
            if (event.clickCount == 2 &&
                event.button == MouseButton.PRIMARY &&
                stocksFundsTabTickerTable.selectionModel.selectedItem != null
            ) {
                handleViewTickerDetail()
            }
        }
    }

    @FXML
    fun handleViewFundamentalAnalysis() {
        val selectedTicker = stocksFundsTabTickerTable.selectionModel.selectedItem

        if (selectedTicker == null) {
            WindowUtils.showInformationDialog(
                preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_NO_SELECTION_TITLE),
                preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_NO_SELECTION_MESSAGE),
            )
            return
        }

        if (!selectedTicker.isValidForFundamentalAnalysis()) {
            WindowUtils.showInformationDialog(
                preferencesService.translate(TranslationKeys.FUNDAMENTAL_ANALYSIS_ERROR_INVALID_TICKER_TYPE_TITLE),
                preferencesService.translate(TranslationKeys.FUNDAMENTAL_ANALYSIS_ERROR_INVALID_TICKER_TYPE_MESSAGE),
            )
            return
        }

        openFundamentalAnalysis(selectedTicker)
    }

    private fun openFundamentalAnalysis(selectedTicker: Ticker) {
        WindowUtils.openModalWindow(
            Files.FUNDAMENTAL_ANALYSIS_FXML,
            MessageFormat.format(
                preferencesService.translate(TranslationKeys.FUNDAMENTAL_ANALYSIS_DIALOG_TITLE),
                selectedTicker.symbol,
            ),
            springContext,
            { controller: FundamentalAnalysisController ->
                controller.setTicker(selectedTicker)
                controller.loadAnalysis()
            },
            emptyList(),
        )
    }

    @FXML
    fun handleDeleteTicker() {
        val selectedTicker = stocksFundsTabTickerTable.selectionModel.selectedItem

        if (selectedTicker == null) {
            WindowUtils.showInformationDialog(
                preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_NO_SELECTION_TITLE),
                preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_NO_SELECTION_DELETE_MESSAGE),
            )
            return
        }

        if (tickerService.getTransactionCountByTicker(selectedTicker.id!!) > 0) {
            WindowUtils.showErrorDialog(
                preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_HAS_TRANSACTIONS_TITLE),
                preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_HAS_TRANSACTIONS_MESSAGE),
            )
            return
        }

        val confirmed =
            WindowUtils.showConfirmationDialog(
                "${preferencesService.translate(
                    TranslationKeys.SAVINGS_STOCKS_FUNDS_DIALOG_CONFIRMATION_DELETE_TITLE,
                )} " +
                    "${selectedTicker.name} (${selectedTicker.symbol})",
                "",
                preferencesService.bundle,
                danger = true,
            )

        if (confirmed) {
            runCatching {
                tickerService.deleteTicker(selectedTicker.id!!)
                updatePortfolioIndicators()
            }.onFailure { e ->
                when (e) {
                    is EntityNotFoundException, is IllegalStateException -> {
                        WindowUtils.showErrorDialog(
                            preferencesService.translate(TranslationKeys.DIALOG_ERROR_TITLE),
                            e.message ?: "",
                        )
                    }

                    else -> throw e
                }
            }
        }
    }

    private fun applyTotals(snapshot: PortfolioSnapshotDTO) {
        val netCapitalInvested =
            snapshot.rows
                .map { it.ticker.averageUnitValue.multiply(it.ticker.currentQuantity) }
                .fold(BigDecimal.ZERO, BigDecimal::add)
        val currentValue = snapshot.rows.map { it.value }.fold(BigDecimal.ZERO, BigDecimal::add)

        stocksFundsTabNetCapitalInvestedField.text = UIUtils.formatCurrency(netCapitalInvested)
        stocksFundsTabCurrentValueField.text = UIUtils.formatCurrency(currentValue)
        stocksFundsTabProfitLossField.text = UIUtils.formatCurrency(currentValue.subtract(netCapitalInvested))
        stocksFundsTabDividendsReceivedField.text = UIUtils.formatCurrency(snapshot.totalDividends)
    }

    /**
     * Reloads the portfolio in the background and then redraws the totals and the table, so that opening the screen or
     * closing a dialog never waits for the database on the interface thread. An answer that arrives after a newer
     * request is dropped.
     */
    private fun updatePortfolioIndicators() {
        val request = ++refreshSequence

        FxUtils.launchBackgroundThenUI(
            background = { runCatching { portfolioAnalyticsService.portfolioSnapshot() } },
            onUI = { result ->
                if (request != refreshSequence) return@launchBackgroundThenUI

                result
                    .onSuccess {
                        snapshot = it
                        applyTotals(it)
                        updateTransactionTableView()
                    }.onFailure { logger.error("Could not load the portfolio", it) }
            },
        )
    }

    private fun updateTransactionTableView() {
        val loaded = snapshot ?: return
        val similarTextOrId = stocksFundsTabTickerSearchField.text.lowercase()

        val rows =
            PortfolioAnalyticsService
                .filterAndSort(loaded.rows, typeFilter.value, sortFilter.value)
                .filter { row ->
                    val ticker = row.ticker
                    if (similarTextOrId.isEmpty()) {
                        true
                    } else {
                        listOf(
                            ticker.name.lowercase(),
                            ticker.symbol.lowercase(),
                            ticker.type.toString().lowercase(),
                            ticker.currentQuantity.toString(),
                            ticker.currentUnitValue.toString(),
                            ticker.currentQuantity.multiply(ticker.currentUnitValue).toString(),
                            ticker.averageUnitValue.toString(),
                        ).any { it.contains(similarTextOrId) }
                    }
                }

        rowsById = rows.associateBy { it.ticker.id!! }
        stocksFundsTabTickerTable.items.setAll(rows.map { it.ticker })
        stocksFundsTabTickerTable.refresh()
    }

    private fun populateFilters() {
        val typeOptions =
            listOf<Pair<String, AssetType?>>(
                preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_FILTER_ALL) to null,
            ) +
                listOf(AssetType.STOCK, AssetType.REIT, AssetType.ETF, AssetType.FUND, AssetType.CRYPTOCURRENCY)
                    .map { UIUtils.translateAssetType(it) to it }

        typeFilter = SegmentedFilter(stocksFundsTypeSegment, typeOptions)

        sortFilter =
            SegmentedFilter(
                stocksFundsSortSegment,
                listOf(
                    preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_SORT_NAME) to TickerSort.NAME,
                    preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_SORT_RETURN) to
                        TickerSort.RETURN,
                    preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_SORT_WEIGHT) to
                        TickerSort.WEIGHT,
                    preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_SORT_DAY) to
                        TickerSort.DAY_CHANGE,
                ),
            )
    }

    private fun configureListeners() {
        stocksFundsTabTickerSearchField.textProperty().addListener { _, _, _ -> updateTransactionTableView() }
        typeFilter.onChange { updateTransactionTableView() }
        sortFilter.onChange {
            stocksFundsTabTickerTable.sortOrder.clear()
            updateTransactionTableView()
        }
    }

    private fun configureTableView() {
        stocksFundsTabTickerTable.columns.addAll(
            createIdColumn(),
            createLogoColumn(),
            createStringColumn(
                TranslationKeys.SAVINGS_STOCKS_FUNDS_TABLE_HEADER_NAME,
            ) { it.name },
            createStringColumn(
                TranslationKeys.SAVINGS_STOCKS_FUNDS_TABLE_HEADER_SYMBOL,
            ) { it.symbol },
            createStringColumn(
                TranslationKeys.SAVINGS_STOCKS_FUNDS_TABLE_HEADER_TYPE,
            ) { UIUtils.translateAssetType(it.type) },
            createObjectColumn(
                TranslationKeys.SAVINGS_STOCKS_FUNDS_TABLE_HEADER_QUANTITY_OWNED,
            ) { it.currentQuantity },
            createStringColumn(
                TranslationKeys.SAVINGS_STOCKS_FUNDS_TABLE_HEADER_UNIT_PRICE,
            ) { UIUtils.formatCurrencyDynamic(it.currentUnitValue) },
            createStringColumn(
                TranslationKeys.SAVINGS_STOCKS_FUNDS_TABLE_HEADER_TOTAL_VALUE,
            ) { UIUtils.formatCurrencyDynamic(it.currentQuantity.multiply(it.currentUnitValue)) },
            createStringColumn(
                TranslationKeys.SAVINGS_STOCKS_FUNDS_TABLE_HEADER_AVERAGE_UNIT_PRICE,
            ) { UIUtils.formatCurrencyDynamic(it.averageUnitValue) },
            createSparklineColumn(),
            createPercentColumn(TranslationKeys.SAVINGS_STOCKS_FUNDS_TABLE_HEADER_RETURN, signed = true) {
                it.returnPct
            },
            createPercentColumn(TranslationKeys.SAVINGS_STOCKS_FUNDS_TABLE_HEADER_DAY_CHANGE, signed = true) {
                it.dayChangePct
            },
            createPercentColumn(TranslationKeys.SAVINGS_STOCKS_FUNDS_TABLE_HEADER_WEIGHT, signed = false) {
                it.weightPct
            },
            createPercentColumn(TranslationKeys.SAVINGS_STOCKS_FUNDS_TABLE_HEADER_DY_ON_COST, signed = false) {
                it.dyOnCostPct
            },
            createStringColumn(
                TranslationKeys.SAVINGS_STOCKS_FUNDS_TABLE_HEADER_LAST_UPDATE,
            ) { UIUtils.formatDateTimeForDisplay(it.lastUpdate) }.apply {
                minWidth = LAST_UPDATE_COLUMN_WIDTH
                prefWidth = LAST_UPDATE_COLUMN_WIDTH
            },
        )

        stocksFundsTabTickerTable.style = "${stocksFundsTabTickerTable.style}-fx-fixed-cell-size: 45px;"
    }

    private fun createSparklineColumn(): TableColumn<Ticker, List<BigDecimal>> =
        TableColumn<Ticker, List<BigDecimal>>(
            preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_TABLE_HEADER_TREND),
        ).apply {
            setCellValueFactory { SimpleObjectProperty(rowsById[it.value.id]?.sparkline.orEmpty()) }
            comparator =
                compareBy { series: List<BigDecimal> ->
                    if (series.size < SparklineGeometry.MIN_POINTS || series.first().signum() == 0) {
                        null
                    } else {
                        series.last().divide(series.first(), SPARKLINE_SORT_SCALE, RoundingMode.HALF_UP)
                    }
                }.let { Comparator.nullsFirst(it) }
            cellFactory = Callback { SparklineCell(preferencesService::isDarkMode) }
            prefWidth = SPARKLINE_COLUMN_WIDTH
            minWidth = SPARKLINE_COLUMN_WIDTH
            maxWidth = SPARKLINE_COLUMN_WIDTH
            isResizable = false
        }

    private fun createPercentColumn(
        headerKey: String,
        signed: Boolean,
        valueExtractor: (TickerRowDTO) -> BigDecimal?,
    ): TableColumn<Ticker, BigDecimal> =
        TableColumn<Ticker, BigDecimal>(preferencesService.translate(headerKey)).apply {
            setCellValueFactory { SimpleObjectProperty(rowsById[it.value.id]?.let(valueExtractor)) }
            comparator = compareBy(nullsFirst()) { value: BigDecimal? -> value }
            cellFactory =
                Callback {
                    object : TableCell<Ticker, BigDecimal>() {
                        override fun updateItem(
                            item: BigDecimal?,
                            empty: Boolean,
                        ) {
                            super.updateItem(item, empty)
                            styleClass.removeAll(Styles.POSITIVE_BALANCE_STYLE, Styles.NEGATIVE_BALANCE_STYLE)
                            alignment = Pos.CENTER_RIGHT
                            text = if (empty) null else formatPercentCell(item, signed)
                            if (!empty && signed && item != null && item.signum() != 0) {
                                styleClass.add(
                                    if (item.signum() >
                                        0
                                    ) {
                                        Styles.POSITIVE_BALANCE_STYLE
                                    } else {
                                        Styles.NEGATIVE_BALANCE_STYLE
                                    },
                                )
                            }
                        }
                    }
                }
        }

    private fun formatPercentCell(
        value: BigDecimal?,
        signed: Boolean,
    ): String {
        if (value == null) return Constants.NA_DATA

        val sign =
            when {
                !signed -> ""
                value.signum() > 0 -> "+ "
                value.signum() < 0 -> "− "
                else -> ""
            }

        return sign + UIUtils.formatPercentageForFundamentalAnalysis(value.abs())
    }

    private fun createIdColumn(): TableColumn<Ticker, Int> =
        TableColumn<Ticker, Int>(
            preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_TABLE_HEADER_ID),
        ).apply {
            setCellValueFactory { SimpleObjectProperty(it.value.id) }
            cellFactory = UIUtils.createCellFactory(Pos.CENTER)
        }

    private fun createLogoColumn(): TableColumn<Ticker, ImageView> =
        TableColumn<Ticker, ImageView>("").apply {
            setCellValueFactory { SimpleObjectProperty(UIUtils.loadTickerLogo(it.value, 40.0)) }
            cellFactory = UIUtils.createCellFactory(Pos.CENTER)
            prefWidth = 45.0
            maxWidth = 45.0
            minWidth = 45.0
            isResizable = false
        }

    private fun createStringColumn(
        headerKey: String,
        alignment: Pos = Pos.CENTER_LEFT,
        valueExtractor: (Ticker) -> String,
    ): TableColumn<Ticker, String> =
        TableColumn<Ticker, String>(preferencesService.translate(headerKey)).apply {
            setCellValueFactory { SimpleStringProperty(valueExtractor(it.value)) }
            cellFactory = UIUtils.createCellFactory(alignment)
        }

    private fun <T> createObjectColumn(
        headerKey: String,
        alignment: Pos = Pos.CENTER_LEFT,
        valueExtractor: (Ticker) -> T,
    ): TableColumn<Ticker, T> =
        TableColumn<Ticker, T>(preferencesService.translate(headerKey)).apply {
            setCellValueFactory { SimpleObjectProperty(valueExtractor(it.value)) }
            cellFactory = UIUtils.createCellFactory(alignment)
        }

    private fun setOffUpdatePortfolioPricesButton() {
        updatePricesRotation?.stop()
        updatePricesRotation =
            RotateTransition(Duration.seconds(1.0), updatePricesButtonIcon).apply {
                byAngle = -360.0
                cycleCount = RotateTransition.INDEFINITE
                interpolator = Interpolator.LINEAR
                play()
            }
        updatePortfolioPricesButton.isDisable = true
        updatePortfolioPricesButton.text =
            preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_BUTTON_UPDATING)

        isUpdatingPortfolioPrices = true
    }

    private fun setOnUpdatePortfolioPricesButton() {
        updatePricesRotation?.stop()
        updatePricesRotation = null
        updatePricesButtonIcon.rotate = 0.0
        updatePortfolioPricesButton.isDisable = false
        updatePortfolioPricesButton.text =
            preferencesService.translate(TranslationKeys.SAVINGS_STOCKS_FUNDS_BUTTON_UPDATE_PRICES)

        isUpdatingPortfolioPrices = false
    }

    companion object {
        private val logger = LoggerFactory.getLogger(SavingsStocksFundsController::class.java)
        private const val SPARKLINE_COLUMN_WIDTH = 100.0
        private const val LAST_UPDATE_COLUMN_WIDTH = 150.0
        private const val SPARKLINE_SORT_SCALE = 6
    }
}
