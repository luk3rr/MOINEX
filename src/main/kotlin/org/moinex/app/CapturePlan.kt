/*
 * Filename: CapturePlan.kt
 * Created on: October 29, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.app

import org.moinex.common.constant.Files
import org.moinex.common.constant.TranslationKeys
import org.moinex.service.PreferencesService
import java.nio.file.Path
import java.nio.file.Paths

enum class CaptureKind {
    SCREEN,
    NOTIFICATIONS,
    SEARCH,
    DIALOG,
    ALERT,
    FUNDAMENTAL,
    FUNDAMENTAL_FUND,
    TICKER_DETAIL,
    REBALANCE,
    TAB,
    BOND_HISTORY,
    DIALOG_STACK,
    TOASTS,
    DIALOG_RESIZE,
    DIALOG_LAYOUT,
}

/**
 * One screenshot to take. [index] is fixed per id so that the "before" and "after" captures of the same
 * screen always share a file name.
 */
data class CaptureTarget(
    val index: Int,
    val id: String,
    val kind: CaptureKind,
    val fxml: String,
    val styleSheet: String? = null,
    val settleMillis: Long = CapturePlan.DEFAULT_SETTLE_MILLIS,
    val detail: String? = null,
)

/**
 * Ordered list of screens captured by [ScreenshotRunner], and the naming rules of the output files.
 * Kept free of JavaFX types so it can be unit tested.
 */
object CapturePlan {
    const val PROPERTY_CAPTURE_DIR = "moinex.capture.dir"
    const val PROPERTY_CAPTURE_ONLY = "moinex.capture.only"
    const val WINDOW_WIDTH = 1440.0
    const val WINDOW_HEIGHT = 900.0
    const val DEFAULT_SETTLE_MILLIS = 2500L
    const val HEAVY_SETTLE_MILLIS = 4000L
    const val SAVINGS_PERFORMANCE_TAB_INDEX = "1"
    const val HOVER_SUFFIX = ":hover"
    const val HOME_NET_WORTH_PAGE_CLICKS = "2"
    const val INCOME_TAB = ":income"

    val themes: List<String> = listOf(PreferencesService.THEME_LIGHT, PreferencesService.THEME_DARK)

    val targets: List<CaptureTarget> =
        listOf(
            screen(1, "home", Files.HOME_FXML, Files.HOME_STYLE_SHEET, heavy = true),
            screen(2, "annual-summary", Files.ANNUAL_SUMMARY_FXML, Files.ANNUAL_SUMMARY_STYLE_SHEET, heavy = true),
            screen(3, "wallets", Files.WALLET_FXML, Files.WALLET_STYLE_SHEET, heavy = true),
            screen(4, "credit-cards", Files.CREDIT_CARD_FXML, Files.CREDIT_CARD_STYLE_SHEET, heavy = true),
            screen(5, "transactions", Files.TRANSACTION_FXML, Files.TRANSACTION_STYLE_SHEET, heavy = true),
            screen(6, "goals", Files.GOALS_FXML, Files.GOALS_STYLE_SHEET),
            screen(7, "plans", Files.PLANS_FXML, Files.PLANS_STYLE_SHEET, heavy = true),
            screen(8, "fire", Files.FIRE_CALCULATOR_FXML, Files.FIRE_CALCULATOR_STYLE_SHEET, heavy = true),
            screen(9, "wishlist", Files.WISHLIST_FXML, Files.WISHLIST_STYLE_SHEET, heavy = true),
            screen(
                10,
                "savings-overview",
                Files.SAVINGS_OVERVIEW_FXML,
                Files.SAVINGS_OVERVIEW_STYLE_SHEET,
                heavy = true,
            ),
            screen(
                11,
                "savings-stocks-funds",
                Files.SAVINGS_STOCKS_FUNDS_FXML,
                Files.SAVINGS_STOCKS_FUNDS_STYLE_SHEET,
            ),
            screen(12, "savings-bonds", Files.SAVINGS_BONDS_FXML, Files.SAVINGS_BONDS_STYLE_SHEET),
            screen(13, "ai-chat", Files.AI_CHAT_FXML, Files.AI_CHAT_STYLE_SHEET, heavy = true),
            screen(14, "settings", Files.SETTINGS_FXML, Files.SETTINGS_STYLE_SHEET),
            CaptureTarget(15, "notifications", CaptureKind.NOTIFICATIONS, Files.HOME_FXML, Files.HOME_STYLE_SHEET),
            CaptureTarget(16, "dialog-add-expense-error", CaptureKind.DIALOG, Files.ADD_EXPENSE_FXML),
            CaptureTarget(17, "search", CaptureKind.SEARCH, Files.HOME_FXML, Files.HOME_STYLE_SHEET),
            CaptureTarget(18, "alert-confirm", CaptureKind.ALERT, ""),
            CaptureTarget(
                19,
                "fundamental-valuation",
                CaptureKind.FUNDAMENTAL,
                Files.FUNDAMENTAL_ANALYSIS_FXML,
                detail = TranslationKeys.FUNDAMENTAL_ANALYSIS_TAB_VALUATION,
            ),
            CaptureTarget(
                20,
                "fundamental-growth",
                CaptureKind.FUNDAMENTAL,
                Files.FUNDAMENTAL_ANALYSIS_FXML,
                detail = TranslationKeys.FUNDAMENTAL_ANALYSIS_TAB_GROWTH,
            ),
            CaptureTarget(
                21,
                "fundamental-profitability",
                CaptureKind.FUNDAMENTAL,
                Files.FUNDAMENTAL_ANALYSIS_FXML,
                detail = TranslationKeys.FUNDAMENTAL_ANALYSIS_TAB_PROFITABILITY,
            ),
            CaptureTarget(
                22,
                "fundamental-fund-income",
                CaptureKind.FUNDAMENTAL_FUND,
                Files.FUNDAMENTAL_ANALYSIS_FXML,
                detail = TranslationKeys.FUNDAMENTAL_ANALYSIS_TAB_INCOME,
            ),
            CaptureTarget(23, "ticker-detail", CaptureKind.TICKER_DETAIL, Files.TICKER_DETAIL_FXML),
            screen(
                24,
                "savings-performance",
                Files.SAVINGS_PERFORMANCE_FXML,
                Files.SAVINGS_PERFORMANCE_STYLE_SHEET,
                heavy = true,
            ),
            CaptureTarget(25, "rebalance-dialog", CaptureKind.REBALANCE, Files.REBALANCE_FXML),
            CaptureTarget(
                26,
                "savings-performance-tab",
                CaptureKind.TAB,
                Files.SAVINGS_FXML,
                Files.SAVINGS_STYLE_SHEET,
                HEAVY_SETTLE_MILLIS,
                detail = SAVINGS_PERFORMANCE_TAB_INDEX,
            ),
            CaptureTarget(
                27,
                "savings-performance-hover",
                CaptureKind.TAB,
                Files.SAVINGS_FXML,
                Files.SAVINGS_STYLE_SHEET,
                HEAVY_SETTLE_MILLIS,
                detail = SAVINGS_PERFORMANCE_TAB_INDEX + HOVER_SUFFIX,
            ),
            CaptureTarget(
                28,
                "ticker-detail-hover",
                CaptureKind.TICKER_DETAIL,
                Files.TICKER_DETAIL_FXML,
                detail = HOVER_SUFFIX,
            ),
            CaptureTarget(29, "bond-interest-history", CaptureKind.BOND_HISTORY, Files.BOND_INTEREST_HISTORY_FXML),
            CaptureTarget(
                30,
                "ticker-detail-income",
                CaptureKind.TICKER_DETAIL,
                Files.TICKER_DETAIL_FXML,
                detail = INCOME_TAB,
            ),
            CaptureTarget(
                31,
                "fire-hover",
                CaptureKind.SCREEN,
                Files.FIRE_CALCULATOR_FXML,
                Files.FIRE_CALCULATOR_STYLE_SHEET,
                HEAVY_SETTLE_MILLIS,
                detail = HOVER_SUFFIX,
            ),
            CaptureTarget(
                32,
                "home-net-worth-hover",
                CaptureKind.SCREEN,
                Files.HOME_FXML,
                Files.HOME_STYLE_SHEET,
                HEAVY_SETTLE_MILLIS,
                detail = HOME_NET_WORTH_PAGE_CLICKS + HOVER_SUFFIX,
            ),
            CaptureTarget(33, "dialog-stack", CaptureKind.DIALOG_STACK, Files.ADD_EXPENSE_FXML),
            CaptureTarget(34, "toasts", CaptureKind.TOASTS, Files.HOME_FXML, Files.HOME_STYLE_SHEET),
            CaptureTarget(35, "dialog-resize", CaptureKind.DIALOG_RESIZE, Files.ADD_EXPENSE_FXML),
            CaptureTarget(
                36,
                "layout-add-wallet",
                CaptureKind.DIALOG_LAYOUT,
                Files.ADD_WALLET_FXML,
                detail = "560x420",
            ),
            CaptureTarget(
                37,
                "layout-add-wishlist-item",
                CaptureKind.DIALOG_LAYOUT,
                Files.ADD_WISHLIST_ITEM_FXML,
                detail = "700x720",
            ),
            CaptureTarget(
                38,
                "layout-add-crypto-exchange",
                CaptureKind.DIALOG_LAYOUT,
                Files.ADD_CRYPTO_EXCHANGE_FXML,
                detail = "620x720",
            ),
            CaptureTarget(
                39,
                "layout-add-income",
                CaptureKind.DIALOG_LAYOUT,
                Files.ADD_INCOME_FXML,
                detail = "640x620",
            ),
            CaptureTarget(40, "mcp-calls", CaptureKind.DIALOG_LAYOUT, Files.MCP_CALLS_FXML, detail = "820x560"),
        )

    /**
     * Targets to capture, optionally limited to the comma separated ids in [only].
     */
    fun selectedTargets(only: String?): List<CaptureTarget> {
        val ids = only?.split(",")?.map { it.trim() }?.filter { it.isNotEmpty() }
        return if (ids.isNullOrEmpty()) targets else targets.filter { it.id in ids }
    }

    fun fileName(target: CaptureTarget): String = "%02d-%s.png".format(target.index, target.id)

    fun relativePath(
        theme: String,
        target: CaptureTarget,
    ): Path = Paths.get(theme, fileName(target))

    /**
     * True when [userHome] is the real home of the person running the app, which means the capture would touch the
     * real database and preferences.
     */
    fun isRealUserHome(
        userHome: String?,
        environmentHome: String?,
    ): Boolean {
        if (userHome.isNullOrBlank() || environmentHome.isNullOrBlank()) return false
        return Paths.get(userHome).normalize() == Paths.get(environmentHome).normalize()
    }

    private fun screen(
        index: Int,
        id: String,
        fxml: String,
        styleSheet: String,
        heavy: Boolean = false,
    ): CaptureTarget =
        CaptureTarget(
            index = index,
            id = id,
            kind = CaptureKind.SCREEN,
            fxml = fxml,
            styleSheet = styleSheet,
            settleMillis = if (heavy) HEAVY_SETTLE_MILLIS else DEFAULT_SETTLE_MILLIS,
        )
}
