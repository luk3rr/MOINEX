/*
 * Filename: MainController.kt (original filename: MainController.java)
 * Created on: September 19, 2024
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 *
 * Migrate to Kotlin on 16/03/2026
 */

package org.moinex.ui.main

import javafx.animation.FadeTransition
import javafx.animation.KeyFrame
import javafx.animation.KeyValue
import javafx.animation.ParallelTransition
import javafx.animation.Timeline
import javafx.animation.TranslateTransition
import javafx.application.Platform
import javafx.fxml.FXML
import javafx.fxml.FXMLLoader
import javafx.geometry.Side
import javafx.scene.Parent
import javafx.scene.control.Button
import javafx.scene.control.ContentDisplay
import javafx.scene.control.ContextMenu
import javafx.scene.control.Label
import javafx.scene.control.MenuItem
import javafx.scene.control.TabPane
import javafx.scene.input.KeyCode
import javafx.scene.input.KeyEvent
import javafx.scene.layout.AnchorPane
import javafx.scene.layout.HBox
import javafx.scene.layout.Pane
import javafx.scene.layout.VBox
import javafx.util.Duration
import javafx.util.Pair
import org.kordamp.ikonli.javafx.FontIcon
import org.moinex.common.constant.Constants
import org.moinex.common.constant.Files
import org.moinex.common.constant.Styles
import org.moinex.common.constant.TranslationKeys
import org.moinex.common.extension.setAnchorPaneConstraints
import org.moinex.common.ui.DialogHost
import org.moinex.common.ui.Icons
import org.moinex.common.ui.ScreenActionProvider
import org.moinex.common.util.AppVersion
import org.moinex.common.util.WindowUtils
import org.moinex.mcp.write.McpDataChangedEvent
import org.moinex.service.NotificationService
import org.moinex.service.PreferencesService
import org.moinex.service.ThemeService
import org.moinex.ui.common.CalculatorController
import org.moinex.ui.common.CalendarController
import org.moinex.ui.common.NotificationToastOverlay
import org.moinex.ui.common.ToastHub
import org.moinex.ui.common.search.GlobalSearch
import org.moinex.ui.common.search.SearchAction
import org.moinex.ui.common.search.SearchActionCatalog
import org.moinex.ui.common.search.SearchEntry
import org.moinex.ui.common.search.SearchHost
import org.moinex.ui.common.search.SearchScreen
import org.slf4j.LoggerFactory
import org.springframework.context.ConfigurableApplicationContext
import org.springframework.context.event.EventListener
import org.springframework.stereotype.Controller
import java.io.IOException
import kotlin.math.abs

@Controller
class MainController(
    private val springContext: ConfigurableApplicationContext,
    private val preferencesService: PreferencesService,
    private val notificationService: NotificationService,
    private val themeService: ThemeService,
) {
    @FXML
    private lateinit var sidebar: VBox

    @FXML
    private lateinit var rootPane: AnchorPane

    @FXML
    private lateinit var footbarArea: HBox

    @FXML
    private lateinit var menuButton: Button

    @FXML
    private lateinit var homeButton: Button

    @FXML
    private lateinit var annualSummaryButton: Button

    @FXML
    private lateinit var aiChatButton: Button

    @FXML
    private lateinit var walletButton: Button

    @FXML
    private lateinit var creditCardButton: Button

    @FXML
    private lateinit var transactionButton: Button

    @FXML
    private lateinit var goalsAndPlanButton: Button

    @FXML
    private lateinit var savingsButton: Button

    @FXML
    private lateinit var settingsButton: Button

    @FXML
    private lateinit var contentArea: AnchorPane

    @FXML
    private lateinit var toggleMonetaryValuesIcon: FontIcon

    @FXML
    private lateinit var bellIcon: FontIcon

    @FXML
    private lateinit var unreadBadge: Label

    @FXML
    private lateinit var versionLabel: Label

    private var currentContent: Pair<String, String>? = null
    private var isReloadPending = false
    private var isMenuExpanded = false
    private var isNotificationPanelOpen = false
    private lateinit var sidebarButtons: Array<Button>

    private lateinit var notificationScrim: Pane
    private lateinit var notificationPanel: VBox
    private lateinit var notificationCenterController: NotificationCenterController
    private lateinit var toastOverlay: NotificationToastOverlay

    lateinit var dialogHost: DialogHost
    private lateinit var globalSearch: GlobalSearch

    @FXML
    private lateinit var screenActionsButton: Button

    private var currentScreenProvider: ScreenActionProvider? = null

    companion object {
        private val logger = LoggerFactory.getLogger(MainController::class.java)
        private const val NOTIFICATION_SCRIM_STYLE = "-fx-background-color: rgba(0,0,0,0.45);"
        private const val DRAG_THRESHOLD = 4.0
    }

    @FXML
    fun initialize() {
        versionLabel.text = "v${AppVersion.installedText()}"

        sidebarButtons =
            arrayOf(
                menuButton,
                homeButton,
                walletButton,
                creditCardButton,
                transactionButton,
                goalsAndPlanButton,
                savingsButton,
                annualSummaryButton,
                aiChatButton,
                settingsButton,
            )

        themeService.registerMainRoot(rootPane)

        rootPane.stylesheets.add(
            javaClass.getResource(Files.MAIN_STYLE_SHEET)!!.toExternalForm(),
        )

        rootPane.stylesheets.add(
            javaClass.getResource(Files.NOTIFICATION_CSS)!!.toExternalForm(),
        )

        footbarArea.stylesheets.add(
            javaClass.getResource(Files.MAIN_STYLE_SHEET)!!.toExternalForm(),
        )

        menuButton.setOnAction { toggleMenu() }

        homeButton.setOnAction {
            loadContent(Files.HOME_FXML, Files.HOME_STYLE_SHEET)
            updateSelectedButton(homeButton)
        }

        annualSummaryButton.setOnAction {
            loadContent(Files.ANNUAL_SUMMARY_FXML, Files.ANNUAL_SUMMARY_STYLE_SHEET)
            updateSelectedButton(annualSummaryButton)
        }

        walletButton.setOnAction {
            loadContent(Files.WALLET_FXML, Files.WALLET_STYLE_SHEET)
            updateSelectedButton(walletButton)
        }

        creditCardButton.setOnAction {
            loadContent(Files.CREDIT_CARD_FXML, Files.CREDIT_CARD_STYLE_SHEET)
            updateSelectedButton(creditCardButton)
        }

        transactionButton.setOnAction {
            loadContent(Files.TRANSACTION_FXML, Files.TRANSACTION_STYLE_SHEET)
            updateSelectedButton(transactionButton)
        }

        goalsAndPlanButton.setOnAction {
            loadContent(Files.GOALS_AND_PLANS_FXML, Files.GOALS_AND_PLANS_STYLE_SHEET)
            updateSelectedButton(goalsAndPlanButton)
        }

        savingsButton.setOnAction {
            loadContent(Files.SAVINGS_FXML, Files.SAVINGS_STYLE_SHEET)
            updateSelectedButton(savingsButton)
        }

        aiChatButton.setOnAction {
            loadContent(Files.AI_CHAT_FXML, Files.AI_CHAT_STYLE_SHEET)
            updateSelectedButton(aiChatButton)
        }

        settingsButton.setOnAction {
            loadContent(Files.SETTINGS_FXML, Files.SETTINGS_STYLE_SHEET)
            updateSelectedButton(settingsButton)
        }

        setupNotificationDrawer()
        setupGlobalSearch()
        setupScreenActionsButton()

        dialogHost = DialogHost(rootPane)
        WindowUtils.dialogHost = dialogHost
        dialogHost.onAllClosed = Runnable { if (isReloadPending) Platform.runLater(::reloadAfterExternalChange) }

        // Toast overlay must be added last to stay on top of everything (highest Z-order)
        toastOverlay =
            NotificationToastOverlay(
                rootPane,
                preferencesService.translate(TranslationKeys.NOTIFICATION_ACTION_OPEN_PAGE),
            )

        dialogHost.keepOnTop(toastOverlay.node)

        val toastHub = ToastHub(toastOverlay)
        toastOverlay.hub = toastHub
        WindowUtils.toastHub = toastHub

        notificationService.registerUiListener { notification ->
            toastOverlay.show(notification)
            updateUnreadBadge()
        }

        updateUnreadBadge()

        loadContent(Files.HOME_FXML, Files.HOME_STYLE_SHEET)
        updateSelectedButton(homeButton)
    }

    @FXML
    private fun handleOpenCalculator() {
        WindowUtils.openPopupWindow(
            Files.CALCULATOR_FXML,
            preferencesService.translate(TranslationKeys.MAIN_CALCULATOR),
            springContext,
            { _: CalculatorController -> },
            listOf(Runnable { }),
            preferencesService.bundle,
        )
    }

    @FXML
    private fun handleOpenCalendar() {
        WindowUtils.openPopupWindow(
            Files.CALENDAR_FXML,
            preferencesService.translate(TranslationKeys.MAIN_CALENDAR),
            springContext,
            { _: CalendarController -> },
            listOf(Runnable { }),
            preferencesService.bundle,
        )
    }

    @FXML
    private fun handleOpenSettings() {
        loadContent(Files.SETTINGS_FXML, Files.SETTINGS_STYLE_SHEET)
        updateSelectedButton(settingsButton)
    }

    @FXML
    private fun handleToggleMonetaryValues() {
        preferencesService.toggleHideMonetaryValues()

        toggleMonetaryValuesIcon.iconLiteral =
            if (preferencesService.showMonetaryValues()) Icons.SHOW else Icons.HIDE

        currentContent?.let { loadContent(it.key, it.value) }
    }

    private fun setupScreenActionsButton() {
        var lastX = 0.0
        var lastY = 0.0
        var dragged = false
        screenActionsButton.setOnMousePressed { event ->
            lastX = event.sceneX
            lastY = event.sceneY
            dragged = false
        }
        screenActionsButton.setOnMouseDragged { event ->
            val dx = event.sceneX - lastX
            val dy = event.sceneY - lastY
            if (!dragged && abs(dx) + abs(dy) < DRAG_THRESHOLD) return@setOnMouseDragged
            dragged = true
            val bounds = screenActionsButton.boundsInParent
            screenActionsButton.translateX += dx.coerceIn(-bounds.minX, rootPane.width - bounds.maxX)
            screenActionsButton.translateY += dy.coerceIn(-bounds.minY, rootPane.height - bounds.maxY)
            lastX = event.sceneX
            lastY = event.sceneY
        }
        screenActionsButton.setOnAction {
            if (!dragged) handleOpenScreenActions()
        }
    }

    private fun handleOpenScreenActions() {
        val actions = currentScreenProvider?.screenActions().orEmpty()
        if (actions.isEmpty()) return
        val menu =
            ContextMenu(
                *actions
                    .map { action -> MenuItem(action.label).apply { setOnAction { action.run() } } }
                    .toTypedArray(),
            )
        menu.show(screenActionsButton, Side.TOP, 0.0, 0.0)
    }

    @FXML
    private fun handleOpenSearch() {
        globalSearch.open()
    }

    private fun updateScreenActionsButton() {
        val visible = currentScreenProvider?.screenActions()?.isNotEmpty() == true
        screenActionsButton.isVisible = visible
        screenActionsButton.isManaged = visible
    }

    fun setGlobalSearchQuery(text: String) {
        globalSearch.setQuery(text)
    }

    private fun selectTab(index: Int) {
        (contentArea.lookup(".tab-pane") as? TabPane)?.selectionModel?.select(index)
    }

    private fun searchScreenActions(): List<SearchAction> =
        SearchActionCatalog(searchHost).screenActions(preferencesService::translate)

    private fun setupGlobalSearch() {
        globalSearch =
            GlobalSearch(
                rootPane,
                { SearchActionCatalog(searchHost).actions() + searchScreenActions() },
                preferencesService::translate,
            )
        rootPane.sceneProperty().addListener { _, _, scene ->
            scene?.addEventFilter(KeyEvent.KEY_PRESSED) { event ->
                if (event.code == KeyCode.S && event.isControlDown && !event.isAltDown && !event.isShiftDown) {
                    event.consume()
                    globalSearch.toggle()
                }
            }
        }
    }

    private val searchHost =
        object : SearchHost {
            override fun showScreen(
                screen: SearchScreen,
                tabIndex: Int?,
            ) {
                val (fxml, css, button) = screenTarget(screen)
                loadContent(fxml, css)
                updateSelectedButton(button)
                tabIndex?.let { index -> Platform.runLater { selectTab(index) } }
            }

            override fun openEntry(entry: SearchEntry) {
                val (fxml, titleKey) =
                    when (entry) {
                        SearchEntry.EXPENSE ->
                            Files.ADD_EXPENSE_FXML to
                                TranslationKeys.TRANSACTION_DIALOG_ADD_EXPENSE_TITLE
                        SearchEntry.INCOME ->
                            Files.ADD_INCOME_FXML to
                                TranslationKeys.TRANSACTION_DIALOG_ADD_INCOME_TITLE
                        SearchEntry.TRANSFER ->
                            Files.ADD_TRANSFER_FXML to
                                TranslationKeys.WALLET_DIALOG_ADD_TRANSFER_TITLE
                    }
                WindowUtils.openModalWindow(
                    fxml,
                    preferencesService.translate(titleKey),
                    springContext,
                    { _: Any -> },
                    listOf(Runnable { currentContent?.let { loadContent(it.key, it.value) } }),
                )
            }

            override fun runScreenAction(
                screen: SearchScreen,
                tabIndex: Int?,
                index: Int,
            ) {
                val (fxml, css, button) = screenTarget(screen)
                loadContent(fxml, css)
                updateSelectedButton(button)
                Platform.runLater {
                    tabIndex?.let { selectTab(it) }
                    Platform.runLater {
                        currentScreenProvider
                            ?.screenActions()
                            ?.getOrNull(index)
                            ?.run
                            ?.invoke()
                    }
                }
            }

            override fun toggleTheme() = themeService.toggleAndApply()

            override fun openCalendar() = handleOpenCalendar()

            override fun openCalculator() = handleOpenCalculator()

            override fun toggleNotifications() = handleToggleNotifications()
        }

    private fun screenTarget(screen: SearchScreen): Triple<String, String, Button> =
        when (screen) {
            SearchScreen.HOME -> Triple(Files.HOME_FXML, Files.HOME_STYLE_SHEET, homeButton)
            SearchScreen.WALLETS -> Triple(Files.WALLET_FXML, Files.WALLET_STYLE_SHEET, walletButton)
            SearchScreen.CREDIT_CARDS -> Triple(Files.CREDIT_CARD_FXML, Files.CREDIT_CARD_STYLE_SHEET, creditCardButton)
            SearchScreen.TRANSACTIONS ->
                Triple(
                    Files.TRANSACTION_FXML,
                    Files.TRANSACTION_STYLE_SHEET,
                    transactionButton,
                )
            SearchScreen.GOALS_PLANS ->
                Triple(Files.GOALS_AND_PLANS_FXML, Files.GOALS_AND_PLANS_STYLE_SHEET, goalsAndPlanButton)
            SearchScreen.SAVINGS -> Triple(Files.SAVINGS_FXML, Files.SAVINGS_STYLE_SHEET, savingsButton)
            SearchScreen.ANNUAL_SUMMARY ->
                Triple(Files.ANNUAL_SUMMARY_FXML, Files.ANNUAL_SUMMARY_STYLE_SHEET, annualSummaryButton)
            SearchScreen.AI_CHAT -> Triple(Files.AI_CHAT_FXML, Files.AI_CHAT_STYLE_SHEET, aiChatButton)
            SearchScreen.SETTINGS -> Triple(Files.SETTINGS_FXML, Files.SETTINGS_STYLE_SHEET, settingsButton)
        }

    @FXML
    private fun handleToggleNotifications() {
        if (isNotificationPanelOpen) closeNotificationPanel() else openNotificationPanel()
    }

    @EventListener
    fun onExternalDataChange(event: McpDataChangedEvent) {
        logger.debug("Data changed by the MCP tool {}", event.tool)
        Platform.runLater(::reloadAfterExternalChange)
    }

    /**
     * Loads the open screen again so that it shows the new data, waiting for the dialogs to close. The assistant and
     * the settings screens stay as they are.
     */
    private fun reloadAfterExternalChange() {
        if (!::dialogHost.isInitialized) return
        isReloadPending = dialogHost.isOpen
        if (isReloadPending) return

        currentContent
            ?.takeUnless { it.key == Files.AI_CHAT_FXML || it.key == Files.SETTINGS_FXML }
            ?.let { loadContent(it.key, it.value) }
    }

    fun loadContent(
        fxmlFile: String,
        styleSheet: String,
    ) {
        runCatching {
            val loader =
                FXMLLoader(
                    javaClass.getResource(fxmlFile),
                    preferencesService.bundle,
                )
            loader.setControllerFactory { springContext.getBean(it) }
            val newContent = loader.load<Parent>()
            currentScreenProvider = loader.getController<Any>() as? ScreenActionProvider
            currentScreenProvider?.onActionsChanged { updateScreenActionsButton() }
            updateScreenActionsButton()

            newContent.stylesheets.add(
                javaClass.getResource(styleSheet)!!.toExternalForm(),
            )

            newContent.stylesheets.add(
                javaClass.getResource(Files.COMMON_STYLE_SHEET)!!.toExternalForm(),
            )

            themeService.applyTo(newContent)
            newContent.setAnchorPaneConstraints()

            contentArea.children.clear()
            contentArea.children.add(newContent)

            currentContent = Pair(fxmlFile, styleSheet)
        }.onFailure { e ->
            when (e) {
                is IOException -> {
                    logger.error("Error loading FXML file: '{}'", fxmlFile, e)
                    logger.error(
                        "Failed to load content. FXML: '{}', StyleSheet: '{}', Error: '{}'",
                        fxmlFile,
                        styleSheet,
                        e.message,
                    )
                    e.cause?.let {
                        logger.error("Root cause: {}", it.message, it)
                    }
                }
                else -> {
                    logger.error(
                        "Unexpected exception loading content. FXML: '{}', StyleSheet: '{}'",
                        fxmlFile,
                        styleSheet,
                        e,
                    )
                }
            }
        }
    }

    private fun setupNotificationDrawer() {
        notificationScrim =
            Pane().apply {
                style = NOTIFICATION_SCRIM_STYLE
                isVisible = false
                opacity = 0.0
                setOnMouseClicked { closeNotificationPanel() }
            }
        rootPane.children.add(notificationScrim)
        notificationScrim.setAnchorPaneConstraints()

        val loader =
            FXMLLoader(
                javaClass.getResource(Files.NOTIFICATION_CENTER_FXML),
                preferencesService.bundle,
            )
        loader.setControllerFactory { springContext.getBean(it) }
        notificationPanel = loader.load()
        notificationCenterController = loader.getController()

        notificationPanel.isVisible = false
        notificationPanel.translateX = Constants.NOTIFICATION_PANEL_WIDTH

        rootPane.children.add(notificationPanel)
        AnchorPane.setTopAnchor(notificationPanel, 0.0)
        AnchorPane.setBottomAnchor(notificationPanel, 0.0)
        AnchorPane.setRightAnchor(notificationPanel, 0.0)
    }

    fun openNotificationPanel() {
        notificationCenterController.refresh()
        notificationService.markAllAsRead()

        notificationPanel.isVisible = true
        notificationScrim.isVisible = true

        val slideIn =
            TranslateTransition(Duration.millis(Constants.NOTIFICATION_DRAWER_ANIMATION_MS), notificationPanel).apply {
                fromX = Constants.NOTIFICATION_PANEL_WIDTH
                toX = 0.0
            }
        val fadeIn =
            FadeTransition(Duration.millis(Constants.NOTIFICATION_DRAWER_ANIMATION_MS), notificationScrim).apply {
                fromValue = 0.0
                toValue = 1.0
            }

        ParallelTransition(slideIn, fadeIn).play()
        isNotificationPanelOpen = true
        updateUnreadBadge()
    }

    fun closeNotificationPanel() {
        val slideOut =
            TranslateTransition(Duration.millis(Constants.NOTIFICATION_DRAWER_ANIMATION_MS), notificationPanel).apply {
                fromX = 0.0
                toX = Constants.NOTIFICATION_PANEL_WIDTH
            }
        val fadeOut =
            FadeTransition(Duration.millis(Constants.NOTIFICATION_DRAWER_ANIMATION_MS), notificationScrim).apply {
                fromValue = 1.0
                toValue = 0.0
            }

        ParallelTransition(slideOut, fadeOut)
            .apply {
                setOnFinished {
                    notificationPanel.isVisible = false
                    notificationScrim.isVisible = false
                }
            }.play()

        isNotificationPanelOpen = false
    }

    private fun updateUnreadBadge() {
        val count = notificationService.countUnread()
        unreadBadge.text = if (count > 9) "9+" else count.toString()
        unreadBadge.isVisible = count > 0
    }

    private fun updateSelectedButton(selectedButton: Button) {
        sidebarButtons.forEach { button ->
            button.styleClass.remove(Styles.SIDEBAR_SELECTED_BUTTON_STYLE)
        }
        selectedButton.styleClass.add(Styles.SIDEBAR_SELECTED_BUTTON_STYLE)
    }

    private fun toggleMenu() {
        val targetWidth =
            if (isMenuExpanded) {
                Constants.MENU_COLLAPSED_WIDTH
            } else {
                Constants.MENU_EXPANDED_WIDTH
            }

        val timeline = Timeline()
        val keyValueSidebarWidth = KeyValue(sidebar.prefWidthProperty(), targetWidth)
        val keyFrame =
            KeyFrame(
                Duration.millis(Constants.MENU_ANIMATION_DURATION),
                keyValueSidebarWidth,
            )

        timeline.keyFrames.add(keyFrame)

        if (isMenuExpanded) {
            setButtonTextVisibility(false)
        }

        timeline.setOnFinished {
            setButtonTextVisibility(isMenuExpanded)
            setButtonWidth(targetWidth)
        }

        timeline.play()
        isMenuExpanded = !isMenuExpanded
    }

    private fun setButtonTextVisibility(visible: Boolean) {
        sidebarButtons.forEach { button ->
            button.contentDisplay =
                if (visible) {
                    ContentDisplay.LEFT
                } else {
                    ContentDisplay.GRAPHIC_ONLY
                }
        }
    }

    private fun setButtonWidth(width: Double) {
        sidebarButtons.forEach { button ->
            button.prefWidth = width
        }
    }
}
