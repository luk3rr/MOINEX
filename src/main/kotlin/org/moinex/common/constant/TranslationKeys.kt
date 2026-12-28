/*
 * Filename: TranslationKeys.kt
 * Created on: March 18, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.common.constant

object TranslationKeys {
    // App
    const val APP_TITLE: String = "app.title"

    // Main menu
    const val MAIN_MENU: String = "main.menu"
    const val MAIN_HOME: String = "main.home"
    const val MAIN_WALLET: String = "main.wallet"
    const val MAIN_CREDIT_CARD: String = "main.creditCard"
    const val MAIN_TRANSACTION: String = "main.transaction"
    const val MAIN_GOALS_AND_PLANS: String = "main.goalsAndPlans"
    const val MAIN_SAVINGS: String = "main.savings"
    const val MAIN_SETTINGS: String = "main.settings"
    const val MAIN_CALENDAR: String = "main.calendar"
    const val MAIN_CALCULATOR: String = "main.calculator"
    const val MAIN_NOTIFICATIONS: String = "main.notifications"
    const val MAIN_ANNUAL_SUMMARY: String = "main.annualSummary"
    const val MAIN_AI_CHAT: String = "main.aiChat"

    // Annual Summary screen
    const val ANNUAL_SUMMARY_TITLE: String = "annualSummary.title"
    const val ANNUAL_SUMMARY_START_DATE: String = "annualSummary.startDate"
    const val ANNUAL_SUMMARY_END_DATE: String = "annualSummary.endDate"
    const val ANNUAL_SUMMARY_MODE_ACCRUAL: String = "annualSummary.mode.accrual"
    const val ANNUAL_SUMMARY_MODE_CASH_FLOW: String = "annualSummary.mode.cashFlow"
    const val ANNUAL_SUMMARY_MODE_TOOLTIP: String = "annualSummary.mode.tooltip"
    const val ANNUAL_SUMMARY_TOTAL_INCOME: String = "annualSummary.totalIncome"
    const val ANNUAL_SUMMARY_TOTAL_EXPENSE: String = "annualSummary.totalExpense"
    const val ANNUAL_SUMMARY_NET_BALANCE: String = "annualSummary.netBalance"
    const val ANNUAL_SUMMARY_SAVINGS_RATE: String = "annualSummary.savingsRate"
    const val ANNUAL_SUMMARY_MONTHLY_FLOW: String = "annualSummary.monthlyFlow"
    const val ANNUAL_SUMMARY_SAVINGS_RATE_TREND: String = "annualSummary.savingsRateTrend"
    const val ANNUAL_SUMMARY_SAVINGS_RATE_TREND_SERIES: String = "annualSummary.savingsRateTrend.series"
    const val ANNUAL_SUMMARY_SAVINGS_RATE_TARGET: String = "annualSummary.savingsRateTrend.target"
    const val ANNUAL_SUMMARY_SAVINGS_RATE_TREND_TOOLTIP_PERIOD: String = "annualSummary.savingsRateTrend.tooltipPeriod"
    const val ANNUAL_SUMMARY_SAVINGS_RATE_TREND_TOOLTIP_SAVED: String = "annualSummary.savingsRateTrend.tooltipSaved"
    const val ANNUAL_SUMMARY_INSIGHTS: String = "annualSummary.insights"
    const val ANNUAL_SUMMARY_INSIGHT_SAVINGS_RATE_HEALTHY: String = "annualSummary.insight.savingsRate.healthy"
    const val ANNUAL_SUMMARY_INSIGHT_SAVINGS_RATE_LOW: String = "annualSummary.insight.savingsRate.low"
    const val ANNUAL_SUMMARY_INSIGHT_SAVINGS_RATE_MODERATE: String = "annualSummary.insight.savingsRate.moderate"
    const val ANNUAL_SUMMARY_INSIGHT_LIFESTYLE_INFLATION: String = "annualSummary.insight.lifestyleInflation"
    const val ANNUAL_SUMMARY_INSIGHT_SPENDING_CONCENTRATION: String = "annualSummary.insight.spendingConcentration"
    const val ANNUAL_SUMMARY_INSIGHT_INCOME_CONCENTRATION: String = "annualSummary.insight.incomeConcentration"
    const val ANNUAL_SUMMARY_INSIGHT_SPENDING_SPIKE: String = "annualSummary.insight.spendingSpike"
    const val ANNUAL_SUMMARY_INSIGHT_CURRENT_MONTH_ON_TRACK: String = "annualSummary.insight.currentMonth.onTrack"
    const val ANNUAL_SUMMARY_INSIGHT_CURRENT_MONTH_ALERT: String = "annualSummary.insight.currentMonth.alert"
    const val ANNUAL_SUMMARY_PROJECTED: String = "annualSummary.projected"
    const val ANNUAL_SUMMARY_REALIZED: String = "annualSummary.realized"
    const val ANNUAL_SUMMARY_EXPENSE_BY_CATEGORY: String = "annualSummary.expenseByCategory"
    const val ANNUAL_SUMMARY_INCOME_BY_CATEGORY: String = "annualSummary.incomeByCategory"
    const val ANNUAL_SUMMARY_TOP_EXPENSES: String = "annualSummary.topExpenses"
    const val ANNUAL_SUMMARY_TABLE_CATEGORY: String = "annualSummary.table.category"
    const val ANNUAL_SUMMARY_TABLE_TOTAL: String = "annualSummary.table.total"
    const val ANNUAL_SUMMARY_TABLE_PERCENTAGE: String = "annualSummary.table.percentage"
    const val ANNUAL_SUMMARY_TABLE_MONTHLY_AVERAGE: String = "annualSummary.table.monthlyAverage"
    const val ANNUAL_SUMMARY_TABLE_DATE: String = "annualSummary.table.date"
    const val ANNUAL_SUMMARY_TABLE_DESCRIPTION: String = "annualSummary.table.description"
    const val ANNUAL_SUMMARY_TABLE_AMOUNT: String = "annualSummary.table.amount"

    const val UIUTILS_FORMAT_PERCENTAGE_TOO_MUCH_NEGATIVE: String = "uiutils.formatPercentage.tooMuchNegative"
    const val UIUTILS_COPIED_TO_CLIPBOARD: String = "uiutils.copiedToClipboard"

    // Dialogs
    const val DIALOG_CONFIRMATION_TITLE: String = "dialog.confirmation.title"
    const val DIALOG_INFO_TITLE: String = "dialog.info.title"
    const val DIALOG_ERROR_TITLE: String = "dialog.error.title"
    const val DIALOG_SUCCESS_TITLE: String = "dialog.success.title"
    const val DIALOG_BUTTON_YES: String = "dialog.button.yes"
    const val DIALOG_BUTTON_NO: String = "dialog.button.no"
    const val DIALOG_BUTTON_OK: String = "dialog.button.ok"
    const val DIALOG_BUTTON_CANCEL: String = "dialog.button.cancel"
    const val DIALOG_BUTTON_SAVE: String = "dialog.button.save"
    const val DIALOG_BUTTON_ADD: String = "dialog.button.add"
    const val DIALOG_BUTTON_EDIT: String = "dialog.button.edit"
    const val DIALOG_BUTTON_DELETE: String = "dialog.button.delete"
    const val DIALOG_BUTTON_CREATE: String = "dialog.button.create"
    const val DIALOG_BUTTON_CONFIRM: String = "dialog.button.confirm"
    const val DIALOG_BUTTON_CLOSE: String = "dialog.button.close"
    const val DIALOG_BUTTON_UNARCHIVE: String = "dialog.button.unarchive"
    const val DIALOG_BUTTON_ARCHIVE: String = "dialog.button.archive"

    // Settings
    const val SETTINGS_LANGUAGE: String = "settings.language"
    const val SETTINGS_THEME: String = "settings.theme"
    const val SETTINGS_THEME_DARK: String = "settings.theme.dark"
    const val SETTINGS_THEME_LIGHT: String = "settings.theme.light"
    const val BOND_INTEREST_HISTORY_LABEL_NET_INTEREST: String = "bond.interestHistory.label.netInterest"
    const val BOND_INTEREST_HISTORY_NET_INTEREST_NOT_APPLICABLE: String =
        "bond.interestHistory.netInterest.notApplicable"
    const val BOND_INTEREST_HISTORY_RECALCULATE_PREVIEW_NONE: String = "bond.interestHistory.recalculate.preview.none"
    const val BOND_INTEREST_HISTORY_RECALCULATE_PREVIEW_SUMMARY: String =
        "bond.interestHistory.recalculate.preview.summary"
    const val BOND_INTEREST_HISTORY_RECALCULATE_PREVIEW_LINE: String = "bond.interestHistory.recalculate.preview.line"
    const val BOND_INTEREST_HISTORY_RECALCULATE_PREVIEW_MANUAL: String =
        "bond.interestHistory.recalculate.preview.manual"
    const val BOND_LABEL_AMOUNT: String = "bond.label.amount"
    const val BOND_COMPARISON_TAB_PORTFOLIO: String = "bond.comparison.tab.portfolio"
    const val BOND_COMPARISON_TAB_COMPARISON: String = "bond.comparison.tab.comparison"
    const val BOND_COMPARISON_PERIOD_ALL: String = "bond.comparison.period.all"
    const val BOND_COMPARISON_TAX_GROSS: String = "bond.comparison.tax.gross"
    const val BOND_COMPARISON_TAX_NET: String = "bond.comparison.tax.net"
    const val BOND_COMPARISON_VIEW_ACCUMULATED: String = "bond.comparison.view.accumulated"
    const val BOND_COMPARISON_VIEW_MONTHLY: String = "bond.comparison.view.monthly"
    const val BOND_COMPARISON_INCLUDE_ARCHIVED: String = "bond.comparison.includeArchived"
    const val BOND_COMPARISON_LOADING: String = "bond.comparison.loading"
    const val BOND_COMPARISON_EMPTY: String = "bond.comparison.empty"
    const val BOND_COMPARISON_EMPTY_BUTTON: String = "bond.comparison.empty.button"
    const val BOND_COMPARISON_NO_DATA: String = "bond.comparison.noData"
    const val BOND_COMPARISON_EXCLUDED: String = "bond.comparison.excluded"
    const val BOND_COMPARISON_CDI: String = "bond.comparison.cdi"
    const val BOND_COMPARISON_NET_NOTE: String = "bond.comparison.net.note"
    const val BOND_COMPARISON_MONTHLY_EMPTY: String = "bond.comparison.monthly.empty"
    const val BOND_DETAIL_TITLE: String = "bond.detail.title"
    const val BOND_DETAIL_ARCHIVE: String = "bond.detail.archive"
    const val BOND_DETAIL_TAB_OVERVIEW: String = "bond.detail.tab.overview"
    const val BOND_DETAIL_TAB_TABLES: String = "bond.detail.tab.tables"
    const val BOND_DETAIL_SECTION_DATA: String = "bond.detail.section.data"
    const val BOND_DETAIL_SECTION_POSITION: String = "bond.detail.section.position"
    const val BOND_DETAIL_BALANCE_HEADING: String = "bond.detail.balance.heading"
    const val BOND_DETAIL_BALANCE_ALL: String = "bond.detail.balance.all"
    const val BOND_DETAIL_YEAR_LABEL: String = "bond.detail.year.label"
    const val BOND_DETAIL_YEAR_ALL: String = "bond.detail.year.all"
    const val BOND_DETAIL_ARCHIVE_CONFIRM_TITLE: String = "bond.detail.archive.confirm.title"
    const val BOND_DETAIL_ARCHIVE_CONFIRM_MESSAGE: String = "bond.detail.archive.confirm.message"
    const val BOND_DETAIL_MENU: String = "bond.detail.menu"
    const val BOND_DETAIL_BALANCE_EMPTY: String = "bond.detail.balanceEmpty"
    const val BOND_DETAIL_FIELD_TYPE: String = "bond.detail.field.type"
    const val BOND_DETAIL_FIELD_ISSUER: String = "bond.detail.field.issuer"
    const val BOND_DETAIL_FIELD_RATE: String = "bond.detail.field.rate"
    const val BOND_DETAIL_FIELD_INDEX: String = "bond.detail.field.index"
    const val BOND_DETAIL_FIELD_MATURITY: String = "bond.detail.field.maturity"
    const val BOND_DETAIL_FIELD_INVESTED: String = "bond.detail.field.invested"
    const val BOND_DETAIL_FIELD_CURRENT: String = "bond.detail.field.current"
    const val BOND_DETAIL_FIELD_YIELD: String = "bond.detail.field.yield"
    const val BOND_DETAIL_FIELD_MONTH: String = "bond.detail.field.month"
    const val BOND_DETAIL_FIELD_NET: String = "bond.detail.field.net"
    const val BOND_DETAIL_NET_NOT_APPLICABLE: String = "bond.detail.netNotApplicable"
    const val BOND_DETAIL_RATE_PERCENT_OF_INDEX: String = "bond.detail.rate.percentOfIndex"
    const val BOND_DETAIL_RATE_INDEX_PLUS: String = "bond.detail.rate.indexPlus"
    const val BOND_DETAIL_RATE_YEARLY: String = "bond.detail.rate.yearly"
    const val SAVINGS_BONDS_TABLE_HEADER_ACCUMULATED_YIELD: String = "savings.bonds.table.header.accumulatedYield"
    const val BOND_TABLE_QUANTITY_OR_AMOUNT: String = "bond.table.quantityOrAmount"
    const val BOND_LABEL_GROSS_REDEEMED: String = "bond.label.grossRedeemed"
    const val SETTINGS_INTEGRITY_TITLE: String = "settings.integrity.title"
    const val SETTINGS_INTEGRITY_HINT: String = "settings.integrity.hint"
    const val SETTINGS_INTEGRITY_CHECK: String = "settings.integrity.check"
    const val SETTINGS_INTEGRITY_NONE: String = "settings.integrity.none"
    const val SETTINGS_INTEGRITY_TICKER_LINE: String = "settings.integrity.tickerLine"
    const val SETTINGS_INTEGRITY_BOND_LINE: String = "settings.integrity.bondLine"
    const val SETTINGS_DATABASE_LOCATION: String = "settings.database.location"
    const val SETTINGS_DATABASE_CHANGE: String = "settings.database.change"
    const val SETTINGS_DATABASE_RESTART_REQUIRED: String = "settings.database.restartRequired"
    const val SETTINGS_DATABASE_COPY_TITLE: String = "settings.database.copy.title"
    const val SETTINGS_DATABASE_COPY_MESSAGE: String = "settings.database.copy.message"
    const val SETTINGS_DATABASE_COPY_WARN_OVERWRITE: String = "settings.database.copy.warnOverwrite"
    const val SETTINGS_DATABASE_SAME_DIR: String = "settings.database.sameDir"
    const val SETTINGS_DATABASE_NOT_WRITABLE: String = "settings.database.notWritable"
    const val SETTINGS_DATABASE_COPY_FAILED: String = "settings.database.copyFailed"
    const val SETTINGS_SAVINGS_RATE_TARGET: String = "settings.savingsRateTarget"
    const val SETTINGS_SAVINGS_RATE_TARGET_HINT: String = "settings.savingsRateTarget.hint"
    const val SETTINGS_UPDATES_CHECK_ENABLED: String = "settings.updates.checkEnabled"
    const val SETTINGS_UPDATES_CHECK_ENABLED_HINT: String = "settings.updates.checkEnabled.hint"

    // Settings - AI assistant (BYOK)
    const val SETTINGS_AI_SECTION_TITLE: String = "settings.ai.sectionTitle"
    const val SETTINGS_AI_PROVIDER: String = "settings.ai.provider"
    const val SETTINGS_AI_API_KEY: String = "settings.ai.apiKey"
    const val SETTINGS_AI_MODEL: String = "settings.ai.model"
    const val SETTINGS_AI_MODEL_HINT: String = "settings.ai.model.hint"
    const val SETTINGS_AI_TEST_CONNECTION: String = "settings.ai.testConnection"
    const val SETTINGS_AI_TEST_CONNECTION_SUCCESS: String = "settings.ai.testConnection.success"
    const val SETTINGS_AI_TEST_CONNECTION_ERROR: String = "settings.ai.testConnection.error"
    const val SETTINGS_AI_SAVE: String = "settings.ai.save"
    const val SETTINGS_AI_SAVE_SUCCESS: String = "settings.ai.save.success"
    const val SETTINGS_AI_CLEAR: String = "settings.ai.clear"
    const val SETTINGS_AI_DISCLAIMER: String = "settings.ai.disclaimer"
    const val SETTINGS_AI_NO_KEY_CONFIGURED: String = "settings.ai.noKeyConfigured"
    const val SETTINGS_AI_KEY_CONFIGURED: String = "settings.ai.keyConfigured"

    // Startup
    const val STARTUP_DB_INACCESSIBLE_HEADER: String = "startup.db.inaccessible.header"
    const val STARTUP_DB_INACCESSIBLE_MESSAGE: String = "startup.db.inaccessible.message"

    // Home
    const val HOME_WALLET_TITLE: String = "home.wallet.title"
    const val HOME_CREDIT_CARD_TITLE: String = "home.creditCard.title"
    const val HOME_MONEY_FLOW_TITLE: String = "home.moneyFlow.title"
    const val HOME_RESUME_TITLE: String = "home.resume.title"
    const val HOME_TRANSACTIONS_TITLE: String = "home.transactions.title"
    const val HOME_TRANSACTIONS_TABLE_TITLE: String = "home.transactions.table.title"
    const val HOME_WALLET_VIRTUAL_WALLET: String = "home.wallet.virtualWallet"
    const val HOME_WALLET_TOOLTIP_WALLET_NAME: String = "home.wallet.tooltip.walletName"
    const val HOME_WALLET_TOOLTIP_WALLET_TYPE: String = "home.wallet.tooltip.walletType"
    const val HOME_WALLET_TOOLTIP_WALLET_BALANCE: String = "home.wallet.tooltip.walletBalance"
    const val HOME_WALLET_TOOLTIP_IS_VIRTUAL_WALLET: String = "home.wallet.tooltip.isVirtualWallet"
    const val HOME_WALLET_TOOLTIP_NOT_VIRTUAL_WALLET: String = "home.wallet.tooltip.notVirtualWallet"
    const val HOME_CREDIT_CARD_TOOLTIP_CREDIT_CARD_NAME: String = "home.creditCard.tooltip.creditCardName"
    const val HOME_CREDIT_CARD_TOOLTIP_CREDIT_CARD_OPERATOR: String = "home.creditCard.tooltip.creditCardOperator"
    const val HOME_CREDIT_CARD_TOOLTIP_AVAILABLE_CREDIT: String = "home.creditCard.tooltip.availableCredit"
    const val HOME_CREDIT_CARD_TOOLTIP_CREDIT_CARD_NUMBER: String = "home.creditCard.tooltip.creditCardNumber"
    const val HOME_NET_WORTH_TITLE: String = "home.netWorth.title"
    const val HOME_NET_WORTH_ASSETS: String = "home.netWorth.assets"
    const val HOME_NET_WORTH_LIABILITIES: String = "home.netWorth.liabilities"
    const val HOME_NET_WORTH_NET_WORTH: String = "home.netWorth.netWorth"
    const val HOME_RECALCULATE_NET_WORTH_BUTTON: String = "home.recalculateNetWorthButton"
    const val HOME_RECALCULATE_NET_WORTH_BUTTON_RECALCULATING: String =
        "home.recalculateNetWorthButton.recalculating"
    const val HOME_SANKEY_TITLE: String = "home.sankey.title"
    const val HOME_SANKEY_INCOME_NODE: String = "home.sankey.incomeNode"
    const val HOME_SANKEY_EXPENSE_NODE: String = "home.sankey.expenseNode"
    const val HOME_SANKEY_SAVINGS_NODE: String = "home.sankey.savingsNode"

    // Wallet
    const val WALLET_ALL_WALLETS: String = "wallet.allWallets"
    const val WALLET_DIALOG_ADD_TRANSFER_TITLE: String = "wallet.dialog.addTransfer.title"
    const val WALLET_DIALOG_ADD_WALLET_TITLE: String = "wallet.dialog.addWallet.title"
    const val WALLET_DIALOG_ARCHIVED_WALLETS_TITLE: String = "wallet.dialog.archivedWallets.title"
    const val WALLET_DIALOG_VIEW_TRANSFERS_TITLE: String = "wallet.dialog.viewTransfers.title"
    const val WALLET_TOTAL_BALANCE_FORESEEN: String = "wallet.totalBalance.foreseen"
    const val WALLET_TOTAL_BALANCE_CORRESPONDS_TO: String = "wallet.totalBalance.correspondsTo"
    const val WALLET_TOTAL_BALANCE_TITLE: String = "wallet.totalBalance.title"
    const val WALLET_BUTTON_ADD_TRANSFER: String = "wallet.button.addTransfer"
    const val WALLET_BUTTON_ADD_WALLET: String = "wallet.button.addWallet"
    const val WALLET_BUTTON_WALLET_ARCHIVE: String = "wallet.button.walletArchive"
    const val WALLET_BUTTON_TRANSFERS: String = "wallet.button.transfers"
    const val WALLET_WALLETS_TITLE: String = "wallet.wallets.title"
    const val WALLET_MONEY_FLOW_TITLE: String = "wallet.moneyFlow.title"
    const val WALLET_BALANCE_BY_TYPE_TITLE: String = "wallet.balanceByType.title"

    // Credit Card
    const val CREDIT_CARD_TOTAL_DEBTS_TITLE: String = "creditCard.totalDebts.title"
    const val CREDIT_CARD_TOTAL_DEBTS_PENDING_PAYMENTS: String = "creditCard.totalDebts.pendingPayments"
    const val CREDIT_CARD_BUTTON_ADD_DEBT: String = "creditCard.button.addDebt"
    const val CREDIT_CARD_BUTTON_ADD_CREDIT_CARD: String = "creditCard.button.addCreditCard"
    const val CREDIT_CARD_BUTTON_CREDIT_CARD_ARCHIVE: String = "creditCard.button.creditCardArchive"
    const val CREDIT_CARD_DEBTS_FLOW_TITLE: String = "creditCard.debtsFlow.title"
    const val CREDIT_CARD_DEBTS_LIST_TITLE: String = "creditCard.debtsList.title"
    const val CREDIT_CARD_DEBTS_LIST_BUTTON_EDIT: String = "creditCard.debtsList.button.edit"
    const val CREDIT_CARD_DEBTS_LIST_BUTTON_REFUND: String = "creditCard.debtsList.button.refund"
    const val CREDIT_CARD_DEBTS_LIST_BUTTON_DELETE: String = "creditCard.debtsList.button.delete"
    const val CREDIT_CARD_DEBTS_LIST_SEARCH_PLACEHOLDER: String = "creditCard.debtsList.searchPlaceholder"
    const val CREDIT_CARD_CREDIT_CARDS_TITLE: String = "creditCard.creditCards.title"
    const val CREDIT_CARD_DIALOG_ADD_CREDIT_CARD_TITLE: String = "creditCard.dialog.addCreditCard.title"
    const val CREDIT_CARD_DIALOG_ADD_DEBT_TITLE: String = "creditCard.dialog.addDebt.title"
    const val CREDIT_CARD_DIALOG_EDIT_DEBT_TITLE: String = "creditCard.dialog.editDebt.title"
    const val CREDIT_CARD_DIALOG_CREDIT_CARD_ARCHIVE_TITLE: String = "creditCard.dialog.creditCardArchive.title"
    const val CREDIT_CARD_DIALOG_NO_SELECTION_TITLE: String = "creditCard.dialog.noSelection.title"
    const val CREDIT_CARD_DIALOG_NO_SELECTION_EDIT_MESSAGE: String = "creditCard.dialog.noSelection.edit.message"
    const val CREDIT_CARD_DIALOG_NO_SELECTION_REFUND_MESSAGE: String =
        "creditCard.dialog.noSelection.refund.message"
    const val CREDIT_CARD_DIALOG_NO_SELECTION_DELETE_MESSAGE: String =
        "creditCard.dialog.noSelection.delete.message"
    const val CREDIT_CARD_DIALOG_CONFIRMATION_DELETE_TITLE: String = "creditCard.dialog.confirmationDelete.title"
    const val CREDIT_CARD_DIALOG_CONFIRMATION_DELETE_DESCRIPTION: String =
        "creditCard.dialog.confirmationDelete.description"
    const val CREDIT_CARD_DIALOG_CONFIRMATION_DELETE_AMOUNT: String = "creditCard.dialog.confirmationDelete.amount"
    const val CREDIT_CARD_DIALOG_CONFIRMATION_DELETE_REGISTER_DATE: String =
        "creditCard.dialog.confirmationDelete.registerDate"
    const val CREDIT_CARD_DIALOG_CONFIRMATION_DELETE_INSTALLMENTS: String =
        "creditCard.dialog.confirmationDelete.installments"
    const val CREDIT_CARD_DIALOG_CONFIRMATION_DELETE_INSTALLMENTS_PAID: String =
        "creditCard.dialog.confirmationDelete.installmentsPaid"
    const val CREDIT_CARD_DIALOG_CONFIRMATION_DELETE_INSTALLMENTS_PENDING: String =
        "creditCard.dialog.confirmationDelete.installmentsPending"
    const val CREDIT_CARD_DIALOG_CONFIRMATION_DELETE_CATEGORY: String =
        "creditCard.dialog.confirmationDelete.category"
    const val CREDIT_CARD_DIALOG_CONFIRMATION_DELETE_CREDIT_CARD: String =
        "creditCard.dialog.confirmationDelete.creditCard"
    const val CREDIT_CARD_DIALOG_CONFIRMATION_DELETE_REFUND_AMOUNT: String =
        "creditCard.dialog.confirmationDelete.refundAmount"
    const val CREDIT_CARD_DIALOG_CONFIRMATION_DELETE_REFUND_WALLET: String =
        "creditCard.dialog.confirmationDelete.refundWallet"
    const val CREDIT_CARD_DIALOG_CONFIRMATION_DELETE_NO_REFUND_AMOUNT: String =
        "creditCard.dialog.confirmationDelete.noRefundAmount"
    const val CREDIT_CARD_DIALOG_CONFIRMATION_REFUND_TITLE: String = "creditCard.dialog.confirmationRefund.title"
    const val CREDIT_CARD_DIALOG_CONFIRMATION_REFUND_MESSAGE: String =
        "creditCard.dialog.confirmationRefund.message"
    const val CREDIT_CARD_DIALOG_REFUND_SUCCESS_TITLE: String = "creditCard.dialog.refundSuccess.title"
    const val CREDIT_CARD_DIALOG_REFUND_SUCCESS_MESSAGE: String = "creditCard.dialog.refundSuccess.message"
    const val CREDIT_CARD_DIALOG_DELETE_SUCCESS_TITLE: String = "creditCard.dialog.deleteSuccess.title"
    const val CREDIT_CARD_DIALOG_DELETE_SUCCESS_MESSAGE: String = "creditCard.dialog.deleteSuccess.message"
    const val CREDIT_CARD_DIALOG_ALREADY_REFUNDED_TITLE: String = "creditCard.dialog.alreadyRefunded.title"
    const val CREDIT_CARD_DIALOG_ALREADY_REFUNDED_EDIT_MESSAGE: String =
        "creditCard.dialog.alreadyRefunded.edit.message"
    const val CREDIT_CARD_DIALOG_ALREADY_REFUNDED_REFUND_MESSAGE: String =
        "creditCard.dialog.alreadyRefunded.refund.message"
    const val CREDIT_CARD_DEBTS_LIST_HEADER_DEBT_ID: String = "creditCard.debtsList.header.debtId"
    const val CREDIT_CARD_DEBTS_LIST_HEADER_DESCRIPTION: String = "creditCard.debtsList.header.description"
    const val CREDIT_CARD_DEBTS_LIST_HEADER_AMOUNT: String = "creditCard.debtsList.header.amount"
    const val CREDIT_CARD_DEBTS_LIST_HEADER_INSTALLMENT: String = "creditCard.debtsList.header.installment"
    const val CREDIT_CARD_DEBTS_LIST_HEADER_CREDIT_CARD: String = "creditCard.debtsList.header.creditCard"
    const val CREDIT_CARD_DEBTS_LIST_HEADER_CATEGORY: String = "creditCard.debtsList.header.category"
    const val CREDIT_CARD_DEBTS_LIST_HEADER_INVOICE_DATE: String = "creditCard.debtsList.header.invoiceDate"
    const val CREDIT_CARD_DEBTS_LIST_HEADER_PURCHASE_DATE: String = "creditCard.debtsList.header.purchaseDate"
    const val CREDIT_CARD_DEBTS_LIST_HEADER_STATUS: String = "creditCard.debtsList.header.status"
    const val CREDIT_CARD_DEBTS_LIST_STATUS_PENDING: String = "creditCard.debtsList.status.pending"
    const val CREDIT_CARD_DEBTS_LIST_STATUS_PAID: String = "creditCard.debtsList.status.paid"
    const val CREDIT_CARD_DEBTS_LIST_STATUS_ONLY_REFUNDED: String = "creditCard.debtsList.status.onlyRefunded"
    const val CREDIT_CARD_DEBTS_LIST_STATUS_PAID_BUT_REFUNDED: String =
        "creditCard.debtsList.status.paidButRefunded"
    const val CREDIT_CARD_DEBTS_LIST_STATUS_PROJECTED: String = "creditCard.debtsList.status.projected"
    const val CREDIT_CARD_DEBTS_LIST_PROJECTED_ACTION_TITLE: String = "creditCard.debtsList.projected.action.title"
    const val CREDIT_CARD_DEBTS_LIST_PROJECTED_ACTION_MESSAGE: String = "creditCard.debtsList.projected.action.message"
    const val CREDIT_CARD_DEBTS_LIST_BUTTON_MATERIALIZE: String = "creditCard.debtsList.button.materialize"
    const val CREDIT_CARD_DEBTS_LIST_MATERIALIZE_CONFIRM_TITLE: String =
        "creditCard.debtsList.materialize.confirm.title"
    const val CREDIT_CARD_DEBTS_LIST_MATERIALIZE_CONFIRM_MESSAGE: String =
        "creditCard.debtsList.materialize.confirm.message"
    const val CREDIT_CARD_DEBTS_LIST_MATERIALIZE_NOT_PROJECTED_TITLE: String =
        "creditCard.debtsList.materialize.notProjected.title"
    const val CREDIT_CARD_DEBTS_LIST_MATERIALIZE_NOT_PROJECTED_MESSAGE: String =
        "creditCard.debtsList.materialize.notProjected.message"

    // Recurring Credit Card Debt
    const val CREDIT_CARD_BUTTON_RECURRING_DEBTS: String = "creditCard.button.recurringDebts"
    const val CREDIT_CARD_RECURRING_DIALOG_ADD_TITLE: String = "creditCard.recurring.dialog.add.title"
    const val CREDIT_CARD_RECURRING_DIALOG_EDIT_TITLE: String = "creditCard.recurring.dialog.edit.title"
    const val CREDIT_CARD_RECURRING_DIALOG_LIST_TITLE: String = "creditCard.recurring.dialog.list.title"
    const val CREDIT_CARD_RECURRING_DIALOG_EMPTY_FIELDS_TITLE: String =
        "creditCard.recurring.dialog.emptyFields.title"
    const val CREDIT_CARD_RECURRING_DIALOG_EMPTY_FIELDS_MESSAGE: String =
        "creditCard.recurring.dialog.emptyFields.message"
    const val CREDIT_CARD_RECURRING_DIALOG_CREATED_TITLE: String = "creditCard.recurring.dialog.created.title"
    const val CREDIT_CARD_RECURRING_DIALOG_CREATED_MESSAGE: String = "creditCard.recurring.dialog.created.message"
    const val CREDIT_CARD_RECURRING_DIALOG_UPDATED_TITLE: String = "creditCard.recurring.dialog.updated.title"
    const val CREDIT_CARD_RECURRING_DIALOG_UPDATED_MESSAGE: String = "creditCard.recurring.dialog.updated.message"
    const val CREDIT_CARD_RECURRING_DIALOG_ERROR_TITLE: String = "creditCard.recurring.dialog.error.title"
    const val CREDIT_CARD_RECURRING_DIALOG_NO_SELECTION_TITLE: String =
        "creditCard.recurring.dialog.noSelection.title"
    const val CREDIT_CARD_RECURRING_DIALOG_NO_SELECTION_EDIT_MESSAGE: String =
        "creditCard.recurring.dialog.noSelection.edit.message"
    const val CREDIT_CARD_RECURRING_DIALOG_NO_SELECTION_DELETE_MESSAGE: String =
        "creditCard.recurring.dialog.noSelection.delete.message"
    const val CREDIT_CARD_RECURRING_DIALOG_DELETE_CONFIRM_TITLE: String =
        "creditCard.recurring.dialog.deleteConfirm.title"
    const val CREDIT_CARD_RECURRING_DIALOG_DELETE_CONFIRM_MESSAGE: String =
        "creditCard.recurring.dialog.deleteConfirm.message"
    const val CREDIT_CARD_RECURRING_DIALOG_DELETE_MATERIALIZED_TITLE: String =
        "creditCard.recurring.dialog.deleteMaterialized.title"
    const val CREDIT_CARD_RECURRING_DIALOG_DELETE_MATERIALIZED_MESSAGE: String =
        "creditCard.recurring.dialog.deleteMaterialized.message"
    const val CREDIT_CARD_RECURRING_DIALOG_DELETED_TITLE: String = "creditCard.recurring.dialog.deleted.title"
    const val CREDIT_CARD_RECURRING_DIALOG_DELETED_MESSAGE: String = "creditCard.recurring.dialog.deleted.message"
    const val CREDIT_CARD_RECURRING_TABLE_ID: String = "creditCard.recurring.table.id"
    const val CREDIT_CARD_RECURRING_TABLE_CREDIT_CARD: String = "creditCard.recurring.table.creditCard"
    const val CREDIT_CARD_RECURRING_TABLE_DESCRIPTION: String = "creditCard.recurring.table.description"
    const val CREDIT_CARD_RECURRING_TABLE_AMOUNT: String = "creditCard.recurring.table.amount"
    const val CREDIT_CARD_RECURRING_TABLE_CATEGORY: String = "creditCard.recurring.table.category"
    const val CREDIT_CARD_RECURRING_TABLE_FREQUENCY: String = "creditCard.recurring.table.frequency"
    const val CREDIT_CARD_RECURRING_TABLE_DAY_OF_MONTH: String = "creditCard.recurring.table.dayOfMonth"
    const val CREDIT_CARD_RECURRING_TABLE_START_DATE: String = "creditCard.recurring.table.startDate"
    const val CREDIT_CARD_RECURRING_TABLE_END_DATE: String = "creditCard.recurring.table.endDate"
    const val CREDIT_CARD_RECURRING_TABLE_STATUS: String = "creditCard.recurring.table.status"
    const val CREDIT_CARD_RECURRING_TABLE_INDEFINITE: String = "creditCard.recurring.table.indefinite"
    const val CREDIT_CARD_RECURRING_TABLE_NEXT_INVOICE: String = "creditCard.recurring.table.nextInvoice"
    const val CREDIT_CARD_RECURRING_FREQUENCY_MONTHLY: String = "creditCard.recurring.frequency.monthly"
    const val CREDIT_CARD_RECURRING_FREQUENCY_YEARLY: String = "creditCard.recurring.frequency.yearly"
    const val CREDIT_CARD_RECURRING_LABEL_DAY_OF_MONTH: String = "creditCard.recurring.label.dayOfMonth"
    const val CREDIT_CARD_RECURRING_LABEL_FREQUENCY: String = "creditCard.recurring.label.frequency"
    const val CREDIT_CARD_RECURRING_LABEL_START_DATE: String = "creditCard.recurring.label.startDate"
    const val CREDIT_CARD_RECURRING_LABEL_END_DATE: String = "creditCard.recurring.label.endDate"
    const val CREDIT_CARD_RECURRING_COMBOBOX_ALL: String = "creditCard.recurring.combobox.all"

    // Transactions
    const val TRANSACTION_MONTHLY_RESUME_TITLE: String = "transaction.monthlyResume.title"
    const val TRANSACTION_YEARLY_RESUME_TITLE: String = "transaction.yearlyResume.title"
    const val TRANSACTION_MONEY_FLOW_BY_CATEGORY_TITLE: String = "transaction.moneyFlowByCategory.title"
    const val TRANSACTION_BUTTON_ADD_INCOME: String = "transaction.button.addIncome"
    const val TRANSACTION_BUTTON_ADD_EXPENSE: String = "transaction.button.addExpense"
    const val TRANSACTION_BUTTON_PERIODIC_TRANSACTION: String = "transaction.button.periodicTransaction"
    const val TRANSACTION_BUTTON_MANAGE_CATEGORIES: String = "transaction.button.manageCategories"
    const val TRANSACTION_DIALOG_ADD_INCOME_TITLE: String = "transaction.dialog.addIncome.title"
    const val TRANSACTION_DIALOG_ADD_EXPENSE_TITLE: String = "transaction.dialog.addExpense.title"
    const val TRANSACTION_DIALOG_EDIT_TRANSACTION_TITLE: String = "transaction.dialog.editTransaction.title"
    const val TRANSACTION_DIALOG_PERIODIC_TRANSACTION_TITLE: String = "transaction.dialog.periodicTransaction.title"
    const val TRANSACTION_DIALOG_MANAGE_CATEGORIES_TITLE: String = "transaction.dialog.manageCategories.title"
    const val TRANSACTION_DIALOG_NO_SELECTION_TITLE: String = "transaction.dialog.noSelection.title"
    const val TRANSACTION_DIALOG_NO_SELECTION_EDIT_MESSAGE: String = "transaction.dialog.noSelection.edit.message"
    const val TRANSACTION_DIALOG_NO_SELECTION_DELETE_MESSAGE: String =
        "transaction.dialog.noSelection.delete.message"
    const val TRANSACTION_DIALOG_CONFIRMATION_DELETE_TITLE: String = "transaction.dialog.confirmationDelete.title"
    const val TRANSACTION_DIALOG_CONFIRMATION_DELETE_DESCRIPTION: String =
        "transaction.dialog.confirmationDelete.description"
    const val TRANSACTION_DIALOG_CONFIRMATION_DELETE_AMOUNT: String = "transaction.dialog.confirmationDelete.amount"
    const val TRANSACTION_DIALOG_CONFIRMATION_DELETE_REGISTER_DATE: String =
        "transaction.dialog.confirmationDelete.registerDate"
    const val TRANSACTION_DIALOG_CONFIRMATION_DELETE_STATUS: String = "transaction.dialog.confirmationDelete.status"
    const val TRANSACTION_DIALOG_CONFIRMATION_DELETE_WALLET: String = "transaction.dialog.confirmationDelete.wallet"
    const val TRANSACTION_DIALOG_CONFIRMATION_DELETE_WALLET_BALANCE: String =
        "transaction.dialog.confirmationDelete.walletBalance"
    const val TRANSACTION_DIALOG_CONFIRMATION_DELETE_WALLET_BALANCE_AFTER_TRANSACTION: String =
        "transaction.dialog.confirmationDelete.walletBalanceAfterTransaction"
    const val TRANSACTION_TRANSACTION_LIST_TITLE: String = "transaction.transactionList.title"
    const val TRANSACTION_TRANSACTION_LIST_BUTTON_EDIT: String = "transaction.transactionList.button.edit"
    const val TRANSACTION_TRANSACTION_LIST_BUTTON_DELETE: String = "transaction.transactionList.button.delete"
    const val TRANSACTION_TRANSACTION_LIST_TYPE: String = "transaction.transactionList.type"
    const val TRANSACTION_TRANSACTION_LIST_START_DATE: String = "transaction.transactionList.startDate"
    const val TRANSACTION_TRANSACTION_LIST_END_DATE: String = "transaction.transactionList.endDate"
    const val TRANSACTION_TRANSACTION_LIST_SEARCH_PLACEHOLDER: String =
        "transaction.transactionList.searchPlaceholder"

    const val TRANSACTION_TRANSACTION_LIST_HEADER_ID: String = "transaction.transactionList.header.id"
    const val TRANSACTION_TRANSACTION_LIST_HEADER_DESCRIPTION: String =
        "transaction.transactionList.header.description"
    const val TRANSACTION_TRANSACTION_LIST_HEADER_AMOUNT: String = "transaction.transactionList.header.amount"
    const val TRANSACTION_TRANSACTION_LIST_HEADER_WALLET: String = "transaction.transactionList.header.wallet"
    const val TRANSACTION_TRANSACTION_LIST_HEADER_DATE: String = "transaction.transactionList.header.date"
    const val TRANSACTION_TRANSACTION_LIST_HEADER_TYPE: String = "transaction.transactionList.header.type"
    const val TRANSACTION_TRANSACTION_LIST_HEADER_CATEGORY: String = "transaction.transactionList.header.category"
    const val TRANSACTION_TRANSACTION_LIST_HEADER_STATUS: String = "transaction.transactionList.header.status"
    const val TRANSACTION_FILTER_ALL: String = "transaction.filter.all"

    // Wallet types
    const val WALLET_TYPE_CHECKING: String = "wallet.type.checking"
    const val WALLET_TYPE_SAVINGS: String = "wallet.type.savings"
    const val WALLET_TYPE_BROKER: String = "wallet.type.broker"
    const val WALLET_TYPE_CRIPTOCURRENCY: String = "wallet.type.criptocurrency"
    const val WALLET_TYPE_FOOD_VOUCHER: String = "wallet.type.foodVoucher"
    const val WALLET_TYPE_MEAL_VOUCHER: String = "wallet.type.mealVoucher"
    const val WALLET_TYPE_GOAL: String = "wallet.type.goal"
    const val WALLET_TYPE_WALLET: String = "wallet.type.wallet"
    const val WALLET_TYPE_OTHERS: String = "wallet.type.others"

    // Transaction types
    const val TRANSACTION_TYPE_EXPENSES: String = "transaction.type.expenses"
    const val TRANSACTION_TYPE_INCOMES: String = "transaction.type.incomes"
    const val TRANSACTION_TYPE_INCOME: String = "transaction.type.income"
    const val TRANSACTION_TYPE_EXPENSE: String = "transaction.type.expense"

    // Ticker types
    const val TICKER_TYPE_STOCK: String = "ticker.type.stock"
    const val TICKER_TYPE_FUND: String = "ticker.type.fund"
    const val TICKER_TYPE_CRYPTO: String = "ticker.type.crypto"
    const val TICKER_TYPE_REIT: String = "ticker.type.reit"
    const val TICKER_TYPE_ETF: String = "ticker.type.etf"

    // Asset types
    const val ASSET_TYPE_STOCK: String = "ticker.type.stock"
    const val ASSET_TYPE_FUND: String = "ticker.type.fund"
    const val ASSET_TYPE_CRYPTO: String = "ticker.type.crypto"
    const val ASSET_TYPE_REIT: String = "ticker.type.reit"
    const val ASSET_TYPE_ETF: String = "ticker.type.etf"
    const val ASSET_TYPE_BOND: String = "bond.type.bond"

    // Bond types
    const val BOND_TYPE_CDB: String = "bond.type.cdb"
    const val BOND_TYPE_LCI: String = "bond.type.lci"
    const val BOND_TYPE_LCA: String = "bond.type.lca"
    const val BOND_TYPE_TREASURY_PREFIXED: String = "bond.type.treasuryPrefixed"
    const val BOND_TYPE_TREASURY_POSTFIXED: String = "bond.type.treasuryPostfixed"
    const val BOND_TYPE_INTERNATIONAL: String = "bond.type.international"
    const val BOND_TYPE_OTHER: String = "bond.type.other"

    // Interest types
    const val INTEREST_TYPE_FIXED: String = "interest.type.fixed"
    const val INTEREST_TYPE_FLOATING: String = "interest.type.floating"
    const val INTEREST_TYPE_ZERO_COUPON: String = "interest.type.zeroCoupon"
    const val INTEREST_TYPE_FLOATING_SPREAD: String = "interest.type.floatingSpread"

    // Interest indices
    const val INTEREST_INDEX_CDI: String = "interest.index.cdi"
    const val INTEREST_INDEX_SELIC: String = "interest.index.selic"
    const val INTEREST_INDEX_IPCA: String = "interest.index.ipca"
    const val INTEREST_INDEX_LIBOR: String = "interest.index.libor"
    const val INTEREST_INDEX_SOFR: String = "interest.index.sofr"
    const val INTEREST_INDEX_OTHER: String = "interest.index.other"

    // Credit Card Credit types
    const val CREDIT_CARD_CREDIT_TYPE_CASHBACK: String = "creditCard.credit.type.cashback"
    const val CREDIT_CARD_CREDIT_TYPE_REFUND: String = "creditCard.credit.type.refund"
    const val CREDIT_CARD_CREDIT_TYPE_REWARD: String = "creditCard.credit.type.reward"

    // Operation types
    const val OPERATION_TYPE_BUY: String = "operation.type.buy"
    const val OPERATION_TYPE_SELL: String = "operation.type.sell"

    // Transaction status
    const val TRANSACTION_STATUS_PENDING: String = "transaction.status.pending"
    const val TRANSACTION_STATUS_CONFIRMED: String = "transaction.status.confirmed"

    // Recurring Transaction status
    const val RECURRING_TRANSACTION_STATUS_ACTIVE: String = "recurringtransaction.status.active"
    const val RECURRING_TRANSACTION_STATUS_INACTIVE: String = "recurringtransaction.status.inactive"

    // Recurring Transaction frequency
    const val RECURRING_TRANSACTION_FREQUENCY_DAILY: String = "recurringtransaction.frequency.daily"
    const val RECURRING_TRANSACTION_FREQUENCY_WEEKLY: String = "recurringtransaction.frequency.weekly"
    const val RECURRING_TRANSACTION_FREQUENCY_MONTHLY: String = "recurringtransaction.frequency.monthly"
    const val RECURRING_TRANSACTION_FREQUENCY_YEARLY: String = "recurringtransaction.frequency.yearly"

    // Goals and Plans
    const val GOALS_PLANS_TAB_GOALS: String = "goalsPlans.tab.goals"
    const val GOALS_PLANS_TAB_PLANS: String = "goalsPlans.tab.plans"

    // Goals
    const val GOAL_IN_PROGRESS_TITLE: String = "goal.inProgress.title"
    const val GOAL_ACCOMPLISHED_TITLE: String = "goal.accomplished.title"
    const val GOAL_TITLE: String = "goal.title"
    const val GOAL_BUTTON_ADD_GOAL: String = "goal.button.addGoal"
    const val GOAL_BUTTON_ADD_DEPOSIT: String = "goal.button.addDeposit"
    const val GOAL_BUTTON_EDIT_GOAL: String = "goal.button.editGoal"
    const val GOAL_BUTTON_DELETE_GOAL: String = "goal.button.deleteGoal"
    const val GOAL_FILTER_STATUS: String = "goal.filter.status"
    const val GOAL_FILTER_ALL: String = "goal.filter.all"
    const val GOAL_FILTER_ACTIVE: String = "goal.filter.active"
    const val GOAL_FILTER_COMPLETED: String = "goal.filter.completed"
    const val GOAL_FILTER_ARCHIVED: String = "goal.filter.archived"
    const val GOAL_SEARCH_PLACEHOLDER: String = "goal.searchPlaceholder"
    const val GOAL_DIALOG_ADD_GOAL_TITLE: String = "goal.dialog.addGoal.title"
    const val GOAL_DIALOG_EDIT_GOAL_TITLE: String = "goal.dialog.editGoal.title"
    const val GOAL_DIALOG_ADD_TRANSFER_TITLE: String = "goal.dialog.addTransfer.title"
    const val GOAL_DIALOG_NO_SELECTION_TITLE: String = "goal.dialog.noSelection.title"
    const val GOAL_DIALOG_NO_SELECTION_EDIT_MESSAGE: String = "goal.dialog.noSelection.edit.message"
    const val GOAL_DIALOG_NO_SELECTION_DELETE_MESSAGE: String = "goal.dialog.noSelection.delete.message"
    const val GOAL_DIALOG_NO_SELECTION_ADD_DEPOSIT_MESSAGE: String = "goal.dialog.noSelection.addDeposit.message"
    const val GOAL_DIALOG_ARCHIVED_TITLE: String = "goal.dialog.archived.title"
    const val GOAL_DIALOG_ARCHIVED_MESSAGE: String = "goal.dialog.archived.message"
    const val GOAL_DIALOG_HAS_TRANSACTIONS_TITLE: String = "goal.dialog.hasTransactions.title"
    const val GOAL_DIALOG_HAS_TRANSACTIONS_MESSAGE: String = "goal.dialog.hasTransactions.message"
    const val GOAL_DIALOG_CONFIRMATION_DELETE_TITLE: String = "goal.dialog.confirmationDelete.title"
    const val GOAL_DIALOG_CONFIRMATION_DELETE_NAME: String = "goal.dialog.confirmationDelete.name"
    const val GOAL_DIALOG_CONFIRMATION_DELETE_INITIAL_AMOUNT: String =
        "goal.dialog.confirmationDelete.initialAmount"
    const val GOAL_DIALOG_CONFIRMATION_DELETE_CURRENT_AMOUNT: String =
        "goal.dialog.confirmationDelete.currentAmount"
    const val GOAL_DIALOG_CONFIRMATION_DELETE_TARGET_AMOUNT: String = "goal.dialog.confirmationDelete.targetAmount"
    const val GOAL_DIALOG_CONFIRMATION_DELETE_TARGET_DATE: String = "goal.dialog.confirmationDelete.targetDate"
    const val GOAL_DIALOG_DELETED_TITLE: String = "goal.dialog.deleted.title"
    const val GOAL_DIALOG_DELETED_MESSAGE: String = "goal.dialog.deleted.message"
    const val GOAL_TABLE_HEADER_ID: String = "goal.table.header.id"
    const val GOAL_TABLE_HEADER_NAME: String = "goal.table.header.name"
    const val GOAL_TABLE_HEADER_INITIAL_AMOUNT: String = "goal.table.header.initialAmount"
    const val GOAL_TABLE_HEADER_CURRENT_AMOUNT: String = "goal.table.header.currentAmount"
    const val GOAL_TABLE_HEADER_TARGET_AMOUNT: String = "goal.table.header.targetAmount"
    const val GOAL_TABLE_HEADER_PROGRESS: String = "goal.table.header.progress"
    const val GOAL_TABLE_HEADER_TARGET_DATE: String = "goal.table.header.targetDate"
    const val GOAL_TABLE_HEADER_COMPLETION_DATE: String = "goal.table.header.completionDate"
    const val GOAL_TABLE_HEADER_STATUS: String = "goal.table.header.status"
    const val GOAL_TABLE_HEADER_MONTHS_UNTIL_TARGET: String = "goal.table.header.monthsUntilTarget"
    const val GOAL_TABLE_HEADER_RECOMMENDED_MONTHLY_DEPOSIT: String = "goal.table.header.recommendedMonthlyDeposit"
    const val GOAL_TABLE_TOOLTIP_MOTIVATION: String = "goal.table.tooltip.motivation"
    const val GOAL_STATUS_ACTIVE: String = "goal.status.active"
    const val GOAL_STATUS_COMPLETED: String = "goal.status.completed"
    const val GOAL_STATUS_ARCHIVED: String = "goal.status.archived"

    // Plans
    const val PLAN_TITLE: String = "plan.title"
    const val PLAN_BASE_MONTHLY_INCOME: String = "plan.baseMonthlyIncome"
    const val PLAN_BUTTON_NEW_PLAN: String = "plan.button.newPlan"
    const val PLAN_BUTTON_EDIT_PLAN: String = "plan.button.editPlan"
    const val PLAN_DISTRIBUTION_TITLE: String = "plan.planDistribution.title"
    const val PLAN_BUDGET_GROUPS_TITLE: String = "plan.budgetGroups.title"
    const val PLAN_DIALOG_ADD_PLAN_TITLE: String = "plan.dialog.addPlan.title"
    const val PLAN_DIALOG_EDIT_PLAN_TITLE: String = "plan.dialog.editPlan.title"
    const val PLAN_DIALOG_NO_ACTIVE_PLAN_TITLE: String = "plan.dialog.noActivePlan.title"
    const val PLAN_DIALOG_NO_ACTIVE_PLAN_MESSAGE: String = "plan.dialog.noActivePlan.message"

    // Savings
    const val SAVINGS_TAB_OVERVIEW: String = "savings.tab.overview"
    const val SAVINGS_TAB_STOCKS_FUNDS: String = "savings.tab.stocksFunds"
    const val SAVINGS_TAB_PERFORMANCE: String = "savings.tab.performance"
    const val SAVINGS_PERFORMANCE_BENCHMARKS_TITLE: String = "savings.performance.benchmarks.title"
    const val SAVINGS_PERFORMANCE_BENCHMARKS_NOTE: String = "savings.performance.benchmarks.note"
    const val SAVINGS_PERFORMANCE_BENCHMARKS_EMPTY: String = "savings.performance.benchmarks.empty"
    const val SAVINGS_PERFORMANCE_SERIES_PORTFOLIO: String = "savings.performance.series.portfolio"
    const val SAVINGS_PERFORMANCE_SERIES_CDI: String = "savings.performance.series.cdi"
    const val SAVINGS_PERFORMANCE_SERIES_IBOVESPA: String = "savings.performance.series.ibovespa"
    const val SAVINGS_PERFORMANCE_SERIES_IPCA: String = "savings.performance.series.ipca"
    const val SAVINGS_PERFORMANCE_LOADING: String = "savings.performance.loading"
    const val SAVINGS_PERFORMANCE_CONTRIBUTION_TITLE: String = "savings.performance.contribution.title"
    const val SAVINGS_PERFORMANCE_CONTRIBUTION_NOTE: String = "savings.performance.contribution.note"
    const val SAVINGS_PERFORMANCE_CONTRIBUTION_TOTAL: String = "savings.performance.contribution.total"
    const val SAVINGS_PERFORMANCE_CONTRIBUTION_EMPTY: String = "savings.performance.contribution.empty"
    const val SAVINGS_PERFORMANCE_DIVIDENDS_TITLE: String = "savings.performance.dividends.title"
    const val SAVINGS_PERFORMANCE_DIVIDENDS_AVERAGE: String = "savings.performance.dividends.average"
    const val SAVINGS_PERFORMANCE_DIVIDENDS_PROJECTION: String = "savings.performance.dividends.projection"
    const val SAVINGS_PERFORMANCE_DIVIDENDS_OTHERS: String = "savings.performance.dividends.others"
    const val SAVINGS_PERFORMANCE_DIVIDENDS_EMPTY: String = "savings.performance.dividends.empty"
    const val SAVINGS_PERFORMANCE_DIVIDENDS_NOTE: String = "savings.performance.dividends.note"
    const val SAVINGS_REBALANCE_BUTTON: String = "savings.rebalance.button"
    const val SAVINGS_REBALANCE_TITLE: String = "savings.rebalance.title"
    const val SAVINGS_REBALANCE_CONTRIBUTION: String = "savings.rebalance.contribution"
    const val SAVINGS_REBALANCE_COLUMN_TYPE: String = "savings.rebalance.column.type"
    const val SAVINGS_REBALANCE_COLUMN_CURRENT: String = "savings.rebalance.column.current"
    const val SAVINGS_REBALANCE_COLUMN_TARGET: String = "savings.rebalance.column.target"
    const val SAVINGS_REBALANCE_COLUMN_DEVIATION: String = "savings.rebalance.column.deviation"
    const val SAVINGS_REBALANCE_COLUMN_ACTION: String = "savings.rebalance.column.action"
    const val SAVINGS_REBALANCE_BUY: String = "savings.rebalance.buy"
    const val SAVINGS_REBALANCE_SELL: String = "savings.rebalance.sell"
    const val SAVINGS_REBALANCE_NONE: String = "savings.rebalance.none"
    const val SAVINGS_REBALANCE_NOTE: String = "savings.rebalance.note"
    const val SAVINGS_REBALANCE_CLOSE: String = "savings.rebalance.close"
    const val SEARCH_ACTION_TAB_PERFORMANCE: String = "search.action.tab.savingsPerformance"
    const val SEARCH_ACTION_TAB_PERFORMANCE_KEYWORDS: String = "search.action.tab.savingsPerformance.keywords"
    const val SAVINGS_TAB_BONDS: String = "savings.tab.bonds"

    // Savings Overview
    const val SAVINGS_OVERVIEW_TOTAL_INVESTED: String = "savings.overview.totalInvested"
    const val SAVINGS_OVERVIEW_GAINS_WITH_INTEREST: String = "savings.overview.gainsWithInterest"
    const val SAVINGS_OVERVIEW_LOSSES_WITH_DEPRECIATION: String = "savings.overview.lossesWithDepreciation"
    const val SAVINGS_OVERVIEW_TOTAL_VALUE: String = "savings.overview.totalValue"
    const val SAVINGS_OVERVIEW_PORTFOLIO: String = "savings.overview.portfolio"
    const val SAVINGS_OVERVIEW_BRAZILIAN_MARKET_INDICATORS: String = "savings.overview.brazilianMarketIndicators"
    const val SAVINGS_OVERVIEW_MARKET_QUOTES: String = "savings.overview.marketQuotes"
    const val SAVINGS_OVERVIEW_COMMODITIES: String = "savings.overview.commodities"
    const val SAVINGS_OVERVIEW_LAST_UPDATE: String = "savings.overview.lastUpdate"
    const val SAVINGS_OVERVIEW_IPCA_12_MONTHS: String = "savings.overview.ipca12Months"
    const val SAVINGS_INVESTMENT_PERFORMANCE: String = "savings.investmentPerformance"
    const val SAVINGS_INVESTED_VALUE: String = "savings.investedValue"
    const val SAVINGS_ACCUMULATED_CAPITAL_GAINS: String = "savings.accumulatedCapitalGains"
    const val SAVINGS_MONTHLY_CAPITAL_GAINS: String = "savings.monthlyCapitalGains"
    const val SAVINGS_VARIATION: String = "savings.variation"
    const val SAVINGS_BUTTON_RECALCULATE: String = "savings.button.recalculate"
    const val SAVINGS_BUTTON_RECALCULATING: String = "savings.button.recalculating"

    // Savings Stocks & Funds
    const val SAVINGS_STOCKS_FUNDS_NET_CAPITAL_INVESTED: String = "savings.stocksFunds.netCapitalInvested"
    const val SAVINGS_STOCKS_FUNDS_CURRENT_VALUE: String = "savings.stocksFunds.currentValue"
    const val SAVINGS_STOCKS_FUNDS_PROFIT_LOSS: String = "savings.stocksFunds.profitLoss"
    const val SAVINGS_STOCKS_FUNDS_DIVIDENDS_RECEIVED: String = "savings.stocksFunds.dividendsReceived"
    const val SAVINGS_STOCKS_FUNDS_BUTTON_REGISTER_TICKER: String = "savings.stocksFunds.button.registerTicker"
    const val SAVINGS_STOCKS_FUNDS_BUTTON_TICKER_ARCHIVE: String = "savings.stocksFunds.button.tickerArchive"
    const val SAVINGS_STOCKS_FUNDS_BUTTON_SHOW_TRANSACTIONS: String = "savings.stocksFunds.button.showTransactions"
    const val SAVINGS_STOCKS_FUNDS_BUTTON_UPDATE_PRICES: String = "savings.stocksFunds.button.updatePrices"
    const val SAVINGS_STOCKS_FUNDS_BUTTON_UPDATING: String = "savings.stocksFunds.button.updating"
    const val SAVINGS_STOCKS_FUNDS_BUTTON_EDIT: String = "savings.stocksFunds.button.edit"
    const val SAVINGS_STOCKS_FUNDS_BUTTON_DELETE: String = "savings.stocksFunds.button.delete"
    const val SAVINGS_STOCKS_FUNDS_BUTTON_BUY_TICKER: String = "savings.stocksFunds.button.buyTicker"
    const val SAVINGS_STOCKS_FUNDS_BUTTON_SELL_TICKER: String = "savings.stocksFunds.button.sellTicker"
    const val SAVINGS_STOCKS_FUNDS_BUTTON_ADD_DIVIDEND: String = "savings.stocksFunds.button.addDividend"
    const val SAVINGS_STOCKS_FUNDS_BUTTON_EXCHANGE_CRYPTOS: String = "savings.stocksFunds.button.exchangeCryptos"
    const val SAVINGS_STOCKS_FUNDS_FILTER_TYPE: String = "savings.stocksFunds.filter.type"
    const val SAVINGS_STOCKS_FUNDS_FILTER_ALL: String = "savings.stocksFunds.filter.all"
    const val SAVINGS_STOCKS_FUNDS_TABLE_HEADER_RETURN: String = "savings.stocksFunds.table.header.return"
    const val SAVINGS_STOCKS_FUNDS_TABLE_HEADER_WEIGHT: String = "savings.stocksFunds.table.header.weight"
    const val SAVINGS_STOCKS_FUNDS_TABLE_HEADER_DY_ON_COST: String = "savings.stocksFunds.table.header.dyOnCost"
    const val SAVINGS_STOCKS_FUNDS_TABLE_HEADER_DAY_CHANGE: String = "savings.stocksFunds.table.header.dayChange"
    const val SAVINGS_STOCKS_FUNDS_TABLE_HEADER_TREND: String = "savings.stocksFunds.table.header.trend"
    const val SAVINGS_STOCKS_FUNDS_SORT_TITLE: String = "savings.stocksFunds.sort.title"

    // Ticker detail
    const val TICKER_DETAIL_TITLE: String = "tickerDetail.title"
    const val TICKER_DETAIL_QUANTITY: String = "tickerDetail.quantity"
    const val TICKER_DETAIL_AVERAGE_PRICE: String = "tickerDetail.averagePrice"
    const val TICKER_DETAIL_RETURN: String = "tickerDetail.return"
    const val TICKER_DETAIL_TODAY: String = "tickerDetail.today"
    const val TICKER_DETAIL_NO_HISTORY: String = "tickerDetail.noHistory"
    const val TICKER_DETAIL_TRADES_DATE: String = "tickerDetail.trades.date"
    const val TICKER_DETAIL_TRADES_TYPE: String = "tickerDetail.trades.type"
    const val TICKER_DETAIL_TRADES_QUANTITY: String = "tickerDetail.trades.quantity"
    const val TICKER_DETAIL_TRADES_PRICE: String = "tickerDetail.trades.price"
    const val TICKER_DETAIL_BUY: String = "tickerDetail.buy"
    const val TICKER_DETAIL_SELL: String = "tickerDetail.sell"
    const val TICKER_DETAIL_CLOSE: String = "tickerDetail.close"
    const val TICKER_DETAIL_PRICE: String = "tickerDetail.price"
    const val TICKER_DETAIL_TAB_PRICE: String = "tickerDetail.tab.price"
    const val TICKER_DETAIL_TAB_INCOME: String = "tickerDetail.tab.income"
    const val TICKER_DETAIL_POSITION_VALUE: String = "tickerDetail.position.value"
    const val TICKER_DETAIL_POSITION_WEIGHT: String = "tickerDetail.position.weight"
    const val TICKER_DETAIL_POSITION_RANGE: String = "tickerDetail.position.range"
    const val TICKER_DETAIL_POSITION_FROM_HIGH: String = "tickerDetail.position.fromHigh"
    const val TICKER_DETAIL_INCOME_TOTAL12M: String = "tickerDetail.income.total12m"
    const val TICKER_DETAIL_INCOME_TOTAL_RECEIVED: String = "tickerDetail.income.totalReceived"
    const val TICKER_DETAIL_INCOME_LAST: String = "tickerDetail.income.last"
    const val TICKER_DETAIL_INCOME_DY_ON_COST: String = "tickerDetail.income.dyOnCost"
    const val TICKER_DETAIL_INCOME_EMPTY: String = "tickerDetail.income.empty"
    const val SAVINGS_STOCKS_FUNDS_BUTTON_DETAIL: String = "savings.stocksFunds.button.detail"
    const val SAVINGS_STOCKS_FUNDS_SORT_NAME: String = "savings.stocksFunds.sort.name"
    const val SAVINGS_STOCKS_FUNDS_SORT_RETURN: String = "savings.stocksFunds.sort.return"
    const val SAVINGS_STOCKS_FUNDS_SORT_WEIGHT: String = "savings.stocksFunds.sort.weight"
    const val SAVINGS_STOCKS_FUNDS_SORT_DAY: String = "savings.stocksFunds.sort.day"
    const val SAVINGS_STOCKS_FUNDS_SEARCH_PLACEHOLDER: String = "savings.stocksFunds.searchPlaceholder"
    const val SAVINGS_STOCKS_FUNDS_PORTFOLIO: String = "savings.stocksFunds.portfolio"
    const val SAVINGS_STOCKS_FUNDS_DIALOG_ADD_TICKER_TITLE: String = "savings.stocksFunds.dialog.addTicker.title"
    const val SAVINGS_STOCKS_FUNDS_DIALOG_BUY_TICKER_TITLE: String = "savings.stocksFunds.dialog.buyTicker.title"
    const val SAVINGS_STOCKS_FUNDS_DIALOG_SELL_TICKER_TITLE: String = "savings.stocksFunds.dialog.sellTicker.title"
    const val SAVINGS_STOCKS_FUNDS_DIALOG_ADD_DIVIDEND_TITLE: String =
        "savings.stocksFunds.dialog.addDividend.title"
    const val SAVINGS_STOCKS_FUNDS_DIALOG_ADD_CRYPTO_EXCHANGE_TITLE: String =
        "savings.stocksFunds.dialog.addCryptoExchange.title"
    const val SAVINGS_STOCKS_FUNDS_DIALOG_TICKER_ARCHIVE_TITLE: String =
        "savings.stocksFunds.dialog.tickerArchive.title"
    const val SAVINGS_STOCKS_FUNDS_DIALOG_INVESTMENT_TRANSACTIONS_TITLE: String =
        "savings.stocksFunds.dialog.investmentTransactions.title"
    const val SAVINGS_STOCKS_FUNDS_DIALOG_EDIT_TICKER_TITLE: String = "savings.stocksFunds.dialog.editTicker.title"
    const val SAVINGS_STOCKS_FUNDS_DIALOG_NO_SELECTION_TITLE: String =
        "savings.stocksFunds.dialog.noSelection.title"
    const val SAVINGS_STOCKS_FUNDS_DIALOG_NO_SELECTION_BUY_MESSAGE: String =
        "savings.stocksFunds.dialog.noSelection.buy.message"
    const val SAVINGS_STOCKS_FUNDS_DIALOG_NO_SELECTION_SELL_MESSAGE: String =
        "savings.stocksFunds.dialog.noSelection.sell.message"
    const val SAVINGS_STOCKS_FUNDS_DIALOG_NO_SELECTION_ADD_DIVIDEND_MESSAGE: String =
        "savings.stocksFunds.dialog.noSelection.addDividend.message"
    const val SAVINGS_STOCKS_FUNDS_DIALOG_NO_SELECTION_EDIT_MESSAGE: String =
        "savings.stocksFunds.dialog.noSelection.edit.message"
    const val SAVINGS_STOCKS_FUNDS_DIALOG_NO_SELECTION_DELETE_MESSAGE: String =
        "savings.stocksFunds.dialog.noSelection.delete.message"
    const val SAVINGS_STOCKS_FUNDS_DIALOG_NO_SELECTION_MESSAGE: String =
        "savings.stocksFunds.dialog.noSelection.message"
    const val SAVINGS_STOCKS_FUNDS_DIALOG_HAS_TRANSACTIONS_TITLE: String =
        "savings.stocksFunds.dialog.hasTransactions.title"
    const val SAVINGS_STOCKS_FUNDS_DIALOG_HAS_TRANSACTIONS_MESSAGE: String =
        "savings.stocksFunds.dialog.hasTransactions.message"
    const val SAVINGS_STOCKS_FUNDS_DIALOG_CONFIRMATION_DELETE_TITLE: String =
        "savings.stocksFunds.dialog.confirmationDelete.title"
    const val SAVINGS_STOCKS_FUNDS_DIALOG_UPDATE_PRICES_SUCCESS_TITLE: String =
        "savings.stocksFunds.dialog.updatePrices.success.title"
    const val SAVINGS_STOCKS_FUNDS_DIALOG_UPDATE_PRICES_SUCCESS_MESSAGE: String =
        "savings.stocksFunds.dialog.updatePrices.success.message"
    const val SAVINGS_STOCKS_FUNDS_DIALOG_UPDATE_PRICES_ERROR_TITLE: String =
        "savings.stocksFunds.dialog.updatePrices.error.title"
    const val SAVINGS_STOCKS_FUNDS_DIALOG_UPDATE_PRICES_ERROR_ALL_FAILED: String =
        "savings.stocksFunds.dialog.updatePrices.error.allFailed"
    const val SAVINGS_STOCKS_FUNDS_DIALOG_UPDATE_PRICES_ERROR_SOME_FAILED: String =
        "savings.stocksFunds.dialog.updatePrices.error.someFailed"
    const val SAVINGS_STOCKS_FUNDS_TABLE_HEADER_ID: String = "savings.stocksFunds.table.header.id"
    const val SAVINGS_STOCKS_FUNDS_TABLE_HEADER_NAME: String = "savings.stocksFunds.table.header.name"
    const val SAVINGS_STOCKS_FUNDS_TABLE_HEADER_SYMBOL: String = "savings.stocksFunds.table.header.symbol"
    const val SAVINGS_STOCKS_FUNDS_TABLE_HEADER_TYPE: String = "savings.stocksFunds.table.header.type"
    const val SAVINGS_STOCKS_FUNDS_TABLE_HEADER_QUANTITY_OWNED: String =
        "savings.stocksFunds.table.header.quantityOwned"
    const val SAVINGS_STOCKS_FUNDS_TABLE_HEADER_UNIT_PRICE: String = "savings.stocksFunds.table.header.unitPrice"
    const val SAVINGS_STOCKS_FUNDS_TABLE_HEADER_TOTAL_VALUE: String = "savings.stocksFunds.table.header.totalValue"
    const val SAVINGS_STOCKS_FUNDS_TABLE_HEADER_AVERAGE_UNIT_PRICE: String =
        "savings.stocksFunds.table.header.averageUnitPrice"

    // Savings - Brazilian Market Indicators
    const val SAVINGS_INDICATORS_SELIC: String = "savings.indicators.selic"
    const val SAVINGS_INDICATORS_IPCA_12_MONTHS: String = "savings.indicators.ipca12Months"
    const val SAVINGS_INDICATORS_LAST_UPDATE: String = "savings.indicators.lastUpdate"

    // Savings - Market Quotes
    const val SAVINGS_QUOTES_DOLLAR: String = "savings.quotes.dollar"
    const val SAVINGS_QUOTES_EURO: String = "savings.quotes.euro"
    const val SAVINGS_QUOTES_IBOVESPA: String = "savings.quotes.ibovespa"
    const val SAVINGS_QUOTES_BITCOIN: String = "savings.quotes.bitcoin"
    const val SAVINGS_QUOTES_ETHEREUM: String = "savings.quotes.ethereum"

    // Savings - Commodities
    const val SAVINGS_COMMODITIES_TITLE: String = "savings.commodities.title"
    const val SAVINGS_COMMODITIES_GOLD: String = "savings.commodities.gold"
    const val SAVINGS_COMMODITIES_SOYBEAN: String = "savings.commodities.soybean"
    const val SAVINGS_COMMODITIES_COFFEE: String = "savings.commodities.coffee"
    const val SAVINGS_COMMODITIES_WHEAT: String = "savings.commodities.wheat"
    const val SAVINGS_COMMODITIES_OIL_BRENT: String = "savings.commodities.oilBrent"

    // Savings - Metrics
    const val SAVINGS_METRICS_TOTAL_RETURN: String = "savings.metrics.totalReturn"
    const val SAVINGS_METRICS_DIVIDEND_YIELD: String = "savings.metrics.dividendYield"
    const val SAVINGS_METRICS_TOTAL_INVESTED: String = "savings.metrics.totalInvested"
    const val SAVINGS_METRICS_CURRENT_VALUE: String = "savings.metrics.currentValue"
    const val SAVINGS_METRICS_PROFIT_LOSS: String = "savings.metrics.profitLoss"
    const val SAVINGS_METRICS_TOTAL_DIVIDENDS: String = "savings.metrics.totalDividends"
    const val SAVINGS_METRICS_VARIABLE: String = "savings.metrics.variable"
    const val SAVINGS_METRICS_FIXED: String = "savings.metrics.fixed"
    const val SAVINGS_METRICS_DESCRIPTION: String = "savings.metrics.description"
    const val SAVINGS_METRICS_TOTAL: String = "savings.metrics.total"

    // Savings - Allocation
    const val SAVINGS_ALLOCATION_TARGET: String = "savings.allocation.target"
    const val SAVINGS_ALLOCATION_STATUS_CRITICAL_LOW: String = "savings.allocation.status.criticalLow"
    const val SAVINGS_ALLOCATION_STATUS_WARNING_LOW: String = "savings.allocation.status.warningLow"
    const val SAVINGS_ALLOCATION_STATUS_ON_TARGET: String = "savings.allocation.status.onTarget"
    const val SAVINGS_ALLOCATION_STATUS_WARNING_HIGH: String = "savings.allocation.status.warningHigh"
    const val SAVINGS_ALLOCATION_STATUS_CRITICAL_HIGH: String = "savings.allocation.status.criticalHigh"

    // Savings - Top Performers
    const val SAVINGS_TOP_PERFORMERS_BEST: String = "savings.topPerformers.best"
    const val SAVINGS_TOP_PERFORMERS_WORST: String = "savings.topPerformers.worst"
    const val SAVINGS_TOP_PERFORMERS_HEADER_ASSET: String = "savings.topPerformers.header.asset"
    const val SAVINGS_TOP_PERFORMERS_HEADER_RETURN: String = "savings.topPerformers.header.return"
    const val SAVINGS_TOP_PERFORMERS_HEADER_VALUE: String = "savings.topPerformers.header.value"

    // Investment Target
    const val INVESTMENT_DIALOG_EDIT_TARGET_TITLE: String = "investment.dialog.editTarget.title"
    const val INVESTMENT_DIALOG_TARGET_UPDATED_TITLE: String = "investment.dialog.targetUpdated.title"
    const val INVESTMENT_DIALOG_TARGET_UPDATED_MESSAGE: String = "investment.dialog.targetUpdated.message"
    const val INVESTMENT_DIALOG_ERROR_UPDATING_TARGET_TITLE: String = "investment.dialog.errorUpdatingTarget.title"
    const val INVESTMENT_DIALOG_INVALID_PERCENTAGE_TITLE: String = "investment.dialog.invalidPercentage.title"
    const val INVESTMENT_DIALOG_INVALID_PERCENTAGE_MESSAGE: String = "investment.dialog.invalidPercentage.message"
    const val INVESTMENT_DIALOG_TOTAL_PERCENTAGE_VALIDATION_TITLE: String =
        "investment.dialog.totalPercentageValidation.title"
    const val INVESTMENT_DIALOG_TOTAL_PERCENTAGE_VALIDATION: String =
        "investment.dialog.totalPercentageValidation.message"

    const val INVESTMENT_DIALOG_PERFORMANCE_CALCULATION_TITLE: String =
        "investment.dialog.performanceCalculation.title"
    const val INVESTMENT_DIALOG_PERFORMANCE_CALCULATION_MESSAGE: String =
        "investment.dialog.performanceCalculation.message"

    // Savings - Bonds
    const val SAVINGS_BONDS_DIALOG_ADD_BOND_TITLE: String = "savings.bonds.dialog.addBond.title"
    const val SAVINGS_BONDS_DIALOG_NO_SELECTION_TITLE: String = "savings.bonds.dialog.noSelection.title"
    const val SAVINGS_BONDS_DIALOG_NO_SELECTION_EDIT_MESSAGE: String =
        "savings.bonds.dialog.noSelection.edit.message"
    const val SAVINGS_BONDS_DIALOG_NO_SELECTION_HISTORY_MESSAGE: String =
        "savings.bonds.dialog.noSelection.viewHistory.message"
    const val SAVINGS_BONDS_DIALOG_NO_SELECTION_DELETE_MESSAGE: String =
        "savings.bonds.dialog.noSelection.delete.message"
    const val SAVINGS_BONDS_DIALOG_EDIT_IN_DEVELOPMENT_TITLE: String =
        "savings.bonds.dialog.editInDevelopment.title"
    const val SAVINGS_BONDS_DIALOG_EDIT_IN_DEVELOPMENT_MESSAGE: String =
        "savings.bonds.dialog.editInDevelopment.message"
    const val SAVINGS_BONDS_DIALOG_ARCHIVE_IN_DEVELOPMENT_TITLE: String =
        "savings.bonds.dialog.archiveInDevelopment.title"
    const val SAVINGS_BONDS_DIALOG_ARCHIVE_IN_DEVELOPMENT_MESSAGE: String =
        "savings.bonds.dialog.archiveInDevelopment.message"
    const val SAVINGS_BONDS_DIALOG_EDIT_BOND_TITLE: String = "savings.bonds.dialog.editBond.title"
    const val SAVINGS_BONDS_DIALOG_CONFIRM_DELETE_TITLE: String = "savings.bonds.dialog.confirmDelete.title"
    const val SAVINGS_BONDS_DIALOG_CONFIRM_DELETE_MESSAGE: String = "savings.bonds.dialog.confirmDelete.message"
    const val SAVINGS_BONDS_DIALOG_BOND_DELETED_TITLE: String = "savings.bonds.dialog.bondDeleted.title"
    const val SAVINGS_BONDS_DIALOG_BOND_DELETED_MESSAGE: String = "savings.bonds.dialog.bondDeleted.message"
    const val SAVINGS_BONDS_DIALOG_ERROR_DELETING_BOND_TITLE: String =
        "savings.bonds.dialog.errorDeletingBond.title"
    const val SAVINGS_BONDS_DIALOG_HAS_OPERATIONS_TITLE: String = "savings.bonds.dialog.hasOperations.title"
    const val SAVINGS_BONDS_DIALOG_HAS_OPERATIONS_MESSAGE: String = "savings.bonds.dialog.hasOperations.message"
    const val SAVINGS_BONDS_DIALOG_BOND_ARCHIVED_TITLE: String = "savings.bonds.dialog.bondArchived.title"
    const val SAVINGS_BONDS_DIALOG_BOND_ARCHIVED_MESSAGE: String = "savings.bonds.dialog.bondArchived.message"
    const val SAVINGS_BONDS_DIALOG_BOND_ARCHIVE_TITLE: String = "savings.bonds.dialog.bondArchive.title"
    const val SAVINGS_BONDS_TABLE_HEADER_NAME: String = "savings.bonds.table.header.name"
    const val SAVINGS_BONDS_TABLE_HEADER_SYMBOL: String = "savings.bonds.table.header.symbol"
    const val SAVINGS_BONDS_TABLE_HEADER_TYPE: String = "savings.bonds.table.header.type"
    const val SAVINGS_BONDS_TABLE_HEADER_CURRENT_VALUE: String = "savings.bonds.table.header.currentValue"
    const val SAVINGS_BONDS_TABLE_HEADER_INVESTED_VALUE: String = "savings.bonds.table.header.investedValue"
    const val SAVINGS_BONDS_TABLE_HEADER_PROFIT_LOSS: String = "savings.bonds.table.header.profitLoss"
    const val SAVINGS_BONDS_TABLE_HEADER_CURRENT_MONTH_INTEREST: String =
        "savings.bonds.table.header.currentMonthInterest"
    const val SAVINGS_BONDS_TABLE_HEADER_TOTAL_ACCUMULATED_INTEREST: String =
        "savings.bonds.table.header.totalAccumulatedInterest"
    const val SAVINGS_BONDS_DIALOG_BUY_BOND_TITLE: String = "savings.bonds.dialog.buyBond.title"
    const val SAVINGS_BONDS_DIALOG_SELL_BOND_TITLE: String = "savings.bonds.dialog.sellBond.title"
    const val SAVINGS_BONDS_DIALOG_NO_SELECTION_BUY_MESSAGE: String = "savings.bonds.dialog.noSelection.buy.message"
    const val SAVINGS_BONDS_DIALOG_NO_SELECTION_SELL_MESSAGE: String =
        "savings.bonds.dialog.noSelection.sell.message"
    const val SAVINGS_BONDS_BUTTON_INTEREST_HISTORY: String = "savings.bonds.button.interestHistory"

    // Bond Labels
    const val BOND_LABEL_BOND: String = "bond.label.bond"
    const val BOND_LABEL_PROFIT: String = "bond.label.profit"

    // Bond Dialog Messages
    const val BOND_DIALOG_PURCHASE_ADDED_TITLE: String = "bond.dialog.purchaseAdded.title"
    const val BOND_DIALOG_PURCHASE_ADDED_MESSAGE: String = "bond.dialog.purchaseAdded.message"
    const val BOND_DIALOG_SALE_ADDED_TITLE: String = "bond.dialog.saleAdded.title"
    const val BOND_DIALOG_SALE_ADDED_MESSAGE: String = "bond.dialog.saleAdded.message"
    const val BOND_DIALOG_ERROR_BUYING_TITLE: String = "bond.dialog.errorBuying.title"
    const val BOND_DIALOG_ERROR_SELLING_TITLE: String = "bond.dialog.errorSelling.title"

    // Bond Table Headers
    const val BOND_TABLE_ID: String = "bond.table.id"
    const val BOND_TABLE_NAME: String = "bond.table.name"
    const val BOND_TABLE_SYMBOL: String = "bond.table.symbol"
    const val BOND_TABLE_ISSUER: String = "bond.table.issuer"
    const val BOND_TABLE_INVESTED_VALUE: String = "bond.table.investedValue"
    const val BOND_TABLE_OPERATION_TYPE: String = "bond.table.operationType"
    const val BOND_TABLE_BOND: String = "bond.table.bond"
    const val BOND_TABLE_TYPE: String = "bond.table.type"
    const val BOND_TABLE_DATE: String = "bond.table.date"
    const val BOND_TABLE_QUANTITY: String = "bond.table.quantity"
    const val BOND_TABLE_UNIT_PRICE: String = "bond.table.unitPrice"
    const val BOND_TABLE_FEES: String = "bond.table.fees"
    const val BOND_TABLE_TAXES: String = "bond.table.taxes"
    const val BOND_TABLE_PROFIT_LOSS: String = "bond.table.profitLoss"
    const val BOND_TABLE_TOTAL_AMOUNT: String = "bond.table.totalAmount"
    const val BOND_TABLE_WALLET: String = "bond.table.wallet"
    const val BOND_TABLE_STATUS: String = "bond.table.status"
    const val BOND_MATURITY_DATE: String = "bond.maturityDate"

    // Fundamental Analysis
    const val FUNDAMENTAL_ANALYSIS_DIALOG_TITLE: String = "fundamentalAnalysis.dialog.title"
    const val FUNDAMENTAL_ANALYSIS_COMPANY_NAME: String = "fundamentalAnalysis.companyName"
    const val FUNDAMENTAL_ANALYSIS_SECTOR: String = "fundamentalAnalysis.sector"
    const val FUNDAMENTAL_ANALYSIS_INDUSTRY: String = "fundamentalAnalysis.industry"
    const val FUNDAMENTAL_ANALYSIS_CURRENCY: String = "fundamentalAnalysis.currency"
    const val FUNDAMENTAL_ANALYSIS_LAST_UPDATE: String = "fundamentalAnalysis.lastUpdate"
    const val FUNDAMENTAL_ANALYSIS_PERIOD: String = "fundamentalAnalysis.period"
    const val FUNDAMENTAL_ANALYSIS_BUTTON_REFRESH: String = "fundamentalAnalysis.button.refresh"
    const val FUNDAMENTAL_ANALYSIS_BUTTON_CLOSE: String = "fundamentalAnalysis.button.close"
    const val FUNDAMENTAL_ANALYSIS_LOADING: String = "fundamentalAnalysis.loading"
    const val FUNDAMENTAL_ANALYSIS_ERROR_TITLE: String = "fundamentalAnalysis.error.title"
    const val FUNDAMENTAL_ANALYSIS_ERROR_CONNECTION_TITLE: String = "fundamentalAnalysis.error.connection.title"
    const val FUNDAMENTAL_ANALYSIS_ERROR_CONNECTION_MESSAGE: String = "fundamentalAnalysis.error.connection.message"

    // Fundamental Analysis - Tabs
    const val FUNDAMENTAL_ANALYSIS_TAB_PROFITABILITY: String = "fundamentalAnalysis.tab.profitability"
    const val FUNDAMENTAL_ANALYSIS_TAB_VALUATION: String = "fundamentalAnalysis.tab.valuation"
    const val FUNDAMENTAL_ANALYSIS_TAB_GROWTH: String = "fundamentalAnalysis.tab.growth"
    const val FUNDAMENTAL_ANALYSIS_TAB_DEBT: String = "fundamentalAnalysis.tab.debt"
    const val FUNDAMENTAL_ANALYSIS_TAB_EFFICIENCY: String = "fundamentalAnalysis.tab.efficiency"
    const val FUNDAMENTAL_ANALYSIS_TAB_CASH_GENERATION: String = "fundamentalAnalysis.tab.cashGeneration"
    const val FUNDAMENTAL_ANALYSIS_TAB_PRICE_PERFORMANCE: String = "fundamentalAnalysis.tab.pricePerformance"

    // Fundamental Analysis - Metrics
    const val FUNDAMENTAL_ANALYSIS_METRIC_ROE: String = "fundamentalAnalysis.metric.roe"
    const val FUNDAMENTAL_ANALYSIS_METRIC_ROIC: String = "fundamentalAnalysis.metric.roic"
    const val FUNDAMENTAL_ANALYSIS_METRIC_NET_MARGIN: String = "fundamentalAnalysis.metric.netMargin"
    const val FUNDAMENTAL_ANALYSIS_METRIC_EBITDA_MARGIN: String = "fundamentalAnalysis.metric.ebitdaMargin"
    const val FUNDAMENTAL_ANALYSIS_METRIC_CURRENT_PRICE: String = "fundamentalAnalysis.metric.currentPrice"
    const val FUNDAMENTAL_ANALYSIS_METRIC_MARKET_CAP: String = "fundamentalAnalysis.metric.marketCap"
    const val FUNDAMENTAL_ANALYSIS_METRIC_ENTERPRISE_VALUE: String = "fundamentalAnalysis.metric.enterpriseValue"
    const val FUNDAMENTAL_ANALYSIS_METRIC_EPS: String = "fundamentalAnalysis.metric.eps"
    const val FUNDAMENTAL_ANALYSIS_METRIC_PE_RATIO: String = "fundamentalAnalysis.metric.peRatio"
    const val FUNDAMENTAL_ANALYSIS_METRIC_PEG_RATIO: String = "fundamentalAnalysis.metric.pegRatio"
    const val FUNDAMENTAL_ANALYSIS_METRIC_EV_EBITDA: String = "fundamentalAnalysis.metric.evEbitda"
    const val FUNDAMENTAL_ANALYSIS_METRIC_EARNINGS_YIELD: String = "fundamentalAnalysis.metric.earningsYield"
    const val FUNDAMENTAL_ANALYSIS_METRIC_FCF_YIELD: String = "fundamentalAnalysis.metric.fcfYield"
    const val FUNDAMENTAL_ANALYSIS_METRIC_DIVIDEND_YIELD: String = "fundamentalAnalysis.metric.dividendYield"
    const val FUNDAMENTAL_ANALYSIS_METRIC_DIVIDEND_RATE: String = "fundamentalAnalysis.metric.dividendRate"
    const val FUNDAMENTAL_ANALYSIS_METRIC_PAYOUT_RATIO: String = "fundamentalAnalysis.metric.payoutRatio"
    const val FUNDAMENTAL_ANALYSIS_METRIC_GRAHAM_NUMBER: String = "fundamentalAnalysis.metric.grahamNumber"
    const val FUNDAMENTAL_ANALYSIS_METRIC_GRAHAM_FAIR_VALUE: String = "fundamentalAnalysis.metric.grahamFairValue"
    const val FUNDAMENTAL_ANALYSIS_METRIC_MARGIN_OF_SAFETY: String = "fundamentalAnalysis.metric.marginOfSafety"
    const val FUNDAMENTAL_ANALYSIS_METRIC_REVENUE_GROWTH_YOY: String = "fundamentalAnalysis.metric.revenueGrowthYoy"
    const val FUNDAMENTAL_ANALYSIS_METRIC_REVENUE_GROWTH_CAGR: String =
        "fundamentalAnalysis.metric.revenueGrowthCagr"
    const val FUNDAMENTAL_ANALYSIS_METRIC_REVENUE_GROWTH_YEARS: String =
        "fundamentalAnalysis.metric.revenueGrowthYears"
    const val FUNDAMENTAL_ANALYSIS_METRIC_TOTAL_DEBT: String = "fundamentalAnalysis.metric.totalDebt"
    const val FUNDAMENTAL_ANALYSIS_METRIC_NET_DEBT: String = "fundamentalAnalysis.metric.netDebt"
    const val FUNDAMENTAL_ANALYSIS_METRIC_NET_DEBT_EBITDA: String = "fundamentalAnalysis.metric.netDebtEbitda"
    const val FUNDAMENTAL_ANALYSIS_METRIC_CURRENT_RATIO: String = "fundamentalAnalysis.metric.currentRatio"
    const val FUNDAMENTAL_ANALYSIS_METRIC_ASSET_TURNOVER: String = "fundamentalAnalysis.metric.assetTurnover"
    const val FUNDAMENTAL_ANALYSIS_METRIC_EBITDA: String = "fundamentalAnalysis.metric.ebitda"
    const val FUNDAMENTAL_ANALYSIS_METRIC_FREE_CASH_FLOW: String = "fundamentalAnalysis.metric.freeCashFlow"
    const val FUNDAMENTAL_ANALYSIS_METRIC_OPERATING_CASH_FLOW: String =
        "fundamentalAnalysis.metric.operatingCashFlow"
    const val FUNDAMENTAL_ANALYSIS_METRIC_CAPEX: String = "fundamentalAnalysis.metric.capex"
    const val FUNDAMENTAL_ANALYSIS_METRIC_FCF_NET_INCOME: String = "fundamentalAnalysis.metric.fcfNetIncome"
    const val FUNDAMENTAL_ANALYSIS_METRIC_DAY_HIGH: String = "fundamentalAnalysis.metric.dayHigh"
    const val FUNDAMENTAL_ANALYSIS_METRIC_DAY_LOW: String = "fundamentalAnalysis.metric.dayLow"
    const val FUNDAMENTAL_ANALYSIS_METRIC_CHANGE_1D: String = "fundamentalAnalysis.metric.change1d"
    const val FUNDAMENTAL_ANALYSIS_METRIC_CHANGE_5D: String = "fundamentalAnalysis.metric.change5d"
    const val FUNDAMENTAL_ANALYSIS_METRIC_CHANGE_1M: String = "fundamentalAnalysis.metric.change1m"
    const val FUNDAMENTAL_ANALYSIS_METRIC_CHANGE_3M: String = "fundamentalAnalysis.metric.change3m"
    const val FUNDAMENTAL_ANALYSIS_METRIC_CHANGE_6M: String = "fundamentalAnalysis.metric.change6m"
    const val FUNDAMENTAL_ANALYSIS_METRIC_CHANGE_YTD: String = "fundamentalAnalysis.metric.changeYtd"
    const val FUNDAMENTAL_ANALYSIS_METRIC_CHANGE_1Y: String = "fundamentalAnalysis.metric.change1y"
    const val FUNDAMENTAL_ANALYSIS_METRIC_52W_HIGH: String = "fundamentalAnalysis.metric.52wHigh"
    const val FUNDAMENTAL_ANALYSIS_METRIC_52W_LOW: String = "fundamentalAnalysis.metric.52wLow"
    const val FUNDAMENTAL_ANALYSIS_METRIC_DISTANCE_52W_HIGH: String = "fundamentalAnalysis.metric.distance52wHigh"
    const val FUNDAMENTAL_ANALYSIS_METRIC_DISTANCE_52W_LOW: String = "fundamentalAnalysis.metric.distance52wLow"

    const val FUNDAMENTAL_ANALYSIS_METRIC_ROE_TOOLTIP: String = "fundamentalAnalysis.metric.roe.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_ROIC_TOOLTIP: String = "fundamentalAnalysis.metric.roic.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_NET_MARGIN_TOOLTIP: String =
        "fundamentalAnalysis.metric.netMargin.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_EBITDA_MARGIN_TOOLTIP: String =
        "fundamentalAnalysis.metric.ebitdaMargin.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_CURRENT_PRICE_TOOLTIP: String =
        "fundamentalAnalysis.metric.currentPrice.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_MARKET_CAP_TOOLTIP: String =
        "fundamentalAnalysis.metric.marketCap.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_ENTERPRISE_VALUE_TOOLTIP: String =
        "fundamentalAnalysis.metric.enterpriseValue.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_EPS_TOOLTIP: String = "fundamentalAnalysis.metric.eps.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_PE_RATIO_TOOLTIP: String = "fundamentalAnalysis.metric.peRatio.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_PEG_RATIO_TOOLTIP: String = "fundamentalAnalysis.metric.pegRatio.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_EV_EBITDA_TOOLTIP: String = "fundamentalAnalysis.metric.evEbitda.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_EARNINGS_YIELD_TOOLTIP: String =
        "fundamentalAnalysis.metric.earningsYield.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_FCF_YIELD_TOOLTIP: String = "fundamentalAnalysis.metric.fcfYield.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_DIVIDEND_YIELD_TOOLTIP: String =
        "fundamentalAnalysis.metric.dividendYield.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_DIVIDEND_RATE_TOOLTIP: String =
        "fundamentalAnalysis.metric.dividendRate.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_PAYOUT_RATIO_TOOLTIP: String =
        "fundamentalAnalysis.metric.payoutRatio.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_GRAHAM_NUMBER_TOOLTIP: String =
        "fundamentalAnalysis.metric.grahamNumber.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_GRAHAM_FAIR_VALUE_TOOLTIP: String =
        "fundamentalAnalysis.metric.grahamFairValue.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_MARGIN_OF_SAFETY_TOOLTIP: String =
        "fundamentalAnalysis.metric.marginOfSafety.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_REVENUE_GROWTH_YOY_TOOLTIP: String =
        "fundamentalAnalysis.metric.revenueGrowthYoy.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_REVENUE_GROWTH_CAGR_TOOLTIP: String =
        "fundamentalAnalysis.metric.revenueGrowthCagr.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_REVENUE_GROWTH_YEARS_TOOLTIP: String =
        "fundamentalAnalysis.metric.revenueGrowthYears.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_TOTAL_DEBT_TOOLTIP: String =
        "fundamentalAnalysis.metric.totalDebt.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_NET_DEBT_TOOLTIP: String = "fundamentalAnalysis.metric.netDebt.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_NET_DEBT_EBITDA_TOOLTIP: String =
        "fundamentalAnalysis.metric.netDebtEbitda.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_CURRENT_RATIO_TOOLTIP: String =
        "fundamentalAnalysis.metric.currentRatio.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_ASSET_TURNOVER_TOOLTIP: String =
        "fundamentalAnalysis.metric.assetTurnover.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_EBITDA_TOOLTIP: String = "fundamentalAnalysis.metric.ebitda.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_FREE_CASH_FLOW_TOOLTIP: String =
        "fundamentalAnalysis.metric.freeCashFlow.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_OPERATING_CASH_FLOW_TOOLTIP: String =
        "fundamentalAnalysis.metric.operatingCashFlow.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_CAPEX_TOOLTIP: String = "fundamentalAnalysis.metric.capex.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_FCF_NET_INCOME_TOOLTIP: String =
        "fundamentalAnalysis.metric.fcfNetIncome.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_DAY_HIGH_TOOLTIP: String = "fundamentalAnalysis.metric.dayHigh.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_DAY_LOW_TOOLTIP: String = "fundamentalAnalysis.metric.dayLow.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_CHANGE_1D_TOOLTIP: String = "fundamentalAnalysis.metric.change1d.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_CHANGE_5D_TOOLTIP: String = "fundamentalAnalysis.metric.change5d.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_CHANGE_1M_TOOLTIP: String = "fundamentalAnalysis.metric.change1m.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_CHANGE_3M_TOOLTIP: String = "fundamentalAnalysis.metric.change3m.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_CHANGE_6M_TOOLTIP: String = "fundamentalAnalysis.metric.change6m.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_CHANGE_YTD_TOOLTIP: String =
        "fundamentalAnalysis.metric.changeYtd.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_CHANGE_1Y_TOOLTIP: String = "fundamentalAnalysis.metric.change1y.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_52W_HIGH_TOOLTIP: String = "fundamentalAnalysis.metric.52wHigh.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_52W_LOW_TOOLTIP: String = "fundamentalAnalysis.metric.52wLow.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_DISTANCE_52W_HIGH_TOOLTIP: String =
        "fundamentalAnalysis.metric.distance52wHigh.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_DISTANCE_52W_LOW_TOOLTIP: String =
        "fundamentalAnalysis.metric.distance52wLow.tooltip"

    // Period Types
    const val PERIOD_TYPE_ANNUAL: String = "periodType.annual"
    const val PERIOD_TYPE_QUARTERLY: String = "periodType.quarterly"

    // Fundamental Analysis - Metadata
    const val FUNDAMENTAL_ANALYSIS_REFERENCE_DATE: String = "fundamentalAnalysis.referenceDate"

    // Fundamental Analysis - Reasons a metric has no value
    const val FUNDAMENTAL_ANALYSIS_REASON_NEGATIVE_EPS: String = "fundamentalAnalysis.reason.negativeEps"
    const val FUNDAMENTAL_ANALYSIS_REASON_NEGATIVE_EQUITY: String = "fundamentalAnalysis.reason.negativeEquity"
    const val FUNDAMENTAL_ANALYSIS_REASON_NEGATIVE_GROWTH: String = "fundamentalAnalysis.reason.negativeGrowth"
    const val FUNDAMENTAL_ANALYSIS_REASON_INSUFFICIENT_HISTORY: String =
        "fundamentalAnalysis.reason.insufficientHistory"
    const val FUNDAMENTAL_ANALYSIS_REASON_NOT_APPLICABLE: String = "fundamentalAnalysis.reason.notApplicable"
    const val FUNDAMENTAL_ANALYSIS_REASON_DATA_UNAVAILABLE: String = "fundamentalAnalysis.reason.dataUnavailable"

    // Fundamental Analysis - Insights (valuation and quality) and sector comparison
    const val FUNDAMENTAL_ANALYSIS_INSIGHTS_VALUATION_TITLE: String = "fundamentalAnalysis.insights.valuation.title"
    const val FUNDAMENTAL_ANALYSIS_INSIGHTS_VALUATION_CHEAP: String = "fundamentalAnalysis.insights.valuation.cheap"
    const val FUNDAMENTAL_ANALYSIS_INSIGHTS_VALUATION_FAIR: String = "fundamentalAnalysis.insights.valuation.fair"
    const val FUNDAMENTAL_ANALYSIS_INSIGHTS_VALUATION_EXPENSIVE: String =
        "fundamentalAnalysis.insights.valuation.expensive"
    const val FUNDAMENTAL_ANALYSIS_INSIGHTS_VALUATION_UNAVAILABLE: String =
        "fundamentalAnalysis.insights.valuation.unavailable"
    const val FUNDAMENTAL_ANALYSIS_INSIGHTS_VALUATION_EPS_FROM_STATEMENT: String =
        "fundamentalAnalysis.insights.valuation.epsFromStatement"
    const val FUNDAMENTAL_ANALYSIS_INSIGHTS_VALUATION_TOOLTIP: String = "fundamentalAnalysis.insights.valuation.tooltip"
    const val FUNDAMENTAL_ANALYSIS_INSIGHTS_QUALITY_TITLE: String = "fundamentalAnalysis.insights.quality.title"
    const val FUNDAMENTAL_ANALYSIS_INSIGHTS_QUALITY_WEAK: String = "fundamentalAnalysis.insights.quality.weak"
    const val FUNDAMENTAL_ANALYSIS_INSIGHTS_QUALITY_REGULAR: String = "fundamentalAnalysis.insights.quality.regular"
    const val FUNDAMENTAL_ANALYSIS_INSIGHTS_QUALITY_GOOD: String = "fundamentalAnalysis.insights.quality.good"
    const val FUNDAMENTAL_ANALYSIS_INSIGHTS_QUALITY_EXCELLENT: String = "fundamentalAnalysis.insights.quality.excellent"
    const val FUNDAMENTAL_ANALYSIS_INSIGHTS_QUALITY_UNAVAILABLE: String =
        "fundamentalAnalysis.insights.quality.unavailable"
    const val FUNDAMENTAL_ANALYSIS_INSIGHTS_QUALITY_TOOLTIP: String = "fundamentalAnalysis.insights.quality.tooltip"
    const val FUNDAMENTAL_ANALYSIS_INSIGHTS_QUALITY_TIP_PROFITABILITY: String =
        "fundamentalAnalysis.insights.quality.tip.profitability"
    const val FUNDAMENTAL_ANALYSIS_INSIGHTS_QUALITY_TIP_DEBT: String = "fundamentalAnalysis.insights.quality.tip.debt"
    const val FUNDAMENTAL_ANALYSIS_INSIGHTS_QUALITY_TIP_GROWTH: String =
        "fundamentalAnalysis.insights.quality.tip.growth"
    const val FUNDAMENTAL_ANALYSIS_INSIGHTS_QUALITY_TIP_CASH: String = "fundamentalAnalysis.insights.quality.tip.cash"
    const val FUNDAMENTAL_ANALYSIS_SECTOR_MEDIAN: String = "fundamentalAnalysis.sector.median"
    const val FUNDAMENTAL_ANALYSIS_SECTOR_FEW_PEERS: String = "fundamentalAnalysis.sector.fewPeers"
    const val FUNDAMENTAL_ANALYSIS_SECTOR_UNKNOWN: String = "fundamentalAnalysis.sector.unknown"
    const val FUNDAMENTAL_ANALYSIS_TAB_INCOME: String = "fundamentalAnalysis.tab.income"
    const val FUNDAMENTAL_ANALYSIS_TAB_VALUE: String = "fundamentalAnalysis.tab.value"
    const val FUNDAMENTAL_ANALYSIS_METRIC_LAST_DIVIDEND: String = "fundamentalAnalysis.metric.lastDividend"
    const val FUNDAMENTAL_ANALYSIS_METRIC_LAST_DIVIDEND_TOOLTIP: String =
        "fundamentalAnalysis.metric.lastDividend.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_DIVIDENDS_12M: String = "fundamentalAnalysis.metric.dividends12m"
    const val FUNDAMENTAL_ANALYSIS_METRIC_DIVIDENDS_12M_TOOLTIP: String =
        "fundamentalAnalysis.metric.dividends12m.tooltip"
    const val FUNDAMENTAL_ANALYSIS_METRIC_PRICE_TO_BOOK: String = "fundamentalAnalysis.metric.priceToBook"
    const val FUNDAMENTAL_ANALYSIS_METRIC_PRICE_TO_BOOK_TOOLTIP: String =
        "fundamentalAnalysis.metric.priceToBook.tooltip"
    const val FUNDAMENTAL_ANALYSIS_FUND_NOTICE: String = "fundamentalAnalysis.fund.notice"
    const val FUNDAMENTAL_ANALYSIS_FUND_DIVIDENDS_CHART_TITLE: String = "fundamentalAnalysis.fund.dividendsChart"

    // Fundamental Analysis - Errors
    const val FUNDAMENTAL_ANALYSIS_ERROR_INVALID_TICKER_TYPE_TITLE: String =
        "fundamentalAnalysis.error.invalidTickerType.title"
    const val FUNDAMENTAL_ANALYSIS_ERROR_INVALID_TICKER_TYPE_MESSAGE: String =
        "fundamentalAnalysis.error.invalidTickerType.message"

    const val BOND_INTEREST_RATE: String = "bond.interestRate"

    // Bond Tabs
    const val BOND_TAB_PURCHASE: String = "bond.tab.purchase"
    const val BOND_TAB_SALE: String = "bond.tab.sale"

    const val BOND_LABEL_SELECT_TRANSACTION: String = "bond.label.selectTransaction"

    // Bond Transactions Dialog
    const val BOND_DIALOG_TRANSACTIONS_TITLE: String = "bond.dialog.transactions.title"

    // Bond Interest History Dialog
    const val BOND_DIALOG_INTEREST_HISTORY_TITLE: String = "bond.dialog.interestHistory.title"
    const val BOND_INTEREST_HISTORY_LABEL_TITLE: String = "bond.interestHistory.label.title"
    const val BOND_INTEREST_HISTORY_LABEL_TYPE: String = "bond.interestHistory.label.type"
    const val BOND_INTEREST_HISTORY_LABEL_INDEXATION: String = "bond.interestHistory.label.indexation"
    const val BOND_INTEREST_HISTORY_TABLE_MONTH: String = "bond.interestHistory.table.month"
    const val BOND_INTEREST_HISTORY_TABLE_QUANTITY: String = "bond.interestHistory.table.quantity"
    const val BOND_INTEREST_HISTORY_TABLE_INVESTED_AMOUNT: String = "bond.interestHistory.table.investedAmount"
    const val BOND_INTEREST_HISTORY_TABLE_MONTHLY_INTEREST: String = "bond.interestHistory.table.monthlyInterest"
    const val BOND_INTEREST_HISTORY_TABLE_ACCUMULATED_INTEREST: String =
        "bond.interestHistory.table.accumulatedInterest"
    const val BOND_INTEREST_HISTORY_TABLE_FINAL_VALUE: String = "bond.interestHistory.table.finalValue"
    const val BOND_INTEREST_HISTORY_TABLE_STATUS: String = "bond.interestHistory.table.status"
    const val BOND_INTEREST_HISTORY_BUTTON_EDIT_INTEREST: String = "bond.interestHistory.button.editInterest"
    const val BOND_INTEREST_HISTORY_BUTTON_RESET_TO_AUTOMATIC: String =
        "bond.interestHistory.button.resetToAutomatic"
    const val BOND_INTEREST_HISTORY_BUTTON_CLOSE: String = "bond.interestHistory.button.close"
    const val BOND_INTEREST_HISTORY_STATUS_ADJUSTED: String = "bond.interestHistory.status.adjusted"
    const val BOND_INTEREST_HISTORY_STATUS_AUTOMATIC: String = "bond.interestHistory.status.automatic"
    const val BOND_INTEREST_HISTORY_DIALOG_EDIT_INTEREST_TITLE: String =
        "bond.interestHistory.dialog.editInterest.title"
    const val BOND_INTEREST_HISTORY_DIALOG_EDIT_INTEREST_HEADER: String =
        "bond.interestHistory.dialog.editInterest.header"
    const val BOND_INTEREST_HISTORY_DIALOG_EDIT_INTEREST_CONTENT: String =
        "bond.interestHistory.dialog.editInterest.content"
    const val BOND_INTEREST_HISTORY_DIALOG_NO_MONTH_SELECTED_TITLE: String =
        "bond.interestHistory.dialog.noMonthSelected.title"
    const val BOND_INTEREST_HISTORY_DIALOG_NO_MONTH_SELECTED_MESSAGE: String =
        "bond.interestHistory.dialog.noMonthSelected.message"
    const val BOND_INTEREST_HISTORY_DIALOG_INVALID_VALUE_TITLE: String =
        "bond.interestHistory.dialog.invalidValue.title"
    const val BOND_INTEREST_HISTORY_DIALOG_INVALID_VALUE_MESSAGE: String =
        "bond.interestHistory.dialog.invalidValue.message"
    const val BOND_INTEREST_HISTORY_DIALOG_INVALID_NUMBER_TITLE: String =
        "bond.interestHistory.dialog.invalidNumber.title"
    const val BOND_INTEREST_HISTORY_DIALOG_INVALID_NUMBER_MESSAGE: String =
        "bond.interestHistory.dialog.invalidNumber.message"
    const val BOND_INTEREST_HISTORY_DIALOG_INTEREST_ADJUSTED_TITLE: String =
        "bond.interestHistory.dialog.interestAdjusted.title"
    const val BOND_INTEREST_HISTORY_DIALOG_INTEREST_ADJUSTED_MESSAGE: String =
        "bond.interestHistory.dialog.interestAdjusted.message"
    const val BOND_INTEREST_HISTORY_DIALOG_ERROR_ADJUSTING_TITLE: String =
        "bond.interestHistory.dialog.errorAdjusting.title"
    const val BOND_INTEREST_HISTORY_DIALOG_NO_ADJUSTED_MONTH_TITLE: String =
        "bond.interestHistory.dialog.noAdjustedMonth.title"
    const val BOND_INTEREST_HISTORY_DIALOG_NO_ADJUSTED_MONTH_MESSAGE: String =
        "bond.interestHistory.dialog.noAdjustedMonth.message"
    const val BOND_INTEREST_HISTORY_DIALOG_CONFIRM_RESET_TITLE: String =
        "bond.interestHistory.dialog.confirmReset.title"
    const val BOND_INTEREST_HISTORY_DIALOG_CONFIRM_RESET_HEADER: String =
        "bond.interestHistory.dialog.confirmReset.header"
    const val BOND_INTEREST_HISTORY_DIALOG_CONFIRM_RESET_MESSAGE: String =
        "bond.interestHistory.dialog.confirmReset.message"
    const val BOND_INTEREST_HISTORY_DIALOG_INTEREST_RESET_TITLE: String =
        "bond.interestHistory.dialog.interestReset.title"
    const val BOND_INTEREST_HISTORY_DIALOG_INTEREST_RESET_MESSAGE: String =
        "bond.interestHistory.dialog.interestReset.message"
    const val BOND_INTEREST_HISTORY_DIALOG_ERROR_RESETTING_TITLE: String =
        "bond.interestHistory.dialog.errorResetting.title"
    const val BOND_INTEREST_HISTORY_BUTTON_RECALCULATE_HISTORY: String =
        "bond.interestHistory.button.recalculateHistory"
    const val BOND_INTEREST_HISTORY_DIALOG_CONFIRM_RECALCULATE_HEADER: String =
        "bond.interestHistory.dialog.confirmRecalculate.header"
    const val BOND_INTEREST_HISTORY_DIALOG_CONFIRM_RECALCULATE_MESSAGE: String =
        "bond.interestHistory.dialog.confirmRecalculate.message"
    const val BOND_INTEREST_HISTORY_DIALOG_HISTORY_RECALCULATED_TITLE: String =
        "bond.interestHistory.dialog.historyRecalculated.title"
    const val BOND_INTEREST_HISTORY_DIALOG_HISTORY_RECALCULATED_MESSAGE: String =
        "bond.interestHistory.dialog.historyRecalculated.message"
    const val BOND_INTEREST_HISTORY_DIALOG_ERROR_RECALCULATING_TITLE: String =
        "bond.interestHistory.dialog.errorRecalculating.title"

    // Common Components - Budget Group Pane
    const val COMMON_BUDGET_GROUP_TARGET: String = "common.budgetGroup.target"
    const val COMMON_BUDGET_GROUP_OVERSPENT: String = "common.budgetGroup.overspent"
    const val COMMON_BUDGET_GROUP_REMAINING: String = "common.budgetGroup.remaining"
    const val COMMON_BUDGET_GROUP_ON_TRACK: String = "common.budgetGroup.onTrack"

    // Common Components - Calculator
    const val COMMON_CALCULATOR_INSERT_RESULT: String = "common.calculator.insertResult"

    // Common Components - Calendar
    const val COMMON_CALENDAR_ADD_EVENT: String = "common.calendar.addEvent"

    // Common Components - Credit Card Pane
    const val COMMON_CREDIT_CARD_ADD_DEBT: String = "common.creditCard.addDebt"
    const val COMMON_CREDIT_CARD_ADD_CREDIT: String = "common.creditCard.addCredit"
    const val COMMON_CREDIT_CARD_EDIT: String = "common.creditCard.edit"
    const val COMMON_CREDIT_CARD_ARCHIVE: String = "common.creditCard.archive"
    const val COMMON_CREDIT_CARD_DELETE: String = "common.creditCard.delete"
    const val COMMON_CREDIT_CARD_SHOW_REBATES: String = "common.creditCard.showRebates"
    const val COMMON_CREDIT_CARD_LIMIT: String = "common.creditCard.limit"
    const val COMMON_CREDIT_CARD_PENDING: String = "common.creditCard.pending"
    const val COMMON_CREDIT_CARD_FREE: String = "common.creditCard.free"
    const val COMMON_CREDIT_CARD_REBATE: String = "common.creditCard.rebate"
    const val COMMON_CREDIT_CARD_CLOSURE: String = "common.creditCard.closure"
    const val COMMON_CREDIT_CARD_NEXT_INVOICE: String = "common.creditCard.nextInvoice"
    const val COMMON_CREDIT_CARD_DUE_DATE: String = "common.creditCard.dueDate"
    const val COMMON_CREDIT_CARD_INVOICE: String = "common.creditCard.invoice"
    const val COMMON_CREDIT_CARD_OPEN: String = "common.creditCard.open"
    const val COMMON_CREDIT_CARD_CLOSED: String = "common.creditCard.closed"
    const val COMMON_CREDIT_CARD_REGISTER_PAYMENT: String = "common.creditCard.registerPayment"

    // Common Components - Goal Full Pane
    const val COMMON_GOAL_ADD_INCOME: String = "common.goal.addIncome"
    const val COMMON_GOAL_ADD_EXPENSE: String = "common.goal.addExpense"
    const val COMMON_GOAL_ADD_TRANSFER: String = "common.goal.addTransfer"
    const val COMMON_GOAL_EDIT: String = "common.goal.edit"
    const val COMMON_GOAL_COMPLETE_GOAL: String = "common.goal.completeGoal"
    const val COMMON_GOAL_UNCOMPLETE_GOAL: String = "common.goal.uncompleteGoal"
    const val COMMON_GOAL_ARCHIVE_GOAL: String = "common.goal.archiveGoal"
    const val COMMON_GOAL_UNARCHIVE_GOAL: String = "common.goal.unarchiveGoal"
    const val COMMON_GOAL_DELETE: String = "common.goal.delete"
    const val COMMON_GOAL_GOAL: String = "common.goal.goal"
    const val COMMON_GOAL_CURRENT: String = "common.goal.current"
    const val COMMON_GOAL_EXPECTATION_DATE: String = "common.goal.expectationDate"
    const val COMMON_GOAL_COMPLETION_DATE: String = "common.goal.completionDate"
    const val COMMON_GOAL_MISSING_DAYS: String = "common.goal.missingDays"
    const val COMMON_GOAL_IDEAL_PER_MONTH: String = "common.goal.idealPerMonth"

    // Common Components - Resume Pane
    const val COMMON_RESUME_INCOMES: String = "common.resume.incomes"
    const val COMMON_RESUME_EXPENSES: String = "common.resume.expenses"
    const val COMMON_RESUME_BALANCE: String = "common.resume.balance"
    const val COMMON_RESUME_SAVINGS: String = "common.resume.savings"
    const val COMMON_RESUME_NO_SAVINGS: String = "common.resume.noSavings"
    const val COMMON_RESUME_CREDIT_CARDS: String = "common.resume.creditCards"
    const val COMMON_RESUME_FORESEEN: String = "common.resume.foreseen"
    const val COMMON_RESUME_INVOICES_TO_PAY: String = "common.resume.invoicesToPay"

    // Common Components - Wallet Full Pane
    const val COMMON_WALLET_ADD_INCOME: String = "common.wallet.addIncome"
    const val COMMON_WALLET_ADD_EXPENSE: String = "common.wallet.addExpense"
    const val COMMON_WALLET_ADD_TRANSFER: String = "common.wallet.addTransfer"
    const val COMMON_WALLET_RENAME: String = "common.wallet.rename"
    const val COMMON_WALLET_CHANGE_TYPE: String = "common.wallet.changeType"
    const val COMMON_WALLET_ADJUST_BALANCE: String = "common.wallet.adjustBalance"
    const val COMMON_WALLET_ARCHIVE: String = "common.wallet.archive"
    const val COMMON_WALLET_DELETE: String = "common.wallet.delete"
    const val COMMON_WALLET_OPENING_BALANCE: String = "common.wallet.openingBalance"
    const val COMMON_WALLET_INCOMES: String = "common.wallet.incomes"
    const val COMMON_WALLET_EXPENSES: String = "common.wallet.expenses"
    const val COMMON_WALLET_CREDITED_TRANSFERS: String = "common.wallet.creditedTransfers"
    const val COMMON_WALLET_DEBITED_TRANSFERS: String = "common.wallet.debitedTransfers"
    const val COMMON_WALLET_CURRENT_BALANCE: String = "common.wallet.currentBalance"
    const val COMMON_WALLET_FORESEEN_BALANCE: String = "common.wallet.foreseenBalance"

    // Common Components - Dialogs and Messages
    // Goal Full Pane Dialogs
    const val COMMON_GOAL_DIALOG_ARCHIVED_TITLE: String = "common.goal.dialog.archived.title"
    const val COMMON_GOAL_DIALOG_ARCHIVED_CANNOT_ADD_INCOME: String = "common.goal.dialog.archived.cannotAddIncome"
    const val COMMON_GOAL_DIALOG_ARCHIVED_CANNOT_ADD_EXPENSE: String =
        "common.goal.dialog.archived.cannotAddExpense"
    const val COMMON_GOAL_DIALOG_ARCHIVED_CANNOT_ADD_TRANSFER: String =
        "common.goal.dialog.archived.cannotAddTransfer"
    const val COMMON_GOAL_DIALOG_REOPEN_TITLE: String = "common.goal.dialog.reopen.title"
    const val COMMON_GOAL_DIALOG_REOPEN_MESSAGE: String = "common.goal.dialog.reopen.message"
    const val COMMON_GOAL_DIALOG_COMPLETE_TITLE: String = "common.goal.dialog.complete.title"
    const val COMMON_GOAL_DIALOG_COMPLETE_MESSAGE: String = "common.goal.dialog.complete.message"
    const val COMMON_GOAL_DIALOG_COMPLETE_ERROR: String = "common.goal.dialog.complete.error"
    const val COMMON_GOAL_DIALOG_UNARCHIVE_TITLE: String = "common.goal.dialog.unarchive.title"
    const val COMMON_GOAL_DIALOG_UNARCHIVE_MESSAGE: String = "common.goal.dialog.unarchive.message"
    const val COMMON_GOAL_DIALOG_ARCHIVE_TITLE: String = "common.goal.dialog.archive.title"
    const val COMMON_GOAL_DIALOG_ARCHIVE_MESSAGE: String = "common.goal.dialog.archive.message"
    const val COMMON_GOAL_DIALOG_DELETE_HAS_TRANSACTIONS_TITLE: String =
        "common.goal.dialog.delete.hasTransactions.title"
    const val COMMON_GOAL_DIALOG_DELETE_HAS_TRANSACTIONS_MESSAGE: String =
        "common.goal.dialog.delete.hasTransactions.message"
    const val COMMON_GOAL_DIALOG_DELETE_TITLE: String = "common.goal.dialog.delete.title"
    const val COMMON_GOAL_DIALOG_DELETE_NAME: String = "common.goal.dialog.delete.name"
    const val COMMON_GOAL_DIALOG_DELETE_INITIAL_AMOUNT: String = "common.goal.dialog.delete.initialAmount"
    const val COMMON_GOAL_DIALOG_DELETE_CURRENT_AMOUNT: String = "common.goal.dialog.delete.currentAmount"
    const val COMMON_GOAL_DIALOG_DELETE_TARGET_AMOUNT: String = "common.goal.dialog.delete.targetAmount"
    const val COMMON_GOAL_DIALOG_DELETE_TARGET_DATE: String = "common.goal.dialog.delete.targetDate"
    const val COMMON_GOAL_DIALOG_DELETE_VIRTUAL_WALLETS: String = "common.goal.dialog.delete.virtualWallets"
    const val COMMON_GOAL_DIALOG_DELETE_ERROR: String = "common.goal.dialog.delete.error"

    // Wallet Full Pane Dialogs
    const val COMMON_WALLET_DIALOG_ARCHIVE_TITLE: String = "common.wallet.dialog.archive.title"
    const val COMMON_WALLET_DIALOG_ARCHIVE_MESSAGE: String = "common.wallet.dialog.archive.message"
    const val COMMON_WALLET_DIALOG_DELETE_HAS_TRANSACTIONS_TITLE: String =
        "common.wallet.dialog.delete.hasTransactions.title"
    const val COMMON_WALLET_DIALOG_DELETE_HAS_TRANSACTIONS_MESSAGE: String =
        "common.wallet.dialog.delete.hasTransactions.message"
    const val COMMON_WALLET_DIALOG_DELETE_TITLE: String = "common.wallet.dialog.delete.title"
    const val COMMON_WALLET_DIALOG_DELETE_MESSAGE: String = "common.wallet.dialog.delete.message"
    const val COMMON_WALLET_DIALOG_DELETE_VIRTUAL_WALLETS: String = "common.wallet.dialog.delete.virtualWallets"
    const val COMMON_WALLET_DIALOG_DELETE_SUCCESS_TITLE: String = "common.wallet.dialog.delete.success.title"
    const val COMMON_WALLET_DIALOG_DELETE_SUCCESS_MESSAGE: String = "common.wallet.dialog.delete.success.message"
    const val COMMON_WALLET_DIALOG_DELETE_ERROR: String = "common.wallet.dialog.delete.error"

    // Credit Card Pane Dialogs
    const val COMMON_CREDIT_CARD_DIALOG_ARCHIVE_TITLE: String = "common.creditCard.dialog.archive.title"
    const val COMMON_CREDIT_CARD_DIALOG_ARCHIVE_MESSAGE: String = "common.creditCard.dialog.archive.message"
    const val COMMON_CREDIT_CARD_DIALOG_ARCHIVE_SUCCESS_TITLE: String =
        "common.creditCard.dialog.archive.success.title"
    const val COMMON_CREDIT_CARD_DIALOG_ARCHIVE_SUCCESS_MESSAGE: String =
        "common.creditCard.dialog.archive.success.message"
    const val COMMON_CREDIT_CARD_DIALOG_ARCHIVE_ERROR: String = "common.creditCard.dialog.archive.error"
    const val COMMON_CREDIT_CARD_DIALOG_DELETE_HAS_DEBTS_TITLE: String =
        "common.creditCard.dialog.delete.hasDebts.title"
    const val COMMON_CREDIT_CARD_DIALOG_DELETE_HAS_DEBTS_MESSAGE: String =
        "common.creditCard.dialog.delete.hasDebts.message"
    const val COMMON_CREDIT_CARD_DIALOG_DELETE_TITLE: String = "common.creditCard.dialog.delete.title"
    const val COMMON_CREDIT_CARD_DIALOG_DELETE_MESSAGE: String = "common.creditCard.dialog.delete.message"
    const val COMMON_CREDIT_CARD_DIALOG_DELETE_SUCCESS_TITLE: String =
        "common.creditCard.dialog.delete.success.title"
    const val COMMON_CREDIT_CARD_DIALOG_DELETE_SUCCESS_MESSAGE: String =
        "common.creditCard.dialog.delete.success.message"
    const val COMMON_CREDIT_CARD_DIALOG_DELETE_ERROR: String = "common.creditCard.dialog.delete.error"

    // Calculator Dialog
    const val COMMON_CALCULATOR_DIALOG_ERROR_TITLE: String = "common.calculator.dialog.error.title"

    // Common Components - Modal Window Titles
    // Goal Full Pane Modal Titles
    const val COMMON_GOAL_MODAL_ADD_INCOME: String = "common.goal.modal.addIncome"
    const val COMMON_GOAL_MODAL_ADD_EXPENSE: String = "common.goal.modal.addExpense"
    const val COMMON_GOAL_MODAL_ADD_TRANSFER: String = "common.goal.modal.addTransfer"
    const val COMMON_GOAL_MODAL_EDIT_GOAL: String = "common.goal.modal.editGoal"

    // Wallet Full Pane Modal Titles
    const val COMMON_WALLET_MODAL_ADD_INCOME: String = "common.wallet.modal.addIncome"
    const val COMMON_WALLET_MODAL_ADD_EXPENSE: String = "common.wallet.modal.addExpense"
    const val COMMON_WALLET_MODAL_ADD_TRANSFER: String = "common.wallet.modal.addTransfer"
    const val COMMON_WALLET_MODAL_RENAME: String = "common.wallet.modal.rename"
    const val COMMON_WALLET_MODAL_CHANGE_TYPE: String = "common.wallet.modal.changeType"
    const val COMMON_WALLET_MODAL_CHANGE_BALANCE: String = "common.wallet.modal.changeBalance"

    // Credit Card Pane Modal Titles
    const val COMMON_CREDIT_CARD_MODAL_ADD_DEBT: String = "common.creditCard.modal.addDebt"
    const val COMMON_CREDIT_CARD_MODAL_ADD_CREDIT: String = "common.creditCard.modal.addCredit"
    const val COMMON_CREDIT_CARD_MODAL_EDIT: String = "common.creditCard.modal.edit"
    const val COMMON_CREDIT_CARD_MODAL_SHOW_CREDITS: String = "common.creditCard.modal.showCredits"
    const val COMMON_CREDIT_CARD_MODAL_REGISTER_PAYMENT: String = "common.creditCard.modal.registerPayment"

    // Calendar Modal Titles
    const val COMMON_CALENDAR_MODAL_ADD_EVENT: String = "common.calendar.modal.addEvent"

    // Common Dialog Elements
    // Dialog Labels
    const val DIALOG_LABEL_NAME: String = "dialog.label.name"
    const val DIALOG_LABEL_DESCRIPTION: String = "dialog.label.description"
    const val DIALOG_LABEL_AMOUNT: String = "dialog.label.amount"
    const val DIALOG_LABEL_DATE: String = "dialog.label.date"
    const val DIALOG_LABEL_CATEGORY: String = "dialog.label.category"
    const val DIALOG_LABEL_WALLET: String = "dialog.label.wallet"
    const val DIALOG_LABEL_TYPE: String = "dialog.label.type"
    const val DIALOG_LABEL_STATUS: String = "dialog.label.status"
    const val DIALOG_LABEL_VALUE: String = "dialog.label.value"
    const val DIALOG_LABEL_QUANTITY: String = "dialog.label.quantity"
    const val DIALOG_LABEL_NOTES: String = "dialog.label.notes"
    const val DIALOG_LABEL_ARCHIVED: String = "dialog.label.archived"
    const val DIALOG_LABEL_INSTALLMENTS: String = "dialog.label.installments"
    const val DIALOG_LABEL_FREQUENCY: String = "dialog.label.frequency"
    const val DIALOG_LABEL_START_DATE: String = "dialog.label.startDate"
    const val DIALOG_LABEL_END_DATE: String = "dialog.label.endDate"
    const val DIALOG_LABEL_DUE_DATE: String = "dialog.label.dueDate"
    const val DIALOG_LABEL_PAYMENT_DATE: String = "dialog.label.paymentDate"

    // Credit Card Dialog Messages
    const val CREDITCARD_DIALOG_EMPTY_FIELDS_TITLE: String = "creditcard.dialog.emptyFields.title"
    const val CREDITCARD_DIALOG_EMPTY_FIELDS_MESSAGE: String = "creditcard.dialog.emptyFields.message"
    const val CREDITCARD_DIALOG_CREATED_TITLE: String = "creditcard.dialog.created.title"
    const val CREDITCARD_DIALOG_CREATED_MESSAGE: String = "creditcard.dialog.created.message"
    const val CREDITCARD_DIALOG_UPDATED_TITLE: String = "creditcard.dialog.updated.title"
    const val CREDITCARD_DIALOG_UPDATED_MESSAGE: String = "creditcard.dialog.updated.message"
    const val CREDITCARD_DIALOG_INVALID_LIMIT_TITLE: String = "creditcard.dialog.invalidLimit.title"
    const val CREDITCARD_DIALOG_INVALID_LIMIT_MESSAGE: String = "creditcard.dialog.invalidLimit.message"
    const val CREDITCARD_DIALOG_ERROR_CREATING_TITLE: String = "creditcard.dialog.errorCreating.title"
    const val CREDITCARD_DIALOG_NO_CHANGES_TITLE: String = "creditcard.dialog.noChanges.title"
    const val CREDITCARD_DIALOG_NO_CHANGES_MESSAGE: String = "creditcard.dialog.noChanges.message"
    const val CREDITCARD_DIALOG_DEBT_CREATED_TITLE: String = "creditcard.dialog.debtCreated.title"
    const val CREDITCARD_DIALOG_DEBT_CREATED_MESSAGE: String = "creditcard.dialog.debtCreated.message"
    const val CREDITCARD_DIALOG_INVALID_VALUE_TITLE: String = "creditcard.dialog.invalidValue.title"
    const val CREDITCARD_DIALOG_INVALID_VALUE_MESSAGE: String = "creditcard.dialog.invalidValue.message"
    const val CREDITCARD_DIALOG_ERROR_CREATING_DEBT_TITLE: String = "creditcard.dialog.errorCreatingDebt.title"
    const val CREDITCARD_DIALOG_TRANSACTION_UPDATED_TITLE: String = "creditcard.dialog.transactionUpdated.title"
    const val CREDITCARD_DIALOG_TRANSACTION_UPDATED_MESSAGE: String = "creditcard.dialog.transactionUpdated.message"
    const val CREDITCARD_DIALOG_NO_CHANGES_DEBT_TITLE: String = "creditcard.dialog.noChangesDebt.title"
    const val CREDITCARD_DIALOG_NO_CHANGES_DEBT_MESSAGE: String = "creditcard.dialog.noChangesDebt.message"
    const val CREDITCARD_DIALOG_CREDIT_CREATED_TITLE: String = "creditcard.dialog.creditCreated.title"
    const val CREDITCARD_DIALOG_CREDIT_CREATED_MESSAGE: String = "creditcard.dialog.creditCreated.message"
    const val CREDITCARD_DIALOG_INVALID_CREDIT_VALUE_TITLE: String = "creditcard.dialog.invalidCreditValue.title"
    const val CREDITCARD_DIALOG_INVALID_CREDIT_VALUE_MESSAGE: String =
        "creditcard.dialog.invalidCreditValue.message"
    const val CREDITCARD_DIALOG_NO_SELECTION_TITLE: String = "creditcard.dialog.noSelection.title"
    const val CREDITCARD_DIALOG_NO_SELECTION_UNARCHIVE: String = "creditcard.dialog.noSelection.unarchive"
    const val CREDITCARD_DIALOG_NO_SELECTION_DELETE: String = "creditcard.dialog.noSelection.delete"
    const val CREDITCARD_DIALOG_UNARCHIVE_TITLE: String = "creditcard.dialog.unarchive.title"
    const val CREDITCARD_DIALOG_UNARCHIVE_MESSAGE: String = "creditcard.dialog.unarchive.message"
    const val CREDITCARD_DIALOG_UNARCHIVED_TITLE: String = "creditcard.dialog.unarchived.title"
    const val CREDITCARD_DIALOG_UNARCHIVED_MESSAGE: String = "creditcard.dialog.unarchived.message"
    const val CREDITCARD_DIALOG_ERROR_UNARCHIVING_TITLE: String = "creditcard.dialog.errorUnarchiving.title"
    const val CREDITCARD_DIALOG_HAS_DEBTS_TITLE: String = "creditcard.dialog.hasDebts.title"
    const val CREDITCARD_DIALOG_HAS_DEBTS_MESSAGE: String = "creditcard.dialog.hasDebts.message"
    const val CREDITCARD_DIALOG_DELETE_TITLE: String = "creditcard.dialog.delete.title"
    const val CREDITCARD_DIALOG_DELETE_MESSAGE: String = "creditcard.dialog.delete.message"
    const val CREDITCARD_DIALOG_DELETED_TITLE: String = "creditcard.dialog.deleted.title"
    const val CREDITCARD_DIALOG_DELETED_MESSAGE: String = "creditcard.dialog.deleted.message"
    const val CREDITCARD_DIALOG_ERROR_DELETING_TITLE: String = "creditcard.dialog.errorDeleting.title"
    const val CREDITCARD_DIALOG_WALLET_NOT_SELECTED_TITLE: String = "creditcard.dialog.walletNotSelected.title"
    const val CREDITCARD_DIALOG_WALLET_NOT_SELECTED_MESSAGE: String = "creditcard.dialog.walletNotSelected.message"
    const val CREDITCARD_DIALOG_INVOICE_ALREADY_PAID_TITLE: String = "creditcard.dialog.invoiceAlreadyPaid.title"
    const val CREDITCARD_DIALOG_INVOICE_ALREADY_PAID_MESSAGE: String =
        "creditcard.dialog.invoiceAlreadyPaid.message"
    const val CREDITCARD_DIALOG_INVOICE_PAID_TITLE: String = "creditcard.dialog.invoicePaid.title"
    const val CREDITCARD_DIALOG_INVOICE_PAID_MESSAGE: String = "creditcard.dialog.invoicePaid.message"
    const val CREDITCARD_DIALOG_PARTIAL_INVOICE_PAID_TITLE: String = "creditcard.dialog.partialInvoicePaid.title"
    const val CREDITCARD_DIALOG_PARTIAL_INVOICE_PAID_MESSAGE: String = "creditcard.dialog.partialInvoicePaid.message"
    const val CREDITCARD_DIALOG_ERROR_PAYING_INVOICE_TITLE: String = "creditcard.dialog.errorPayingInvoice.title"

    // Credit Card Table Columns
    const val CREDITCARD_TABLE_ID: String = "creditcard.table.id"
    const val CREDITCARD_TABLE_CREDIT_CARD: String = "creditcard.table.creditCard"
    const val CREDITCARD_TABLE_OPERATOR: String = "creditcard.table.operator"
    const val CREDITCARD_TABLE_ASSOCIATED_DEBTS: String = "creditcard.table.associatedDebts"
    const val CREDITCARD_TABLE_DESCRIPTION: String = "creditcard.table.description"
    const val CREDITCARD_TABLE_AMOUNT: String = "creditcard.table.amount"
    const val CREDITCARD_TABLE_TYPE: String = "creditcard.table.type"
    const val CREDITCARD_TABLE_DATE: String = "creditcard.table.date"

    // Credit Card Debt Management Messages
    const val CREDITCARD_DEBT_INVALID_INSTALLMENTS: String = "creditcard.debt.invalidInstallments"
    const val CREDITCARD_DEBT_REPEAT_MONTHS: String = "creditcard.debt.repeatMonths"
    const val CREDITCARD_DEBT_REPEAT_MONTHS_UNEVEN: String = "creditcard.debt.repeatMonthsUneven"
    const val CREDITCARD_DEBT_INVALID_VALUE: String = "creditcard.debt.invalidValue"

    // Credit Card Credits Dialog
    const val CREDITCARD_CREDITS_ADD_TITLE: String = "creditcard.credits.addTitle"

    // Credit Card FXML Labels
    const val CREDITCARD_LABEL_CREDIT_CARD: String = "creditcard.label.creditCard"
    const val CREDITCARD_LABEL_LIMIT: String = "creditcard.label.limit"
    const val CREDITCARD_LABEL_LIMIT_AVAILABLE: String = "creditcard.label.limitAvailable"
    const val CREDITCARD_LABEL_LIMIT_AVAILABLE_AFTER_DEBT: String = "creditcard.label.limitAvailableAfterDebt"
    const val CREDITCARD_LABEL_TOTAL: String = "creditcard.label.total"
    const val CREDITCARD_LABEL_INSTALLMENTS: String = "creditcard.label.installments"
    const val CREDITCARD_LABEL_INVOICE: String = "creditcard.label.invoice"
    const val CREDITCARD_LABEL_CREDIT_CARD_NAME: String = "creditcard.label.creditCardName"
    const val CREDITCARD_LABEL_LAST_FOUR_DIGITS: String = "creditcard.label.lastFourDigits"
    const val CREDITCARD_LABEL_OPERATOR: String = "creditcard.label.operator"
    const val CREDITCARD_LABEL_DEFAULT_BILLING_WALLET: String = "creditcard.label.defaultBillingWallet"
    const val CREDITCARD_LABEL_CLOSING_DAY: String = "creditcard.label.closingDay"
    const val CREDITCARD_LABEL_DUE_DAY: String = "creditcard.label.dueDay"
    const val CREDITCARD_LABEL_CURRENT_BALANCE: String = "creditcard.label.currentBalance"
    const val CREDITCARD_LABEL_BALANCE_AFTER_PAYMENT: String = "creditcard.label.balanceAfterPayment"
    const val CREDITCARD_LABEL_INVOICE_DUE: String = "creditcard.label.invoiceDue"
    const val CREDITCARD_LABEL_INVOICE_MONTH: String = "creditcard.label.invoiceMonth"
    const val CREDITCARD_LABEL_AVAILABLE_REBATE: String = "creditcard.label.availableRebate"
    const val CREDITCARD_LABEL_USE_REBATE: String = "creditcard.label.useRebate"
    const val CREDITCARD_LABEL_TOTAL_TO_PAY: String = "creditcard.label.totalToPay"
    const val CREDITCARD_LABEL_ALREADY_PAID: String = "creditcard.label.alreadyPaid"
    const val CREDITCARD_LABEL_PARTIAL_PAYMENT: String = "creditcard.label.partialPayment"
    const val CREDITCARD_LABEL_PARTIAL_AMOUNT: String = "creditcard.label.partialAmount"
    const val CREDITCARD_LABEL_SELECT_CREDIT_CARD: String = "creditcard.label.selectCreditCard"
    const val CREDITCARD_LABEL_SELECT_CREDIT_CARD_CREDIT: String = "creditcard.label.selectCreditCardCredit"
    const val CREDITCARD_LABEL_PROJECTED_AMOUNT: String = "creditcard.label.projectedAmount"
    const val CREDITCARD_PROMPT_TEXT_SEARCH_ID_OR_DESCRIPTION: String =
        "creditcard.promptText.searchIdOrDescription"

    // Financial Planning Dialog Messages
    const val FINANCIALPLANNING_DIALOG_EMPTY_FIELDS_TITLE: String = "financialplanning.dialog.emptyFields.title"
    const val FINANCIALPLANNING_DIALOG_EMPTY_FIELDS_MESSAGE: String = "financialplanning.dialog.emptyFields.message"
    const val FINANCIALPLANNING_DIALOG_PLAN_CREATED_TITLE: String = "financialplanning.dialog.planCreated.title"
    const val FINANCIALPLANNING_DIALOG_PLAN_CREATED_MESSAGE: String = "financialplanning.dialog.planCreated.message"
    const val FINANCIALPLANNING_DIALOG_PLAN_UPDATED_TITLE: String = "financialplanning.dialog.planUpdated.title"
    const val FINANCIALPLANNING_DIALOG_PLAN_UPDATED_MESSAGE: String = "financialplanning.dialog.planUpdated.message"
    const val FINANCIALPLANNING_DIALOG_INVALID_BASE_INCOME_TITLE: String =
        "financialplanning.dialog.invalidBaseIncome.title"
    const val FINANCIALPLANNING_DIALOG_INVALID_BASE_INCOME_MESSAGE: String =
        "financialplanning.dialog.invalidBaseIncome.message"
    const val FINANCIALPLANNING_DIALOG_ERROR_CREATING_PLAN_TITLE: String =
        "financialplanning.dialog.errorCreatingPlan.title"
    const val FINANCIALPLANNING_DIALOG_ERROR_UPDATING_PLAN_TITLE: String =
        "financialplanning.dialog.errorUpdatingPlan.title"
    const val FINANCIALPLANNING_DIALOG_NO_CHANGES_TITLE: String = "financialplanning.dialog.noChanges.title"
    const val FINANCIALPLANNING_DIALOG_NO_CHANGES_MESSAGE: String = "financialplanning.dialog.noChanges.message"
    const val FINANCIALPLANNING_DIALOG_REQUIRED_FIELDS_TITLE: String =
        "financialplanning.dialog.requiredFields.title"
    const val FINANCIALPLANNING_DIALOG_REQUIRED_FIELDS_MESSAGE: String =
        "financialplanning.dialog.requiredFields.message"
    const val FINANCIALPLANNING_DIALOG_INVALID_INPUT_TITLE: String = "financialplanning.dialog.invalidInput.title"
    const val FINANCIALPLANNING_DIALOG_INVALID_INPUT_MESSAGE: String =
        "financialplanning.dialog.invalidInput.message"
    const val FINANCIALPLANNING_DIALOG_INSUFFICIENT_GROUPS_TITLE: String =
        "financialplanning.dialog.insufficientGroups.title"
    const val FINANCIALPLANNING_DIALOG_INSUFFICIENT_GROUPS_MESSAGE: String =
        "financialplanning.dialog.insufficientGroups.message"
    const val FINANCIALPLANNING_DIALOG_INVALID_PERCENTAGES_TITLE: String =
        "financialplanning.dialog.invalidPercentages.title"
    const val FINANCIALPLANNING_DIALOG_INVALID_PERCENTAGES_MESSAGE: String =
        "financialplanning.dialog.invalidPercentages.message"
    const val FINANCIALPLANNING_DIALOG_EMPTY_GROUPS_TITLE: String = "financialplanning.dialog.emptyGroups.title"
    const val FINANCIALPLANNING_DIALOG_EMPTY_GROUPS_MESSAGE: String = "financialplanning.dialog.emptyGroups.message"
    const val FINANCIALPLANNING_DIALOG_ADD_BUDGET_GROUP_TITLE: String =
        "financialplanning.dialog.addBudgetGroup.title"
    const val FINANCIALPLANNING_DIALOG_EDIT_BUDGET_GROUP_TITLE: String =
        "financialplanning.dialog.editBudgetGroup.title"

    // Financial Planning FXML Labels
    const val FINANCIALPLANNING_LABEL_GROUP_NAME: String = "financialplanning.label.groupName"
    const val FINANCIALPLANNING_LABEL_TARGET_PERCENTAGE: String = "financialplanning.label.targetPercentage"
    const val FINANCIALPLANNING_LABEL_ASSOCIATED_CATEGORIES: String = "financialplanning.label.associatedCategories"
    const val FINANCIALPLANNING_LABEL_AVAILABLE_CATEGORIES: String = "financialplanning.label.availableCategories"
    const val FINANCIALPLANNING_LABEL_CATEGORIES_IN_GROUP: String = "financialplanning.label.categoriesInGroup"
    const val FINANCIALPLANNING_LABEL_PLAN_NAME: String = "financialplanning.label.planName"
    const val FINANCIALPLANNING_LABEL_BASE_MONTHLY_INCOME: String = "financialplanning.label.baseMonthlyIncome"
    const val FINANCIALPLANNING_LABEL_BUDGET_GROUPS: String = "financialplanning.label.budgetGroups"
    const val FINANCIALPLANNING_LABEL_INFORMATION: String = "financialplanning.label.information"
    const val FINANCIALPLANNING_LABEL_ADD_NEW_GROUP: String = "financialplanning.label.addNewGroup"
    const val FINANCIALPLANNING_LABEL_BUDGET_TEMPLATE: String = "financialplanning.label.budgetTemplate"
    const val FINANCIALPLANNING_PROMPT_TEXT_GROUP_NAME: String = "financialplanning.promptText.groupName"
    const val FINANCIALPLANNING_PROMPT_TEXT_TARGET_PERCENTAGE: String =
        "financialplanning.promptText.targetPercentage"
    const val FINANCIALPLANNING_PROMPT_TEXT_PLAN_NAME: String = "financialplanning.promptText.planName"
    const val FINANCIALPLANNING_LABEL_START_DATE: String = "financialplanning.label.startDate"
    const val FINANCIALPLANNING_LABEL_ACTIVE_PLAN_PERIOD: String = "financialplanning.label.activePlanPeriod"
    const val FINANCIALPLANNING_LABEL_ARCHIVED_PLAN_PERIOD: String = "financialplanning.label.archivedPlanPeriod"

    // Financial Planning Budget Templates
    const val FINANCIALPLANNING_TEMPLATE_50_30_20_NAME: String = "financialplanning.template.50-30-20.name"
    const val FINANCIALPLANNING_TEMPLATE_50_30_20_DESCRIPTION: String =
        "financialplanning.template.50-30-20.description"
    const val FINANCIALPLANNING_TEMPLATE_30_30_40_NAME: String = "financialplanning.template.30-30-40.name"
    const val FINANCIALPLANNING_TEMPLATE_30_30_40_DESCRIPTION: String =
        "financialplanning.template.30-30-40.description"
    const val FINANCIALPLANNING_TEMPLATE_CUSTOM_NAME: String = "financialplanning.template.custom.name"
    const val FINANCIALPLANNING_TEMPLATE_CUSTOM_DESCRIPTION: String =
        "financialplanning.template.custom.description"
    const val FINANCIALPLANNING_TEMPLATE_COPY_PLAN_NAME: String = "financialplanning.template.copy-plan.name"
    const val FINANCIALPLANNING_TEMPLATE_COPY_PLAN_DESCRIPTION: String =
        "financialplanning.template.copy-plan.description"
    const val FINANCIALPLANNING_TEMPLATE_ESSENTIALS: String = "financialplanning.template.essentials"
    const val FINANCIALPLANNING_TEMPLATE_WANTS: String = "financialplanning.template.wants"
    const val FINANCIALPLANNING_TEMPLATE_INVESTMENTS: String = "financialplanning.template.investments"

    // Financial Planning Context Menu
    const val FINANCIALPLANNING_CONTEXT_MENU_EDIT: String = "financialplanning.contextMenu.edit"
    const val FINANCIALPLANNING_CONTEXT_MENU_DELETE: String = "financialplanning.contextMenu.delete"

    // Financial Planning Info Messages
    const val FINANCIALPLANNING_INFO_PERCENTAGE_EXCEEDS: String = "financialplanning.info.percentageExceeds"
    const val FINANCIALPLANNING_INFO_EMPTY_GROUPS: String = "financialplanning.info.emptyGroups"
    const val FINANCIALPLANNING_INFO_PERCENTAGE_BELOW: String = "financialplanning.info.percentageBelow"
    const val FINANCIALPLANNING_INFO_CORRECTLY_CONFIGURED: String = "financialplanning.info.correctlyConfigured"

    // Financial Planning Transaction Type Filter
    const val FINANCIALPLANNING_FILTER_INCOME: String = "financialplanning.filter.income"
    const val FINANCIALPLANNING_FILTER_EXPENSE: String = "financialplanning.filter.expense"
    const val FINANCIALPLANNING_FILTER_BOTH: String = "financialplanning.filter.both"

    // Financial Planning Timeline Chart
    const val PLAN_TIMELINE_TITLE: String = "plan.timeline.title"
    const val PLAN_TIMELINE_X_AXIS: String = "plan.timeline.xAxis"
    const val PLAN_TIMELINE_Y_AXIS: String = "plan.timeline.yAxis"
    const val PLAN_TIMELINE_ACTUAL: String = "plan.timeline.actual"
    const val PLAN_TIMELINE_TARGET: String = "plan.timeline.target"
    const val PLAN_TIMELINE_PCT_OF_TARGET: String = "plan.timeline.pctOfTarget"

    // Goal Dialog Messages
    const val GOAL_DIALOG_EMPTY_FIELDS_TITLE: String = "goal.dialog.emptyFields.title"
    const val GOAL_DIALOG_EMPTY_FIELDS_MESSAGE: String = "goal.dialog.emptyFields.message"
    const val GOAL_DIALOG_STRATEGY_REQUIRED_TITLE: String = "goal.dialog.strategyRequired.title"
    const val GOAL_DIALOG_STRATEGY_REQUIRED_MESSAGE: String = "goal.dialog.strategyRequired.message"
    const val GOAL_DIALOG_GOAL_CREATED_TITLE: String = "goal.dialog.goalCreated.title"
    const val GOAL_DIALOG_GOAL_CREATED_MESSAGE: String = "goal.dialog.goalCreated.message"
    const val GOAL_DIALOG_GOAL_UPDATED_TITLE: String = "goal.dialog.goalUpdated.title"
    const val GOAL_DIALOG_GOAL_UPDATED_MESSAGE: String = "goal.dialog.goalUpdated.message"
    const val GOAL_DIALOG_INVALID_BALANCE_TITLE: String = "goal.dialog.invalidBalance.title"
    const val GOAL_DIALOG_INVALID_BALANCE_MESSAGE: String = "goal.dialog.invalidBalance.message"
    const val GOAL_DIALOG_ERROR_CREATING_GOAL_TITLE: String = "goal.dialog.errorCreatingGoal.title"
    const val GOAL_DIALOG_ERROR_UPDATING_GOAL_TITLE: String = "goal.dialog.errorUpdatingGoal.title"
    const val GOAL_DIALOG_NO_CHANGES_TITLE: String = "goal.dialog.noChanges.title"
    const val GOAL_DIALOG_NO_CHANGES_MESSAGE: String = "goal.dialog.noChanges.message"

    // Goal FXML Labels
    const val GOAL_LABEL_GOAL_NAME: String = "goal.label.goalName"
    const val GOAL_LABEL_INITIAL_BALANCE: String = "goal.label.initialBalance"
    const val GOAL_LABEL_CURRENT_BALANCE: String = "goal.label.currentBalance"
    const val GOAL_LABEL_TARGET_BALANCE: String = "goal.label.targetBalance"
    const val GOAL_LABEL_TARGET_DATE: String = "goal.label.targetDate"
    const val GOAL_LABEL_MOTIVATION: String = "goal.label.motivation"
    const val GOAL_LABEL_MASTER_WALLET: String = "goal.label.masterWallet"
    const val GOAL_LABEL_GOAL_FUNDING_STRATEGY: String = "goal.label.goalFundingStrategy"
    const val GOAL_LABEL_ADDS_TO_MASTER_WALLET: String = "goal.label.addsToMasterWallet"
    const val GOAL_LABEL_ALLOCATES_FROM_MASTER_WALLET: String = "goal.label.allocatesFromMasterWallet"
    const val GOAL_LABEL_COMPLETED: String = "goal.label.completed"

    // Investment Dialog Messages
    const val INVESTMENT_DIALOG_EMPTY_FIELDS_TITLE: String = "investment.dialog.emptyFields.title"
    const val INVESTMENT_DIALOG_EMPTY_FIELDS_MESSAGE: String = "investment.dialog.emptyFields.message"
    const val INVESTMENT_DIALOG_INVALID_FIELDS_TITLE: String = "investment.dialog.invalidFields.title"
    const val INVESTMENT_DIALOG_INVALID_FIELDS_MESSAGE: String = "investment.dialog.invalidFields.message"
    const val INVESTMENT_DIALOG_TICKER_ADDED_TITLE: String = "investment.dialog.tickerAdded.title"
    const val INVESTMENT_DIALOG_TICKER_ADDED_MESSAGE: String = "investment.dialog.tickerAdded.message"
    const val INVESTMENT_DIALOG_TICKER_UPDATED_TITLE: String = "investment.dialog.tickerUpdated.title"
    const val INVESTMENT_DIALOG_TICKER_UPDATED_MESSAGE: String = "investment.dialog.tickerUpdated.message"
    const val INVESTMENT_DIALOG_INVALID_NUMBER_TITLE: String = "investment.dialog.invalidNumber.title"
    const val INVESTMENT_DIALOG_INVALID_NUMBER_MESSAGE: String = "investment.dialog.invalidNumber.message"
    const val INVESTMENT_DIALOG_ERROR_ADDING_TICKER_TITLE: String = "investment.dialog.errorAddingTicker.title"
    const val INVESTMENT_DIALOG_ERROR_UPDATING_TICKER_TITLE: String = "investment.dialog.errorUpdatingTicker.title"
    const val INVESTMENT_DIALOG_PURCHASE_ADDED_TITLE: String = "investment.dialog.purchaseAdded.title"
    const val INVESTMENT_DIALOG_PURCHASE_ADDED_MESSAGE: String = "investment.dialog.purchaseAdded.message"
    const val INVESTMENT_DIALOG_PURCHASE_UPDATED_TITLE: String = "investment.dialog.purchaseUpdated.title"
    const val INVESTMENT_DIALOG_PURCHASE_UPDATED_MESSAGE: String = "investment.dialog.purchaseUpdated.message"
    const val INVESTMENT_DIALOG_PURCHASE_DELETED_TITLE: String = "investment.dialog.purchaseDeleted.title"
    const val INVESTMENT_DIALOG_PURCHASE_DELETED_MESSAGE: String = "investment.dialog.purchaseDeleted.message"
    const val INVESTMENT_DIALOG_ERROR_BUYING_TICKER_TITLE: String = "investment.dialog.errorBuyingTicker.title"
    const val INVESTMENT_DIALOG_ERROR_UPDATING_PURCHASE_TITLE: String =
        "investment.dialog.errorUpdatingPurchase.title"
    const val INVESTMENT_DIALOG_SALE_ADDED_TITLE: String = "investment.dialog.saleAdded.title"
    const val INVESTMENT_DIALOG_SALE_ADDED_MESSAGE: String = "investment.dialog.saleAdded.message"
    const val INVESTMENT_DIALOG_SALE_UPDATED_TITLE: String = "investment.dialog.saleUpdated.title"
    const val INVESTMENT_DIALOG_SALE_UPDATED_MESSAGE: String = "investment.dialog.saleUpdated.message"
    const val INVESTMENT_DIALOG_SALE_DELETED_TITLE: String = "investment.dialog.saleDeleted.title"
    const val INVESTMENT_DIALOG_SALE_DELETED_MESSAGE: String = "investment.dialog.saleDeleted.message"
    const val INVESTMENT_DIALOG_ERROR_SELLING_TICKER_TITLE: String = "investment.dialog.errorSellingTicker.title"
    const val INVESTMENT_DIALOG_ERROR_UPDATING_SALE_TITLE: String = "investment.dialog.errorUpdatingSale.title"
    const val INVESTMENT_DIALOG_DIVIDEND_CREATED_TITLE: String = "investment.dialog.dividendCreated.title"
    const val INVESTMENT_DIALOG_DIVIDEND_CREATED_MESSAGE: String = "investment.dialog.dividendCreated.message"
    const val INVESTMENT_DIALOG_DIVIDEND_UPDATED_TITLE: String = "investment.dialog.dividendUpdated.title"
    const val INVESTMENT_DIALOG_DIVIDEND_UPDATED_MESSAGE: String = "investment.dialog.dividendUpdated.message"
    const val INVESTMENT_DIALOG_DIVIDEND_DELETED_TITLE: String = "investment.dialog.dividendDeleted.title"
    const val INVESTMENT_DIALOG_DIVIDEND_DELETED_MESSAGE: String = "investment.dialog.dividendDeleted.message"
    const val INVESTMENT_DIALOG_INVALID_DIVIDEND_VALUE_TITLE: String =
        "investment.dialog.invalidDividendValue.title"
    const val INVESTMENT_DIALOG_INVALID_DIVIDEND_VALUE_MESSAGE: String =
        "investment.dialog.invalidDividendValue.message"
    const val INVESTMENT_DIALOG_ERROR_CREATING_DIVIDEND_TITLE: String =
        "investment.dialog.errorCreatingDividend.title"
    const val INVESTMENT_DIALOG_ERROR_UPDATING_DIVIDEND_TITLE: String =
        "investment.dialog.errorUpdatingDividend.title"
    const val INVESTMENT_DIALOG_EXCHANGE_CREATED_TITLE: String = "investment.dialog.exchangeCreated.title"
    const val INVESTMENT_DIALOG_EXCHANGE_CREATED_MESSAGE: String = "investment.dialog.exchangeCreated.message"
    const val INVESTMENT_DIALOG_EXCHANGE_UPDATED_TITLE: String = "investment.dialog.exchangeUpdated.title"
    const val INVESTMENT_DIALOG_EXCHANGE_UPDATED_MESSAGE: String = "investment.dialog.exchangeUpdated.message"
    const val INVESTMENT_DIALOG_EXCHANGE_DELETED_TITLE: String = "investment.dialog.exchangeDeleted.title"
    const val INVESTMENT_DIALOG_EXCHANGE_DELETED_MESSAGE: String = "investment.dialog.exchangeDeleted.message"
    const val INVESTMENT_DIALOG_INVALID_EXCHANGE_QUANTITY_TITLE: String =
        "investment.dialog.invalidExchangeQuantity.title"
    const val INVESTMENT_DIALOG_INVALID_EXCHANGE_QUANTITY_MESSAGE: String =
        "investment.dialog.invalidExchangeQuantity.message"
    const val INVESTMENT_DIALOG_ERROR_CREATING_EXCHANGE_TITLE: String =
        "investment.dialog.errorCreatingExchange.title"
    const val INVESTMENT_DIALOG_ERROR_UPDATING_EXCHANGE_TITLE: String =
        "investment.dialog.errorUpdatingExchange.title"
    const val INVESTMENT_DIALOG_NO_CHANGES_TITLE: String = "investment.dialog.noChanges.title"
    const val INVESTMENT_DIALOG_NO_CHANGES_PURCHASE_MESSAGE: String = "investment.dialog.noChangesPurchase.message"
    const val INVESTMENT_DIALOG_NO_CHANGES_SALE_MESSAGE: String = "investment.dialog.noChangesSale.message"
    const val INVESTMENT_DIALOG_NO_CHANGES_DIVIDEND_MESSAGE: String = "investment.dialog.noChangesDividend.message"
    const val INVESTMENT_DIALOG_NO_CHANGES_EXCHANGE_MESSAGE: String = "investment.dialog.noChangesExchange.message"
    const val INVESTMENT_DIALOG_NO_PURCHASE_SELECTED_TITLE: String = "investment.dialog.noPurchaseSelected.title"
    const val INVESTMENT_DIALOG_NO_PURCHASE_SELECTED_MESSAGE: String =
        "investment.dialog.noPurchaseSelected.message"
    const val INVESTMENT_DIALOG_NO_PURCHASE_SELECTED_DELETE_MESSAGE: String =
        "investment.dialog.noPurchaseSelectedDelete.message"
    const val INVESTMENT_DIALOG_NO_SALE_SELECTED_TITLE: String = "investment.dialog.noSaleSelected.title"
    const val INVESTMENT_DIALOG_NO_SALE_SELECTED_MESSAGE: String = "investment.dialog.noSaleSelected.message"
    const val INVESTMENT_DIALOG_NO_SALE_SELECTED_DELETE_MESSAGE: String =
        "investment.dialog.noSaleSelectedDelete.message"
    const val INVESTMENT_DIALOG_NO_DIVIDEND_SELECTED_TITLE: String = "investment.dialog.noDividendSelected.title"
    const val INVESTMENT_DIALOG_NO_DIVIDEND_SELECTED_MESSAGE: String =
        "investment.dialog.noDividendSelected.message"

    // Bond Dialog Messages
    const val BOND_DIALOG_EMPTY_FIELDS_TITLE: String = "bond.dialog.emptyFields.title"
    const val BOND_DIALOG_EMPTY_FIELDS_MESSAGE: String = "bond.dialog.emptyFields.message"
    const val BOND_DIALOG_ADDED_TITLE: String = "bond.dialog.added.title"
    const val BOND_DIALOG_ADDED_MESSAGE: String = "bond.dialog.added.message"
    const val BOND_DIALOG_INVALID_NUMBER_TITLE: String = "bond.dialog.invalidNumber.title"
    const val BOND_DIALOG_INVALID_NUMBER_MESSAGE: String = "bond.dialog.invalidNumber.message"
    const val BOND_DIALOG_ALREADY_EXISTS_TITLE: String = "bond.dialog.alreadyExists.title"
    const val BOND_DIALOG_ALREADY_EXISTS_MESSAGE: String = "bond.dialog.alreadyExists.message"
    const val BOND_DIALOG_UPDATED_TITLE: String = "bond.dialog.updated.title"
    const val BOND_DIALOG_UPDATED_MESSAGE: String = "bond.dialog.updated.message"
    const val BOND_DIALOG_NO_CHANGES_MESSAGE: String = "bond.dialog.noChanges.message"
    const val BOND_DIALOG_ERROR_UPDATING_TITLE: String = "bond.dialog.errorUpdating.title"
    const val BOND_DIALOG_NO_BOND_SELECTED_TITLE: String = "bond.dialog.noBondSelected.title"
    const val BOND_DIALOG_NO_BOND_SELECTED_UNARCHIVE: String = "bond.dialog.noBondSelected.unarchive"
    const val BOND_DIALOG_NO_BOND_SELECTED_DELETE: String = "bond.dialog.noBondSelected.delete"
    const val BOND_DIALOG_CONFIRM_UNARCHIVE_TITLE: String = "bond.dialog.confirmUnarchive.title"
    const val BOND_DIALOG_CONFIRM_UNARCHIVE_MESSAGE: String = "bond.dialog.confirmUnarchive.message"
    const val BOND_DIALOG_BOND_UNARCHIVED_TITLE: String = "bond.dialog.bondUnarchived.title"
    const val BOND_DIALOG_BOND_UNARCHIVED_MESSAGE: String = "bond.dialog.bondUnarchived.message"
    const val BOND_DIALOG_ERROR_UNARCHIVING_TITLE: String = "bond.dialog.errorUnarchiving.title"
    const val BOND_DIALOG_CONFIRM_DELETE_TITLE: String = "bond.dialog.confirmDelete.title"
    const val BOND_DIALOG_CONFIRM_DELETE_MESSAGE: String = "bond.dialog.confirmDelete.message"
    const val BOND_DIALOG_BOND_DELETED_TITLE: String = "bond.dialog.bondDeleted.title"
    const val BOND_DIALOG_BOND_DELETED_MESSAGE: String = "bond.dialog.bondDeleted.message"
    const val BOND_DIALOG_ERROR_DELETING_TITLE: String = "bond.dialog.errorDeleting.title"
    const val BOND_DIALOG_HAS_OPERATIONS_TITLE: String = "bond.dialog.hasOperations.title"
    const val BOND_DIALOG_HAS_OPERATIONS_MESSAGE: String = "bond.dialog.hasOperations.message"
    const val BOND_LABEL_ARCHIVED: String = "bond.label.archived"
    const val BOND_LABEL_SELECT_BOND: String = "bond.label.selectBond"
    const val BOND_PROMPT_TEXT_SEARCH_ID_OR_DESCRIPTION: String = "bond.promptText.searchIdOrDescription"

    // Bond Operation Edit/Delete
    const val BOND_DIALOG_NO_OPERATION_SELECTED_TITLE: String = "bond.dialog.noOperationSelected.title"
    const val BOND_DIALOG_NO_OPERATION_SELECTED_EDIT_MESSAGE: String = "bond.dialog.noOperationSelected.edit"
    const val BOND_DIALOG_NO_OPERATION_SELECTED_DELETE_MESSAGE: String = "bond.dialog.noOperationSelected.delete"
    const val BOND_DIALOG_EDIT_PURCHASE_TITLE: String = "bond.dialog.editPurchase.title"
    const val BOND_DIALOG_EDIT_SALE_TITLE: String = "bond.dialog.editSale.title"
    const val BOND_DIALOG_PURCHASE_UPDATED_TITLE: String = "bond.dialog.purchaseUpdated.title"
    const val BOND_DIALOG_PURCHASE_UPDATED_MESSAGE: String = "bond.dialog.purchaseUpdated.message"
    const val BOND_DIALOG_SALE_UPDATED_TITLE: String = "bond.dialog.saleUpdated.title"
    const val BOND_DIALOG_SALE_UPDATED_MESSAGE: String = "bond.dialog.saleUpdated.message"
    const val BOND_DIALOG_NO_CHANGES_TITLE: String = "bond.dialog.noChanges.title"
    const val BOND_DIALOG_NO_CHANGES_PURCHASE_MESSAGE: String = "bond.dialog.noChanges.purchase"
    const val BOND_DIALOG_NO_CHANGES_SALE_MESSAGE: String = "bond.dialog.noChanges.sale"
    const val BOND_DIALOG_ERROR_UPDATING_PURCHASE_TITLE: String = "bond.dialog.errorUpdatingPurchase.title"
    const val BOND_DIALOG_ERROR_UPDATING_SALE_TITLE: String = "bond.dialog.errorUpdatingSale.title"
    const val BOND_DIALOG_CONFIRM_DELETE_OPERATION_TITLE: String = "bond.dialog.confirmDeleteOperation.title"
    const val BOND_DIALOG_CONFIRM_DELETE_OPERATION_MESSAGE: String = "bond.dialog.confirmDeleteOperation.message"
    const val BOND_DIALOG_OPERATION_DELETED_TITLE: String = "bond.dialog.operationDeleted.title"
    const val BOND_DIALOG_OPERATION_DELETED_MESSAGE: String = "bond.dialog.operationDeleted.message"
    const val INVESTMENT_DIALOG_NO_DIVIDEND_SELECTED_DELETE_MESSAGE: String =
        "investment.dialog.noDividendSelectedDelete.message"
    const val INVESTMENT_DIALOG_NO_EXCHANGE_SELECTED_TITLE: String = "investment.dialog.noExchangeSelected.title"
    const val INVESTMENT_DIALOG_NO_EXCHANGE_SELECTED_MESSAGE: String =
        "investment.dialog.noExchangeSelected.message"
    const val INVESTMENT_DIALOG_NO_EXCHANGE_SELECTED_DELETE_MESSAGE: String =
        "investment.dialog.noExchangeSelectedDelete.message"
    const val INVESTMENT_DIALOG_CONFIRM_DELETE_PURCHASE_TITLE: String =
        "investment.dialog.confirmDeletePurchase.title"
    const val INVESTMENT_DIALOG_CONFIRM_DELETE_SALE_TITLE: String = "investment.dialog.confirmDeleteSale.title"
    const val INVESTMENT_DIALOG_CONFIRM_DELETE_DIVIDEND_TITLE: String =
        "investment.dialog.confirmDeleteDividend.title"
    const val INVESTMENT_DIALOG_CONFIRM_DELETE_EXCHANGE_TITLE: String =
        "investment.dialog.confirmDeleteExchange.title"
    const val INVESTMENT_DIALOG_NO_TICKER_SELECTED_TITLE: String = "investment.dialog.noTickerSelected.title"
    const val INVESTMENT_DIALOG_NO_TICKER_SELECTED_UNARCHIVE: String =
        "investment.dialog.noTickerSelected.unarchive"
    const val INVESTMENT_DIALOG_NO_TICKER_SELECTED_DELETE: String = "investment.dialog.noTickerSelected.delete"
    const val INVESTMENT_DIALOG_CONFIRM_UNARCHIVE_TICKER_TITLE: String =
        "investment.dialog.confirmUnarchiveTicker.title"
    const val INVESTMENT_DIALOG_CONFIRM_UNARCHIVE_TICKER_MESSAGE: String =
        "investment.dialog.confirmUnarchiveTicker.message"
    const val INVESTMENT_DIALOG_TICKER_UNARCHIVED_TITLE: String = "investment.dialog.tickerUnarchived.title"
    const val INVESTMENT_DIALOG_TICKER_UNARCHIVED_MESSAGE: String = "investment.dialog.tickerUnarchived.message"
    const val INVESTMENT_DIALOG_ERROR_UNARCHIVING_TICKER_TITLE: String =
        "investment.dialog.errorUnarchivingTicker.title"
    const val INVESTMENT_DIALOG_CONFIRM_DELETE_TICKER_TITLE: String = "investment.dialog.confirmDeleteTicker.title"
    const val INVESTMENT_DIALOG_CONFIRM_DELETE_TICKER_MESSAGE: String =
        "investment.dialog.confirmDeleteTicker.message"
    const val INVESTMENT_DIALOG_TICKER_DELETED_TITLE: String = "investment.dialog.tickerDeleted.title"
    const val INVESTMENT_DIALOG_TICKER_DELETED_MESSAGE: String = "investment.dialog.tickerDeleted.message"
    const val INVESTMENT_DIALOG_ERROR_DELETING_TICKER_TITLE: String = "investment.dialog.errorDeletingTicker.title"
    const val INVESTMENT_DIALOG_TICKER_HAS_TRANSACTIONS_TITLE: String =
        "investment.dialog.tickerHasTransactions.title"
    const val INVESTMENT_DIALOG_TICKER_HAS_TRANSACTIONS_MESSAGE: String =
        "investment.dialog.tickerHasTransactions.message"

    // Investment FXML Labels
    const val INVESTMENT_BUTTON_YAHOO_LOOKUP_TOOLTIP: String = "investment.button.yahooLookup.tooltip"
    const val INVESTMENT_LABEL_NAME: String = "investment.label.name"
    const val INVESTMENT_LABEL_SYMBOL: String = "investment.label.symbol"
    const val INVESTMENT_LABEL_TYPE: String = "investment.label.type"
    const val INVESTMENT_LABEL_CURRENT_PRICE: String = "investment.label.currentPrice"
    const val INVESTMENT_LABEL_QUANTITY_IN_PORTFOLIO: String = "investment.label.quantityInPortfolio"
    const val INVESTMENT_LABEL_AVG_UNIT_PRICE: String = "investment.label.avgUnitPrice"
    const val INVESTMENT_LABEL_TICKER: String = "investment.label.ticker"
    const val INVESTMENT_LABEL_CURRENT_BALANCE: String = "investment.label.currentBalance"
    const val INVESTMENT_LABEL_BALANCE_AFTER_DIVIDEND: String = "investment.label.balanceAfterDividend"
    const val INVESTMENT_LABEL_BALANCE_AFTER_SALE: String = "investment.label.balanceAfterSale"
    const val INVESTMENT_LABEL_BALANCE_AFTER_PURCHASE: String = "investment.label.balanceAfterPurchase"
    const val INVESTMENT_LABEL_UNIT_PRICE: String = "investment.label.unitPrice"
    const val INVESTMENT_LABEL_QUANTITY: String = "investment.label.quantity"
    const val INVESTMENT_LABEL_TOTAL: String = "investment.label.total"
    const val INVESTMENT_LABEL_CRYPTO_SOLD: String = "investment.label.cryptoSold"
    const val INVESTMENT_LABEL_CRYPTO_RECEIVED: String = "investment.label.cryptoReceived"
    const val INVESTMENT_LABEL_CURRENT_QUANTITY: String = "investment.label.currentQuantity"
    const val INVESTMENT_LABEL_QUANTITY_AFTER_EXCHANGE: String = "investment.label.quantityAfterExchange"
    const val INVESTMENT_LABEL_QUANTITY_SOLD: String = "investment.label.quantitySold"
    const val INVESTMENT_LABEL_QUANTITY_RECEIVED: String = "investment.label.quantityReceived"
    const val INVESTMENT_LABEL_SELECT_TICKER: String = "investment.label.selectTicker"
    const val INVESTMENT_PROMPT_TEXT_SEARCH_ID_OR_DESCRIPTION: String =
        "investment.promptText.searchIdOrDescription"
    const val INVESTMENT_PROMPT_TEXT_SYMBOL: String = "investment.promptText.symbol"

    // Additional Investment Labels and Messages
    const val INVESTMENT_LABEL_CALCULATOR: String = "investment.label.calculator"
    const val INVESTMENT_DIALOG_INVALID_NUMBER_CALCULATION_TITLE: String =
        "investment.dialog.invalidNumberCalculation.title"
    const val INVESTMENT_DIALOG_INVALID_NUMBER_CALCULATION_MESSAGE: String =
        "investment.dialog.invalidNumberCalculation.message"
    const val INVESTMENT_TOOLTIP_CATEGORY_REQUIRED: String = "investment.tooltip.categoryRequired"
    const val INVESTMENT_DIALOG_NO_CHANGES_TICKER_MESSAGE: String = "investment.dialog.noChangesTickerMessage"

    // Table Column Headers
    const val INVESTMENT_TABLE_ID: String = "investment.table.id"
    const val INVESTMENT_TABLE_NAME: String = "investment.table.name"
    const val INVESTMENT_TABLE_SYMBOL: String = "investment.table.symbol"
    const val INVESTMENT_TABLE_TYPE: String = "investment.table.type"
    const val INVESTMENT_TABLE_QUANTITY_OWNED: String = "investment.table.quantityOwned"
    const val INVESTMENT_TABLE_UNIT_PRICE: String = "investment.table.unitPrice"
    const val INVESTMENT_TABLE_TOTAL_VALUE: String = "investment.table.totalValue"
    const val INVESTMENT_TABLE_AVERAGE_UNIT_PRICE: String = "investment.table.averageUnitPrice"
    const val INVESTMENT_TABLE_TICKER: String = "investment.table.ticker"
    const val INVESTMENT_TABLE_DATE: String = "investment.table.date"
    const val INVESTMENT_TABLE_QUANTITY: String = "investment.table.quantity"
    const val INVESTMENT_TABLE_TOTAL_AMOUNT: String = "investment.table.totalAmount"
    const val INVESTMENT_TABLE_WALLET: String = "investment.table.wallet"
    const val INVESTMENT_TABLE_STATUS: String = "investment.table.status"
    const val INVESTMENT_TABLE_DESCRIPTION: String = "investment.table.description"
    const val INVESTMENT_TABLE_CATEGORY: String = "investment.table.category"
    const val INVESTMENT_TABLE_CRYPTO_SOLD: String = "investment.table.cryptoSold"
    const val INVESTMENT_TABLE_CRYPTO_RECEIVED: String = "investment.table.cryptoReceived"
    const val INVESTMENT_TABLE_QUANTITY_SOLD: String = "investment.table.quantitySold"
    const val INVESTMENT_TABLE_QUANTITY_RECEIVED: String = "investment.table.quantityReceived"
    const val INVESTMENT_TABLE_DIVIDEND_VALUE: String = "investment.table.dividendValue"

    // Investment Transaction Dialog Titles
    const val INVESTMENT_DIALOG_EDIT_TICKER_PURCHASE: String = "investment.dialog.editTickerPurchase"
    const val INVESTMENT_DIALOG_EDIT_TICKER_SALE: String = "investment.dialog.editTickerSale"
    const val INVESTMENT_DIALOG_EDIT_DIVIDEND: String = "investment.dialog.editDividend"
    const val INVESTMENT_DIALOG_EDIT_CRYPTO_EXCHANGE: String = "investment.dialog.editCryptoExchange"

    // Investment Delete Message Labels
    const val INVESTMENT_DELETE_DESCRIPTION: String = "investment.delete.description"
    const val INVESTMENT_DELETE_AMOUNT: String = "investment.delete.amount"
    const val INVESTMENT_DELETE_DATE: String = "investment.delete.date"
    const val INVESTMENT_DELETE_STATUS: String = "investment.delete.status"
    const val INVESTMENT_DELETE_WALLET: String = "investment.delete.wallet"
    const val INVESTMENT_DELETE_WALLET_BALANCE: String = "investment.delete.walletBalance"
    const val INVESTMENT_DELETE_WALLET_BALANCE_AFTER_DELETION: String =
        "investment.delete.walletBalanceAfterDeletion"
    const val INVESTMENT_DELETE_SOURCE_CRYPTO: String = "investment.delete.sourceCrypto"
    const val INVESTMENT_DELETE_TARGET_CRYPTO: String = "investment.delete.targetCrypto"
    const val INVESTMENT_DELETE_SOURCE_QUANTITY: String = "investment.delete.sourceQuantity"
    const val INVESTMENT_DELETE_SOURCE_QUANTITY_AFTER_DELETION: String =
        "investment.delete.sourceQuantityAfterDeletion"
    const val INVESTMENT_DELETE_TARGET_QUANTITY: String = "investment.delete.targetQuantity"
    const val INVESTMENT_DELETE_TARGET_QUANTITY_AFTER_DELETION: String =
        "investment.delete.targetQuantityAfterDeletion"

    // Wallet Transaction Labels
    const val WALLETTRANSACTION_TOOLTIP_NEED_CATEGORY: String = "wallettransaction.tooltip.needCategory"
    const val WALLETTRANSACTION_TOOLTIP_NEED_CATEGORY_RECURRING: String =
        "wallettransaction.tooltip.needCategoryRecurring"
    const val WALLETTRANSACTION_LABEL_CALCULATOR: String = "wallettransaction.label.calculator"
    const val WALLETTRANSACTION_SUGGESTION_FROM: String = "wallettransaction.suggestion.from"
    const val WALLETTRANSACTION_SUGGESTION_TO: String = "wallettransaction.suggestion.to"
    const val WALLETTRANSACTION_SUGGESTION_NO_CATEGORY: String = "wallettransaction.suggestion.noCategory"
    const val WALLETTRANSACTION_INFO_STARTS_ON: String = "wallettransaction.info.startsOn"
    const val WALLETTRANSACTION_INFO_ENDS_ON: String = "wallettransaction.info.endsOn"
    const val WALLETTRANSACTION_INFO_FREQUENCY: String = "wallettransaction.info.frequency"
    const val WALLETTRANSACTION_INFO_LAST_TRANSACTION: String = "wallettransaction.info.lastTransaction"

    // Wallet Transaction Dialog Messages
    const val WALLETTRANSACTION_DIALOG_EMPTY_FIELDS_TITLE: String = "wallettransaction.dialog.emptyFields.title"
    const val WALLETTRANSACTION_DIALOG_EMPTY_FIELDS_MESSAGE: String = "wallettransaction.dialog.emptyFields.message"
    const val WALLETTRANSACTION_DIALOG_EXPENSE_CREATED_TITLE: String =
        "wallettransaction.dialog.expenseCreated.title"
    const val WALLETTRANSACTION_DIALOG_EXPENSE_CREATED_MESSAGE: String =
        "wallettransaction.dialog.expenseCreated.message"
    const val WALLETTRANSACTION_DIALOG_INVALID_EXPENSE_VALUE_TITLE: String =
        "wallettransaction.dialog.invalidExpenseValue.title"
    const val WALLETTRANSACTION_DIALOG_INVALID_EXPENSE_VALUE_MESSAGE: String =
        "wallettransaction.dialog.invalidExpenseValue.message"
    const val WALLETTRANSACTION_DIALOG_ERROR_CREATING_EXPENSE_TITLE: String =
        "wallettransaction.dialog.errorCreatingExpense.title"
    const val WALLETTRANSACTION_DIALOG_INCOME_CREATED_TITLE: String = "wallettransaction.dialog.incomeCreated.title"
    const val WALLETTRANSACTION_DIALOG_INCOME_CREATED_MESSAGE: String =
        "wallettransaction.dialog.incomeCreated.message"
    const val WALLETTRANSACTION_DIALOG_INVALID_INCOME_VALUE_TITLE: String =
        "wallettransaction.dialog.invalidIncomeValue.title"
    const val WALLETTRANSACTION_DIALOG_INVALID_INCOME_VALUE_MESSAGE: String =
        "wallettransaction.dialog.invalidIncomeValue.message"
    const val WALLETTRANSACTION_DIALOG_ERROR_CREATING_INCOME_TITLE: String =
        "wallettransaction.dialog.errorCreatingIncome.title"
    const val WALLETTRANSACTION_DIALOG_TRANSFER_CREATED_TITLE: String =
        "wallettransaction.dialog.transferCreated.title"
    const val WALLETTRANSACTION_DIALOG_TRANSFER_CREATED_MESSAGE: String =
        "wallettransaction.dialog.transferCreated.message"
    const val WALLETTRANSACTION_DIALOG_INVALID_TRANSFER_VALUE_TITLE: String =
        "wallettransaction.dialog.invalidTransferValue.title"
    const val WALLETTRANSACTION_DIALOG_INVALID_TRANSFER_VALUE_MESSAGE: String =
        "wallettransaction.dialog.invalidTransferValue.message"
    const val WALLETTRANSACTION_DIALOG_ERROR_CREATING_TRANSFER_TITLE: String =
        "wallettransaction.dialog.errorCreatingTransfer.title"
    const val WALLETTRANSACTION_DIALOG_INVALID_TRANSFER_TITLE: String =
        "wallettransaction.dialog.invalidTransfer.title"
    const val WALLETTRANSACTION_DIALOG_INVALID_TRANSFER_MESSAGE: String =
        "wallettransaction.dialog.invalidTransfer.message"
    const val WALLETTRANSACTION_DIALOG_TRANSACTION_UPDATED_TITLE: String =
        "wallettransaction.dialog.transactionUpdated.title"
    const val WALLETTRANSACTION_DIALOG_TRANSACTION_UPDATED_MESSAGE: String =
        "wallettransaction.dialog.transactionUpdated.message"
    const val WALLETTRANSACTION_DIALOG_TRANSACTION_DELETED_TITLE: String =
        "wallettransaction.dialog.transactionDeleted.title"
    const val WALLETTRANSACTION_DIALOG_TRANSACTION_DELETED_MESSAGE: String =
        "wallettransaction.dialog.transactionDeleted.message"
    const val WALLETTRANSACTION_DIALOG_INVALID_TRANSACTION_VALUE_TITLE: String =
        "wallettransaction.dialog.invalidTransactionValue.title"
    const val WALLETTRANSACTION_DIALOG_INVALID_TRANSACTION_VALUE_MESSAGE: String =
        "wallettransaction.dialog.invalidTransactionValue.message"
    const val WALLETTRANSACTION_DIALOG_ERROR_UPDATING_TRANSACTION_TITLE: String =
        "wallettransaction.dialog.errorUpdatingTransaction.title"
    const val WALLETTRANSACTION_DIALOG_NO_CHANGES_MADE_TITLE: String =
        "wallettransaction.dialog.noChangesMade.title"
    const val WALLETTRANSACTION_DIALOG_NO_CHANGES_MADE_MESSAGE: String =
        "wallettransaction.dialog.noChangesMade.message"
    const val WALLETTRANSACTION_DIALOG_NO_CHANGES_MADE_TRANSFER_MESSAGE: String =
        "wallettransaction.dialog.noChangesMadeTransfer.message"
    const val WALLETTRANSACTION_DIALOG_TRANSFER_UPDATED_TITLE: String =
        "wallettransaction.dialog.transferUpdated.title"
    const val WALLETTRANSACTION_DIALOG_TRANSFER_UPDATED_MESSAGE: String =
        "wallettransaction.dialog.transferUpdated.message"
    const val WALLETTRANSACTION_DIALOG_ERROR_UPDATING_TRANSFER_TITLE: String =
        "wallettransaction.dialog.errorUpdatingTransfer.title"
    const val WALLETTRANSACTION_DIALOG_RECURRING_TRANSACTION_CREATED_TITLE: String =
        "wallettransaction.dialog.recurringTransactionCreated.title"
    const val WALLETTRANSACTION_DIALOG_RECURRING_TRANSACTION_CREATED_MESSAGE: String =
        "wallettransaction.dialog.recurringTransactionCreated.message"
    const val WALLETTRANSACTION_DIALOG_INVALID_RECURRING_VALUE_TITLE: String =
        "wallettransaction.dialog.invalidRecurringValue.title"
    const val WALLETTRANSACTION_DIALOG_INVALID_RECURRING_VALUE_MESSAGE: String =
        "wallettransaction.dialog.invalidRecurringValue.message"
    const val WALLETTRANSACTION_DIALOG_ERROR_CREATING_RECURRING_TITLE: String =
        "wallettransaction.dialog.errorCreatingRecurring.title"
    const val WALLETTRANSACTION_DIALOG_WALLET_CREATED_TITLE: String = "wallettransaction.dialog.walletCreated.title"
    const val WALLETTRANSACTION_DIALOG_WALLET_CREATED_MESSAGE: String =
        "wallettransaction.dialog.walletCreated.message"
    const val WALLETTRANSACTION_DIALOG_INVALID_BALANCE_TITLE: String =
        "wallettransaction.dialog.invalidBalance.title"
    const val WALLETTRANSACTION_DIALOG_INVALID_BALANCE_MESSAGE: String =
        "wallettransaction.dialog.invalidBalance.message"
    const val WALLETTRANSACTION_DIALOG_ERROR_CREATING_WALLET_TITLE: String =
        "wallettransaction.dialog.errorCreatingWallet.title"
    const val WALLETTRANSACTION_DIALOG_ERROR_RENAMING_WALLET_TITLE: String =
        "wallettransaction.dialog.errorRenamingWallet.title"
    const val WALLETTRANSACTION_DIALOG_INVALID_INPUT_TITLE: String = "wallettransaction.dialog.invalidInput.title"
    const val WALLETTRANSACTION_DIALOG_NO_CHANGES_BALANCE_MESSAGE: String =
        "wallettransaction.dialog.noChangesBalance.message"
    const val WALLETTRANSACTION_DIALOG_WALLET_UPDATED_TITLE: String = "wallettransaction.dialog.walletUpdated.title"
    const val WALLETTRANSACTION_DIALOG_WALLET_BALANCE_UPDATED_MESSAGE: String =
        "wallettransaction.dialog.walletBalanceUpdated.message"
    const val WALLETTRANSACTION_DIALOG_ERROR_UPDATING_BALANCE_TITLE: String =
        "wallettransaction.dialog.errorUpdatingBalance.title"
    const val WALLETTRANSACTION_DIALOG_WALLET_TYPE_CHANGED_TITLE: String =
        "wallettransaction.dialog.walletTypeChanged.title"
    const val WALLETTRANSACTION_DIALOG_WALLET_TYPE_CHANGED_MESSAGE: String =
        "wallettransaction.dialog.walletTypeChanged.message"
    const val WALLETTRANSACTION_DIALOG_WALLET_NAME_CHANGED_TITLE: String =
        "wallettransaction.dialog.walletNameChanged.title"
    const val WALLETTRANSACTION_DIALOG_WALLET_NAME_CHANGED_MESSAGE: String =
        "wallettransaction.dialog.walletNameChanged.message"
    const val WALLETTRANSACTION_DIALOG_NO_WALLET_SELECTED_TITLE: String =
        "wallettransaction.dialog.noWalletSelected.title"
    const val WALLETTRANSACTION_DIALOG_NO_WALLET_SELECTED_UNARCHIVE_MESSAGE: String =
        "wallettransaction.dialog.noWalletSelectedUnarchive.message"
    const val WALLETTRANSACTION_DIALOG_NO_WALLET_SELECTED_DELETE_MESSAGE: String =
        "wallettransaction.dialog.noWalletSelectedDelete.message"
    const val WALLETTRANSACTION_DIALOG_UNARCHIVE_WALLET_TITLE: String =
        "wallettransaction.dialog.unarchiveWallet.title"
    const val WALLETTRANSACTION_DIALOG_UNARCHIVE_WALLET_MESSAGE: String =
        "wallettransaction.dialog.unarchiveWallet.message"
    const val WALLETTRANSACTION_DIALOG_WALLET_UNARCHIVED_TITLE: String =
        "wallettransaction.dialog.walletUnarchived.title"
    const val WALLETTRANSACTION_DIALOG_WALLET_UNARCHIVED_MESSAGE: String =
        "wallettransaction.dialog.walletUnarchived.message"
    const val WALLETTRANSACTION_DIALOG_ERROR_UNARCHIVING_WALLET_TITLE: String =
        "wallettransaction.dialog.errorUnarchivingWallet.title"
    const val WALLETTRANSACTION_DIALOG_WALLET_HAS_TRANSACTIONS_TITLE: String =
        "wallettransaction.dialog.walletHasTransactions.title"
    const val WALLETTRANSACTION_DIALOG_WALLET_HAS_TRANSACTIONS_MESSAGE: String =
        "wallettransaction.dialog.walletHasTransactions.message"
    const val WALLETTRANSACTION_DIALOG_REMOVE_WALLET_TITLE: String = "wallettransaction.dialog.removeWallet.title"
    const val WALLETTRANSACTION_DIALOG_REMOVE_WALLET_MESSAGE: String =
        "wallettransaction.dialog.removeWallet.message"
    const val WALLETTRANSACTION_DIALOG_WALLET_DELETED_TITLE: String = "wallettransaction.dialog.walletDeleted.title"
    const val WALLETTRANSACTION_DIALOG_WALLET_DELETED_MESSAGE: String =
        "wallettransaction.dialog.walletDeleted.message"
    const val WALLETTRANSACTION_DIALOG_ERROR_REMOVING_WALLET_TITLE: String =
        "wallettransaction.dialog.errorRemovingWallet.title"
    const val WALLETTRANSACTION_DIALOG_CONFIRM_DELETE: String = "wallettransaction.dialog.confirmDelete"
    const val WALLETTRANSACTION_LABEL_DESCRIPTION: String = "wallettransaction.label.description"
    const val WALLETTRANSACTION_LABEL_AMOUNT: String = "wallettransaction.label.amount"
    const val WALLETTRANSACTION_LABEL_DATE: String = "wallettransaction.label.date"
    const val WALLETTRANSACTION_LABEL_STATUS: String = "wallettransaction.label.status"
    const val WALLETTRANSACTION_LABEL_WALLET: String = "wallettransaction.label.wallet"
    const val WALLETTRANSACTION_LABEL_WALLET_BALANCE: String = "wallettransaction.label.walletBalance"
    const val WALLETTRANSACTION_LABEL_WALLET_BALANCE_AFTER_DELETION: String =
        "wallettransaction.label.walletBalanceAfterDeletion"
    const val WALLETTRANSACTION_DIALOG_NO_TRANSFER_SELECTED_TITLE: String =
        "wallettransaction.dialog.noTransferSelected.title"
    const val WALLETTRANSACTION_DIALOG_NO_TRANSFER_SELECTED_EDIT_MESSAGE: String =
        "wallettransaction.dialog.noTransferSelectedEdit.message"
    const val WALLETTRANSACTION_DIALOG_NO_TRANSFER_SELECTED_DELETE_MESSAGE: String =
        "wallettransaction.dialog.noTransferSelectedDelete.message"
    const val WALLETTRANSACTION_DIALOG_ADD_NEW_TRANSFER_TITLE: String =
        "wallettransaction.dialog.addNewTransfer.title"
    const val WALLETTRANSACTION_DIALOG_EDIT_TRANSFER_TITLE: String = "wallettransaction.dialog.editTransfer.title"
    const val WALLETTRANSACTION_DIALOG_DELETE_TRANSFER_TITLE: String =
        "wallettransaction.dialog.deleteTransfer.title"
    const val WALLETTRANSACTION_DIALOG_DELETE_TRANSFER_MESSAGE: String =
        "wallettransaction.dialog.deleteTransfer.message"
    const val WALLETTRANSACTION_DIALOG_SUCCESS_TITLE: String = "wallettransaction.dialog.success.title"
    const val WALLETTRANSACTION_DIALOG_TRANSFER_DELETED_MESSAGE: String =
        "wallettransaction.dialog.transferDeleted.message"
    const val WALLETTRANSACTION_DIALOG_ERROR_TITLE: String = "wallettransaction.dialog.error.title"
    const val WALLETTRANSACTION_TABLE_ID: String = "wallettransaction.table.id"
    const val WALLETTRANSACTION_TABLE_DATE: String = "wallettransaction.table.date"
    const val WALLETTRANSACTION_TABLE_DESCRIPTION: String = "wallettransaction.table.description"
    const val WALLETTRANSACTION_TABLE_AMOUNT: String = "wallettransaction.table.amount"
    const val WALLETTRANSACTION_TABLE_SENDER: String = "wallettransaction.table.sender"
    const val WALLETTRANSACTION_TABLE_RECEIVER: String = "wallettransaction.table.receiver"
    const val WALLETTRANSACTION_TABLE_CATEGORY: String = "wallettransaction.table.category"
    const val WALLETTRANSACTION_TABLE_WALLET: String = "wallettransaction.table.wallet"
    const val WALLETTRANSACTION_TABLE_TYPE: String = "wallettransaction.table.type"
    const val WALLETTRANSACTION_TABLE_STATUS: String = "wallettransaction.table.status"
    const val WALLETTRANSACTION_TABLE_FREQUENCY: String = "wallettransaction.table.frequency"
    const val WALLETTRANSACTION_TABLE_START_DATE: String = "wallettransaction.table.startDate"
    const val WALLETTRANSACTION_TABLE_END_DATE: String = "wallettransaction.table.endDate"
    const val WALLETTRANSACTION_TABLE_NEXT_DUE_DATE: String = "wallettransaction.table.nextDueDate"
    const val WALLETTRANSACTION_TABLE_EXPECTED_REMAINING_AMOUNT: String =
        "wallettransaction.table.expectedRemainingAmount"
    const val WALLETTRANSACTION_TABLE_INDEFINITE: String = "wallettransaction.table.indefinite"
    const val WALLETTRANSACTION_COMBOBOX_ALL: String = "wallettransaction.combobox.all"
    const val WALLETTRANSACTION_DIALOG_NO_RECURRING_SELECTED_TITLE: String =
        "wallettransaction.dialog.noRecurringSelected.title"
    const val WALLETTRANSACTION_DIALOG_NO_RECURRING_SELECTED_EDIT_MESSAGE: String =
        "wallettransaction.dialog.noRecurringSelectedEdit.message"
    const val WALLETTRANSACTION_DIALOG_NO_RECURRING_SELECTED_DELETE_MESSAGE: String =
        "wallettransaction.dialog.noRecurringSelectedDelete.message"
    const val WALLETTRANSACTION_DIALOG_CREATE_RECURRING_TRANSACTION_TITLE: String =
        "wallettransaction.dialog.createRecurringTransaction.title"
    const val WALLETTRANSACTION_DIALOG_EDIT_RECURRING_TRANSACTION_TITLE: String =
        "wallettransaction.dialog.editRecurringTransaction.title"
    const val WALLETTRANSACTION_DIALOG_REMOVE_RECURRING_TRANSACTION_TITLE: String =
        "wallettransaction.dialog.removeRecurringTransaction.title"
    const val WALLETTRANSACTION_DIALOG_REMOVE_RECURRING_TRANSACTION_MESSAGE: String =
        "wallettransaction.dialog.removeRecurringTransaction.message"
    const val WALLETTRANSACTION_DIALOG_RECURRING_TRANSACTION_UPDATED_TITLE: String =
        "wallettransaction.dialog.recurringTransactionUpdated.title"
    const val WALLETTRANSACTION_DIALOG_RECURRING_TRANSACTION_UPDATED_MESSAGE: String =
        "wallettransaction.dialog.recurringTransactionUpdated.message"
    const val WALLETTRANSACTION_DIALOG_RECURRING_TRANSACTION_DELETED_TITLE: String =
        "wallettransaction.dialog.recurringTransactionDeleted.title"
    const val WALLETTRANSACTION_DIALOG_RECURRING_TRANSACTION_DELETED_MESSAGE: String =
        "wallettransaction.dialog.recurringTransactionDeleted.message"
    const val WALLETTRANSACTION_DIALOG_ERROR_EDITING_RECURRING_TITLE: String =
        "wallettransaction.dialog.errorEditingRecurring.title"
    const val WALLETTRANSACTION_INFO_RECURRING_INACTIVE: String = "wallettransaction.info.recurringInactive"

    // Calendar Event Dialog Messages
    const val CALENDAR_DIALOG_EVENT_CREATED_TITLE: String = "calendar.dialog.eventCreated.title"
    const val CALENDAR_DIALOG_EVENT_CREATED_MESSAGE: String = "calendar.dialog.eventCreated.message"
    const val CALENDAR_DIALOG_ERROR_CREATING_EVENT_TITLE: String = "calendar.dialog.errorCreatingEvent.title"

    // Calendar Event Types
    const val CALENDAR_EVENTTYPE_CREDIT_CARD_STATEMENT_CLOSING: String =
        "calendar.eventtype.creditCardStatementClosing"
    const val CALENDAR_EVENTTYPE_CREDIT_CARD_DUE_DATE: String = "calendar.eventtype.creditCardDueDate"
    const val CALENDAR_EVENTTYPE_DEBT_PAYMENT_DUE_DATE: String = "calendar.eventtype.debtPaymentDueDate"
    const val CALENDAR_EVENTTYPE_INCOME_RECEIPT_DATE: String = "calendar.eventtype.incomeReceiptDate"

    // Category Dialog Messages
    const val CATEGORY_DIALOG_CATEGORY_ADDED_TITLE: String = "category.dialog.categoryAdded.title"
    const val CATEGORY_DIALOG_CATEGORY_ADDED_MESSAGE: String = "category.dialog.categoryAdded.message"
    const val CATEGORY_DIALOG_ERROR_ADDING_CATEGORY_TITLE: String = "category.dialog.errorAddingCategory.title"
    const val CATEGORY_DIALOG_ERROR_UPDATING_CATEGORY_NAME_TITLE: String =
        "category.dialog.errorUpdatingCategoryName.title"
    const val CATEGORY_DIALOG_ERROR_UPDATING_CATEGORY_TITLE: String = "category.dialog.errorUpdatingCategory.title"
    const val CATEGORY_DIALOG_CATEGORY_UPDATED_TITLE: String = "category.dialog.categoryUpdated.title"
    const val CATEGORY_DIALOG_CATEGORY_NAME_AND_ARCHIVED_UPDATED_MESSAGE: String =
        "category.dialog.categoryNameAndArchivedUpdated.message"
    const val CATEGORY_DIALOG_CATEGORY_ARCHIVED_UPDATED_MESSAGE: String =
        "category.dialog.categoryArchivedUpdated.message"
    const val CATEGORY_DIALOG_CATEGORY_UNARCHIVED_UPDATED_MESSAGE: String =
        "category.dialog.categoryUnarchivedUpdated.message"
    const val CATEGORY_DIALOG_CATEGORY_NAME_UPDATED_MESSAGE: String = "category.dialog.categoryNameUpdated.message"
    const val CATEGORY_DIALOG_NO_CATEGORY_SELECTED_TITLE: String = "category.dialog.noCategorySelected.title"
    const val CATEGORY_DIALOG_NO_CATEGORY_SELECTED_EDIT_MESSAGE: String =
        "category.dialog.noCategorySelectedEdit.message"
    const val CATEGORY_DIALOG_NO_CATEGORY_SELECTED_REMOVE_MESSAGE: String =
        "category.dialog.noCategorySelectedRemove.message"
    const val CATEGORY_DIALOG_CATEGORY_HAS_TRANSACTIONS_TITLE: String =
        "category.dialog.categoryHasTransactions.title"
    const val CATEGORY_DIALOG_CATEGORY_HAS_TRANSACTIONS_MESSAGE: String =
        "category.dialog.categoryHasTransactions.message"
    const val CATEGORY_DIALOG_REMOVE_CATEGORY_TITLE: String = "category.dialog.removeCategory.title"
    const val CATEGORY_DIALOG_REMOVE_CATEGORY_MESSAGE: String = "category.dialog.removeCategory.message"
    const val CATEGORY_DIALOG_DELETE_CATEGORY_TITLE: String = "category.dialog.deleteCategory.title"
    const val CATEGORY_DIALOG_DELETE_CATEGORY_MESSAGE: String = "category.dialog.deleteCategory.message"
    const val CATEGORY_DIALOG_ERROR_REMOVING_CATEGORY_TITLE: String = "category.dialog.errorRemovingCategory.title"
    const val CATEGORY_DIALOG_ADD_CATEGORY_TITLE: String = "category.dialog.addCategory.title"
    const val CATEGORY_DIALOG_EDIT_CATEGORY_TITLE: String = "category.dialog.editCategory.title"
    const val CATEGORY_TABLE_CATEGORY: String = "category.table.category"
    const val CATEGORY_TABLE_ARCHIVED: String = "category.table.archived"
    const val CATEGORY_TABLE_ASSOCIATED_TRANSACTIONS: String = "category.table.associatedTransactions"
    const val CATEGORY_TABLE_YES: String = "category.table.yes"
    const val CATEGORY_TABLE_NO: String = "category.table.no"
    const val WALLETTRANSACTION_TABLE_ASSOCIATED_TRANSACTIONS: String =
        "wallettransaction.table.associatedTransactions"
    const val WALLETTRANSACTION_LABEL_TYPE: String = "wallettransaction.label.type"
    const val WALLETTRANSACTION_LABEL_FREQUENCY: String = "wallettransaction.label.frequency"

    // Wishlist
    const val WISHLIST_TITLE: String = "wishlist.title"
    const val WISHLIST_LABEL_TITLE: String = "wishlist.label.title"
    const val WISHLIST_LABEL_ESTIMATED_PRICE: String = "wishlist.label.estimatedPrice"
    const val WISHLIST_LABEL_TARGET_DATE: String = "wishlist.label.targetDate"
    const val WISHLIST_LABEL_CATEGORY: String = "wishlist.label.category"
    const val WISHLIST_LABEL_PRIORITY: String = "wishlist.label.priority"
    const val WISHLIST_LABEL_STATUS: String = "wishlist.label.status"
    const val WISHLIST_LABEL_NOTES: String = "wishlist.label.notes"
    const val WISHLIST_LABEL_LINKS: String = "wishlist.label.links"
    const val WISHLIST_LABEL_LINK_URL: String = "wishlist.label.linkUrl"
    const val WISHLIST_LABEL_LINK_LABEL: String = "wishlist.label.linkLabel"
    const val WISHLIST_DETAILS_LINKS: String = "wishlist.details.links"
    const val WISHLIST_DETAILS_TARGET_DATE: String = "wishlist.details.targetDate"
    const val WISHLIST_DETAILS_NOTES: String = "wishlist.details.notes"
    const val WISHLIST_DETAILS_PURCHASED_DATE: String = "wishlist.details.purchasedDate"
    const val WISHLIST_DETAILS_PAYMENT_METHOD: String = "wishlist.details.paymentMethod"
    const val WISHLIST_DETAILS_TRANSACTION_ID: String = "wishlist.details.transactionId"
    const val WISHLIST_PRIORITY_LOW: String = "wishlist.priority.low"
    const val WISHLIST_PRIORITY_MEDIUM: String = "wishlist.priority.medium"
    const val WISHLIST_PRIORITY_HIGH: String = "wishlist.priority.high"
    const val WISHLIST_STATUS_PENDING: String = "wishlist.status.pending"
    const val WISHLIST_STATUS_PURCHASED: String = "wishlist.status.purchased"
    const val WISHLIST_FILTER_ALL: String = "wishlist.filter.all"
    const val WISHLIST_FILTER_PENDING: String = "wishlist.filter.pending"
    const val WISHLIST_FILTER_PURCHASED: String = "wishlist.filter.purchased"
    const val WISHLIST_FILTER_ALL_CATEGORIES: String = "wishlist.filter.allCategories"
    const val WISHLIST_FILTER_STATUS: String = "wishlist.filter.status"
    const val WISHLIST_FILTER_CATEGORY: String = "wishlist.filter.category"
    const val WISHLIST_SEARCH_PLACEHOLDER: String = "wishlist.search.placeholder"
    const val WISHLIST_ITEMS: String = "wishlist.items"
    const val WISHLIST_TOTAL_ESTIMATED: String = "wishlist.totalEstimated"
    const val WISHLIST_COLUMN_ID: String = "wishlist.column.id"
    const val WISHLIST_COLUMN_TITLE: String = "wishlist.column.title"
    const val WISHLIST_COLUMN_PRICE: String = "wishlist.column.price"
    const val WISHLIST_COLUMN_DATE: String = "wishlist.column.date"
    const val WISHLIST_COLUMN_CATEGORY: String = "wishlist.column.category"
    const val WISHLIST_COLUMN_PRIORITY: String = "wishlist.column.priority"
    const val WISHLIST_COLUMN_STATUS: String = "wishlist.column.status"
    const val WISHLIST_BUTTON_ADD: String = "wishlist.button.add"
    const val WISHLIST_BUTTON_EDIT: String = "wishlist.button.edit"
    const val WISHLIST_BUTTON_DELETE: String = "wishlist.button.delete"
    const val WISHLIST_BUTTON_VIEW_DETAILS: String = "wishlist.button.viewDetails"
    const val WISHLIST_BUTTON_MARK_PURCHASED: String = "wishlist.button.markPurchased"
    const val WISHLIST_BUTTON_MARK_PENDING: String = "wishlist.button.markPending"
    const val WISHLIST_BUTTON_REMOVE_LINK: String = "wishlist.button.removeLink"
    const val WISHLIST_DIALOG_ADD_TITLE: String = "wishlist.dialog.add.title"
    const val WISHLIST_DIALOG_EDIT_TITLE: String = "wishlist.dialog.edit.title"
    const val WISHLIST_DIALOG_EMPTY_FIELDS_TITLE: String = "wishlist.dialog.emptyFields.title"
    const val WISHLIST_DIALOG_EMPTY_FIELDS_MESSAGE: String = "wishlist.dialog.emptyFields.message"
    const val WISHLIST_DIALOG_INVALID_PRICE_TITLE: String = "wishlist.dialog.invalidPrice.title"
    const val WISHLIST_DIALOG_INVALID_PRICE_MESSAGE: String = "wishlist.dialog.invalidPrice.message"
    const val WISHLIST_DIALOG_CREATED_TITLE: String = "wishlist.dialog.created.title"
    const val WISHLIST_DIALOG_CREATED_MESSAGE: String = "wishlist.dialog.created.message"
    const val WISHLIST_DIALOG_UPDATED_TITLE: String = "wishlist.dialog.updated.title"
    const val WISHLIST_DIALOG_UPDATED_MESSAGE: String = "wishlist.dialog.updated.message"
    const val WISHLIST_DIALOG_ERROR_CREATING_TITLE: String = "wishlist.dialog.errorCreating.title"
    const val WISHLIST_DIALOG_ERROR_UPDATING_TITLE: String = "wishlist.dialog.errorUpdating.title"
    const val WISHLIST_NO_ITEM_SELECTED_TITLE: String = "wishlist.noItemSelected.title"
    const val WISHLIST_NO_ITEM_SELECTED_MESSAGE: String = "wishlist.noItemSelected.message"
    const val WISHLIST_DELETE_CONFIRMATION_TITLE: String = "wishlist.deleteConfirmation.title"
    const val WISHLIST_DELETE_CONFIRMATION_MESSAGE: String = "wishlist.deleteConfirmation.message"
    const val WISHLIST_DELETED_TITLE: String = "wishlist.deleted.title"
    const val WISHLIST_DELETED_MESSAGE: String = "wishlist.deleted.message"
    const val WISHLIST_ERROR_DELETING_TITLE: String = "wishlist.errorDeleting.title"
    const val WISHLIST_ALREADY_PURCHASED_TITLE: String = "wishlist.alreadyPurchased.title"
    const val WISHLIST_ALREADY_PURCHASED_MESSAGE: String = "wishlist.alreadyPurchased.message"
    const val WISHLIST_ALREADY_PENDING_TITLE: String = "wishlist.alreadyPending.title"
    const val WISHLIST_ALREADY_PENDING_MESSAGE: String = "wishlist.alreadyPending.message"
    const val WISHLIST_MARK_PENDING_CONFIRMATION_TITLE: String = "wishlist.markPendingConfirmation.title"
    const val WISHLIST_MARK_PENDING_CONFIRMATION_MESSAGE: String = "wishlist.markPendingConfirmation.message"
    const val WISHLIST_MARKED_PENDING_TITLE: String = "wishlist.markedPending.title"
    const val WISHLIST_MARKED_PENDING_MESSAGE: String = "wishlist.markedPending.message"
    const val WISHLIST_ERROR_TITLE: String = "wishlist.error.title"
    const val WISHLIST_DETAILS_TITLE: String = "wishlist.details.title"
    const val WISHLIST_NO_LINKS: String = "wishlist.noLinks"
    const val WISHLIST_COPY_LINK: String = "wishlist.copyLink"
    const val WISHLIST_MARK_AS_PURCHASED_SELECT_PAYMENT_METHOD: String =
        "wishlist.mark_as_purchased.select_payment_method"
    const val WISHLIST_PAYMENT_METHOD_WALLET: String = "wishlist.paymentMethod.wallet"
    const val WISHLIST_PAYMENT_METHOD_CREDIT_CARD: String = "wishlist.paymentMethod.credit_card"
    const val WISHLIST_CHART_CATEGORY_DISTRIBUTION_TITLE: String = "wishlist.chart.categoryDistribution.title"
    const val WISHLIST_CHART_MONTHLY_TIMELINE_TITLE: String = "wishlist.chart.monthlyTimeline.title"

    // FIRE Calculator
    const val GOALS_PLANS_TAB_FIRE: String = "goalsPlans.tab.fire"
    const val FIRE_TITLE: String = "fire.title"
    const val FIRE_SUBTITLE: String = "fire.subtitle"
    const val FIRE_LABEL_CURRENT_NET_WORTH: String = "fire.label.currentNetWorth"
    const val FIRE_LABEL_MONTHLY_CONTRIBUTION: String = "fire.label.monthlyContribution"
    const val FIRE_LABEL_ANNUAL_RETURN_RATE: String = "fire.label.annualReturnRate"
    const val FIRE_LABEL_MONTHLY_EXPENSE: String = "fire.label.monthlyExpense"
    const val FIRE_LABEL_WITHDRAWAL_RATE: String = "fire.label.withdrawalRate"
    const val FIRE_LABEL_CURRENT_AGE: String = "fire.label.currentAge"
    const val FIRE_BUTTON_CALCULATE: String = "fire.button.calculate"
    const val FIRE_RESULT_FIRE_TARGET: String = "fire.result.fireTarget"
    const val FIRE_RESULT_TIME_TO_FIRE: String = "fire.result.timeToFire"
    const val FIRE_RESULT_AGE_AT_FIRE: String = "fire.result.ageAtFire"
    const val FIRE_RESULT_YEARS: String = "fire.result.years"
    const val FIRE_RESULT_LESS_THAN_ONE_YEAR: String = "fire.result.lessThanOneYear"
    const val FIRE_RESULT_NO_CONVERGENCE: String = "fire.result.noConvergence"
    const val FIRE_CHART_TITLE: String = "fire.chart.title"
    const val FIRE_CHART_SERIES_PATRIMONY: String = "fire.chart.series.patrimony"
    const val FIRE_CHART_SERIES_TARGET: String = "fire.chart.series.target"
    const val FIRE_CHART_YEARS_OPTION: String = "fire.chart.yearsOption"
    const val FIRE_DIALOG_SETTINGS_SAVED_TITLE: String = "fire.dialog.settingsSaved.title"
    const val FIRE_DIALOG_SETTINGS_SAVED_MESSAGE: String = "fire.dialog.settingsSaved.message"

    // Notifications
    const val NOTIFICATION_TIME_NOW: String = "notification.time.now"
    const val NOTIFICATION_TIME_MINUTES: String = "notification.time.minutes"
    const val NOTIFICATION_TIME_HOURS: String = "notification.time.hours"
    const val NOTIFICATION_TIME_DAYS: String = "notification.time.days"
    const val NOTIFICATION_CENTER_MARK_ALL_READ: String = "notification.center.markAllRead"
    const val NOTIFICATION_CENTER_CLEAR_ALL: String = "notification.center.clearAll"
    const val NOTIFICATION_CENTER_EMPTY: String = "notification.center.empty"
    const val NOTIFICATION_WALLET_TRANSACTION_TITLE: String = "notification.walletTransaction.title"
    const val NOTIFICATION_WALLET_TRANSACTION_MESSAGE: String = "notification.walletTransaction.message"
    const val NOTIFICATION_CREATED_CREDIT_CARD_DEBT_TITLE: String = "notification.ccDebt.title"
    const val NOTIFICATION_CREATED_CREDIT_CARD_DEBT_MESSAGE: String = "notification.ccDebt.message"
    const val NOTIFICATION_BUDGET_EXCEEDED_TITLE: String = "notification.budgetExceeded.title"
    const val NOTIFICATION_BUDGET_EXCEEDED_MESSAGE: String = "notification.budgetExceeded.message"
    const val NOTIFICATION_RECURRING_PROCESSED_TITLE: String = "notification.recurringProcessed.title"
    const val NOTIFICATION_RECURRING_PROCESSED_MESSAGE: String = "notification.recurringProcessed.message"
    const val NOTIFICATION_RECURRING_CC_PROCESSED_TITLE: String = "notification.recurringCcProcessed.title"
    const val NOTIFICATION_RECURRING_CC_PROCESSED_MESSAGE: String = "notification.recurringCcProcessed.message"

    const val NOTIFICATION_ACTION_OPEN_PAGE: String = "notification.action.openPage"
    const val NOTIFICATION_UPDATE_TITLE: String = "notification.update.title"
    const val NOTIFICATION_UPDATE_MESSAGE: String = "notification.update.message"

    // AI chat
    const val AI_CHAT_TITLE: String = "aichat.title"
    const val AI_CHAT_INPUT_PLACEHOLDER: String = "aichat.input.placeholder"
    const val AI_CHAT_SEND: String = "aichat.send"
    const val AI_CHAT_DISCLAIMER: String = "aichat.disclaimer"
    const val AI_CHAT_NO_PROVIDER_CONFIGURED: String = "aichat.noProviderConfigured"
    const val AI_CHAT_THINKING: String = "aichat.thinking"
    const val AI_CHAT_THINKING_WORDS: String = "aichat.thinking.words"
    const val AI_CHAT_ERROR: String = "aichat.error"
    const val AI_CHAT_YOU: String = "aichat.you"
    const val AI_CHAT_ASSISTANT: String = "aichat.assistant"
    const val AI_CHAT_SERVICE_UNKNOWN_ERROR: String = "aichat.service.unknownError"
    const val AI_CHAT_SERVICE_TOOL_LIMIT_EXCEEDED: String = "aichat.service.toolLimitExceeded"
    const val AI_CHAT_SERVICE_PROPOSALS_UNREADABLE: String = "aichat.service.proposalsUnreadable"
    const val AI_CHAT_ATTACH_BUTTON: String = "aichat.attach.button"
    const val AI_CHAT_ATTACH_FILE_FILTER: String = "aichat.attach.fileFilter"
    const val AI_CHAT_ATTACH_ERROR: String = "aichat.attach.error"
    const val AI_CHAT_ATTACH_PASSWORD_TITLE: String = "aichat.attach.password.title"
    const val AI_CHAT_ATTACH_PASSWORD_HEADER: String = "aichat.attach.password.header"
    const val AI_CHAT_ATTACH_PASSWORD_WRONG_HEADER: String = "aichat.attach.password.wrongHeader"
    const val AI_CHAT_ATTACH_PASSWORD_PROMPT: String = "aichat.attach.password.prompt"
    const val AI_CHAT_REVIEW_BUTTON: String = "aichat.review.button"
    const val AI_CHAT_REVIEW_INVESTMENT_BUTTON: String = "aichat.review.investment.button"

    // AI tools (sent to the LLM as function descriptions - must follow the app's UI language too)
    const val AI_TOOL_NET_WORTH_DESCRIPTION: String = "aitool.netWorth.description"
    const val AI_TOOL_NET_WORTH_MONTH_PARAM: String = "aitool.netWorth.monthParam"
    const val AI_TOOL_SPENDING_DESCRIPTION: String = "aitool.spendingByCategory.description"
    const val AI_TOOL_SPENDING_MONTH_PARAM: String = "aitool.spendingByCategory.monthParam"
    const val AI_TOOL_TRANSACTIONS_IN_PERIOD_DESCRIPTION: String = "aitool.transactionsInPeriod.description"
    const val AI_TOOL_TRANSACTIONS_START_PARAM: String = "aitool.transactionsInPeriod.startParam"
    const val AI_TOOL_TRANSACTIONS_END_PARAM: String = "aitool.transactionsInPeriod.endParam"
    const val AI_TOOL_INVOICE_STATUS_DESCRIPTION: String = "aitool.invoiceStatus.description"
    const val AI_TOOL_INVOICE_STATUS_CARD_PARAM: String = "aitool.invoiceStatus.cardParam"
    const val AI_TOOL_INVOICE_STATUS_MONTH_PARAM: String = "aitool.invoiceStatus.monthParam"
    const val AI_TOOL_INCOME_VS_EXPENSES_DESCRIPTION: String = "aitool.incomeVsExpenses.description"
    const val AI_TOOL_INCOME_VS_EXPENSES_MONTH_PARAM: String = "aitool.incomeVsExpenses.monthParam"
    const val AI_TOOL_COMPARE_PERIODS_DESCRIPTION: String = "aitool.comparePeriods.description"
    const val AI_TOOL_COMPARE_PERIODS_MONTH1_PARAM: String = "aitool.comparePeriods.month1Param"
    const val AI_TOOL_COMPARE_PERIODS_MONTH2_PARAM: String = "aitool.comparePeriods.month2Param"
    const val AI_TOOL_GOALS_PROGRESS_DESCRIPTION: String = "aitool.goalsProgress.description"
    const val AI_TOOL_BUDGET_VS_ACTUAL_DESCRIPTION: String = "aitool.budgetVsActual.description"
    const val AI_TOOL_BUDGET_VS_ACTUAL_MONTH_PARAM: String = "aitool.budgetVsActual.monthParam"
    const val AI_TOOL_PORTFOLIO_SUMMARY_DESCRIPTION: String = "aitool.portfolioSummary.description"

    // AI transaction review
    const val AI_REVIEW_TITLE: String = "aireview.title"
    const val AI_REVIEW_COLUMN_DATE: String = "aireview.column.date"
    const val AI_REVIEW_COLUMN_DESCRIPTION: String = "aireview.column.description"
    const val AI_REVIEW_COLUMN_AMOUNT: String = "aireview.column.amount"
    const val AI_REVIEW_COLUMN_INSTALLMENTS: String = "aireview.column.installments"
    const val AI_REVIEW_COLUMN_MOVEMENT_TYPE: String = "aireview.column.movementType"
    const val AI_REVIEW_COLUMN_CATEGORY: String = "aireview.column.category"
    const val AI_REVIEW_COLUMN_WALLET: String = "aireview.column.wallet"
    const val AI_REVIEW_COLUMN_CREDIT_CARD: String = "aireview.column.creditCard"
    const val AI_REVIEW_COLUMN_KIND: String = "aireview.column.kind"
    const val AI_REVIEW_KIND_CREDIT_CARD_PURCHASE: String = "aireview.kind.creditCardPurchase"
    const val AI_REVIEW_KIND_CREDIT_CARD_PAYMENT: String = "aireview.kind.creditCardPayment"
    const val AI_REVIEW_TAB_WALLET: String = "aireview.tab.wallet"
    const val AI_REVIEW_TAB_CREDIT_CARD: String = "aireview.tab.creditCard"
    const val AI_REVIEW_COLUMN_NOTES: String = "aireview.column.notes"
    const val AI_REVIEW_COLUMN_CONFIRM: String = "aireview.column.confirm"
    const val AI_REVIEW_NEW_CATEGORY: String = "aireview.newCategory"
    const val AI_REVIEW_POSSIBLE_DUPLICATE: String = "aireview.possibleDuplicate"
    const val AI_REVIEW_CONFIRMS_PENDING: String = "aireview.confirmsPending"
    const val AI_REVIEW_INSTALLMENT_CONTINUATION: String = "aireview.installmentContinuation"
    const val AI_REVIEW_LOW_CONFIDENCE: String = "aireview.lowConfidence"
    const val AI_REVIEW_CONFIRM_SELECTED: String = "aireview.confirm.selected"
    const val AI_REVIEW_CANCEL: String = "aireview.cancel"
    const val AI_REVIEW_NO_WALLET_SELECTED: String = "aireview.error.noWalletSelected"
    const val AI_REVIEW_NO_BILLING_WALLET: String = "aireview.error.noBillingWallet"
    const val AI_REVIEW_CONFIRMED_COUNT: String = "aireview.confirmedCount"

    // AI investment operation review
    const val AI_REVIEW_INV_TITLE: String = "aireviewinv.title"
    const val AI_REVIEW_INV_COLUMN_KIND: String = "aireviewinv.column.kind"
    const val AI_REVIEW_INV_COLUMN_ASSET: String = "aireviewinv.column.asset"
    const val AI_REVIEW_INV_COLUMN_QUANTITY: String = "aireviewinv.column.quantity"
    const val AI_REVIEW_INV_COLUMN_UNIT_PRICE: String = "aireviewinv.column.unitPrice"
    const val AI_REVIEW_INV_COLUMN_FEES: String = "aireviewinv.column.fees"
    const val AI_REVIEW_INV_COLUMN_TAXES: String = "aireviewinv.column.taxes"
    const val AI_REVIEW_INV_COLUMN_DIVIDEND_AMOUNT: String = "aireviewinv.column.dividendAmount"
    const val AI_REVIEW_INV_COLUMN_WALLET: String = "aireviewinv.column.wallet"
    const val AI_REVIEW_INV_ASSET_PREFIX_TICKER: String = "aireviewinv.assetPrefix.ticker"
    const val AI_REVIEW_INV_ASSET_PREFIX_BOND: String = "aireviewinv.assetPrefix.bond"
    const val AI_REVIEW_INV_UNMATCHED_ASSET: String = "aireviewinv.unmatchedAsset"
    const val AI_REVIEW_INV_NO_ASSET_SELECTED: String = "aireviewinv.error.noAssetSelected"
    const val AI_REVIEW_INV_NO_WALLET_SELECTED: String = "aireviewinv.error.noWalletSelected"
    const val AI_REVIEW_INV_KIND_STOCK_PURCHASE: String = "aireviewinv.kind.stockPurchase"
    const val AI_REVIEW_INV_KIND_STOCK_SALE: String = "aireviewinv.kind.stockSale"
    const val AI_REVIEW_INV_KIND_DIVIDEND: String = "aireviewinv.kind.dividend"
    const val AI_REVIEW_INV_KIND_BOND_APPLICATION: String = "aireviewinv.kind.bondApplication"
    const val AI_REVIEW_INV_KIND_BOND_REDEMPTION: String = "aireviewinv.kind.bondRedemption"
    const val AI_REVIEW_INV_CONFIRMED_COUNT: String = "aireviewinv.confirmedCount"
    const val AI_REVIEW_INV_TAB_STOCKS: String = "aireviewinv.tab.stocks"
    const val AI_REVIEW_INV_TAB_BONDS: String = "aireviewinv.tab.bonds"
    const val AI_REVIEW_INV_TAB_DIVIDENDS: String = "aireviewinv.tab.dividends"

    const val DIALOG_VALIDATION_REQUIRED: String = "dialog.validation.required"
    const val DIALOG_VALIDATION_INVALID_NUMBER: String = "dialog.validation.invalidNumber"
    const val DIALOG_VALIDATION_POSITIVE: String = "dialog.validation.positive"
    const val DIALOG_VALIDATION_INVALID_DATE: String = "dialog.validation.invalidDate"

    const val SEARCH_PLACEHOLDER: String = "search.placeholder"
    const val SEARCH_EMPTY: String = "search.empty"
    const val SEARCH_HINT_NAVIGATE: String = "search.hint.navigate"
    const val SEARCH_HINT_EXECUTE: String = "search.hint.execute"
    const val SEARCH_HINT_CLOSE: String = "search.hint.close"
    const val MAIN_SEARCH_HINT: String = "main.search.hint"
    const val SAVINGS_STOCKS_FUNDS_BUTTON_FUNDAMENTAL_ANALYSIS: String =
        "savings.stocksFunds.button.fundamentalAnalysis"
    const val SAVINGS_BONDS_BUTTON_REGISTER_BOND: String = "savings.bonds.button.registerBond"
    const val SAVINGS_BONDS_BUTTON_BOND_ARCHIVE: String = "savings.bonds.button.bondArchive"
    const val SAVINGS_BONDS_BUTTON_SHOW_TRANSACTIONS: String = "savings.bonds.button.showTransactions"
    const val SAVINGS_BONDS_BUTTON_EDIT: String = "savings.bonds.button.edit"
    const val SAVINGS_BONDS_BUTTON_DELETE: String = "savings.bonds.button.delete"
    const val SAVINGS_BONDS_BUTTON_BUY_BOND: String = "savings.bonds.button.buyBond"
    const val SAVINGS_BONDS_BUTTON_SELL_BOND: String = "savings.bonds.button.sellBond"
    const val GOALS_PLANS_TAB_WISHLIST: String = "goalsPlans.tab.wishlist"

    // Ticker symbol help
    const val INVESTMENT_PROMPT_TEXT_SYMBOL_EXAMPLE: String = "investment.promptText.symbolExample"
    const val INVESTMENT_SYMBOL_HELP_TITLE: String = "investment.symbolHelp.title"
    const val INVESTMENT_SYMBOL_HELP_INTRO: String = "investment.symbolHelp.intro"
    const val INVESTMENT_SYMBOL_HELP_HEADER_MARKET: String = "investment.symbolHelp.header.market"
    const val INVESTMENT_SYMBOL_HELP_HEADER_FORMAT: String = "investment.symbolHelp.header.format"
    const val INVESTMENT_SYMBOL_HELP_HEADER_EXAMPLE: String = "investment.symbolHelp.header.example"
    const val INVESTMENT_SYMBOL_HELP_MARKET_B3: String = "investment.symbolHelp.market.b3"
    const val INVESTMENT_SYMBOL_HELP_MARKET_US: String = "investment.symbolHelp.market.us"
    const val INVESTMENT_SYMBOL_HELP_MARKET_CRYPTO: String = "investment.symbolHelp.market.crypto"
    const val INVESTMENT_SYMBOL_HELP_MARKET_LONDON: String = "investment.symbolHelp.market.london"
    const val INVESTMENT_SYMBOL_HELP_MARKET_FX: String = "investment.symbolHelp.market.fx"
    const val INVESTMENT_SYMBOL_HELP_FORMAT_SUFFIX_SA: String = "investment.symbolHelp.format.suffixSa"
    const val INVESTMENT_SYMBOL_HELP_FORMAT_NO_SUFFIX: String = "investment.symbolHelp.format.noSuffix"
    const val INVESTMENT_SYMBOL_HELP_FORMAT_PAIR: String = "investment.symbolHelp.format.pair"
    const val INVESTMENT_SYMBOL_HELP_FORMAT_SUFFIX_EXCHANGE: String = "investment.symbolHelp.format.suffixExchange"
    const val INVESTMENT_SYMBOL_HELP_FORMAT_FX: String = "investment.symbolHelp.format.fx"
    const val INVESTMENT_SYMBOL_HELP_LINK: String = "investment.symbolHelp.link"
    const val INVESTMENT_SYMBOL_HINT_EQUITY: String = "investment.symbolHint.equity"
    const val INVESTMENT_SYMBOL_HINT_CRYPTO: String = "investment.symbolHint.crypto"
    const val INVESTMENT_SYMBOL_HINT_DEFAULT: String = "investment.symbolHint.default"
    const val SAVINGS_STOCKS_FUNDS_BUTTON_REFRESH_DATA: String = "savings.stocksFunds.button.refreshData"
    const val SAVINGS_STOCKS_FUNDS_BUTTON_RESET_HISTORY: String = "savings.stocksFunds.button.resetHistory"
    const val SAVINGS_STOCKS_FUNDS_DIALOG_REFRESH_TICKER_SUCCESS_MESSAGE: String =
        "savings.stocksFunds.dialog.refreshTicker.success.message"
    const val SAVINGS_STOCKS_FUNDS_DIALOG_REFRESH_TICKER_ERROR_MESSAGE: String =
        "savings.stocksFunds.dialog.refreshTicker.error.message"
    const val SAVINGS_STOCKS_FUNDS_DIALOG_RESET_HISTORY_SUCCESS_MESSAGE: String =
        "savings.stocksFunds.dialog.resetHistory.success.message"
    const val SAVINGS_STOCKS_FUNDS_DIALOG_RESET_HISTORY_CONFIRM_TITLE: String =
        "savings.stocksFunds.dialog.resetHistory.confirm.title"
    const val SAVINGS_STOCKS_FUNDS_DIALOG_RESET_HISTORY_CONFIRM_MESSAGE: String =
        "savings.stocksFunds.dialog.resetHistory.confirm.message"
    const val AI_MATCH_REASON_EXACT_AMOUNT: String = "aimatch.reason.exactAmount"
    const val AI_MATCH_REASON_INSTALLMENT: String = "aimatch.reason.installment"
    const val AI_MATCH_REASON_SAME_DATE: String = "aimatch.reason.sameDate"
    const val AI_MATCH_REASON_DATE_OFFSET: String = "aimatch.reason.dateOffset"
    const val AI_MATCH_REASON_SAME_WALLET: String = "aimatch.reason.sameWallet"
    const val AI_MATCH_REASON_SAME_CARD: String = "aimatch.reason.sameCard"
    const val AI_MATCH_REASON_ACCOUNT_UNKNOWN: String = "aimatch.reason.accountUnknown"
    const val AI_MATCH_REASON_SIMILAR_DESCRIPTION: String = "aimatch.reason.similarDescription"
    const val AI_CHAT_IGNORED_ITEM: String = "aichat.ignored.item"
    const val AI_CHAT_IGNORED_TARGET_WALLET_TRANSACTION: String = "aichat.ignored.target.walletTransaction"
    const val AI_CHAT_IGNORED_TARGET_CREDIT_CARD_DEBT: String = "aichat.ignored.target.creditCardDebt"
    const val AI_CHAT_IGNORED_TARGET_TRANSFER: String = "aichat.ignored.target.transfer"
    const val AI_TOOL_FIND_MATCHES_DESCRIPTION: String = "aitool.findMatches.description"
    const val AI_TOOL_FIND_MATCHES_AMOUNT_PARAM: String = "aitool.findMatches.amountParam"
    const val AI_TOOL_FIND_MATCHES_DATE_PARAM: String = "aitool.findMatches.dateParam"
    const val AI_TOOL_FIND_MATCHES_WALLET_PARAM: String = "aitool.findMatches.walletParam"
    const val AI_TOOL_FIND_MATCHES_CREDIT_CARD_PARAM: String = "aitool.findMatches.creditCardParam"
    const val AI_TOOL_FIND_MATCHES_MOVEMENT_TYPE_PARAM: String = "aitool.findMatches.movementTypeParam"
    const val AI_TOOL_FIND_MATCHES_DESCRIPTION_PARAM: String = "aitool.findMatches.descriptionParam"
    const val AI_TOOL_PROPOSE_CHANGES_DESCRIPTION: String = "aitool.proposeChanges.description"
    const val AIPANEL_TITLE: String = "aipanel.title"
    const val AIPANEL_HIDE: String = "aipanel.hide"
    const val AIPANEL_REOPEN: String = "aipanel.reopen"
    const val AIPANEL_FILTER_ALL: String = "aipanel.filter.all"
    const val AIPANEL_COUNTER_PENDING: String = "aipanel.counter.pending"
    const val AIPANEL_COUNTER_APPROVED: String = "aipanel.counter.approved"
    const val AIPANEL_COUNTER_REJECTED: String = "aipanel.counter.rejected"
    const val AIPANEL_COUNTER_ERROR: String = "aipanel.counter.error"
    const val AIPANEL_BADGE_NEW: String = "aipanel.badge.new"
    const val AIPANEL_BADGE_MATCHES: String = "aipanel.badge.matches"
    const val AIPANEL_BADGE_DUPLICATE: String = "aipanel.badge.duplicate"
    const val AIPANEL_BADGE_LOW_CONFIDENCE: String = "aipanel.badge.lowConfidence"
    const val AIPANEL_BADGE_EDITED: String = "aipanel.badge.edited"
    const val AIPANEL_BADGE_APPROVED: String = "aipanel.badge.approved"
    const val AIPANEL_BADGE_REJECTED: String = "aipanel.badge.rejected"
    const val AIPANEL_BADGE_ERROR: String = "aipanel.badge.error"
    const val AIDRAFT_FIELD_REDEEM_INTEREST: String = "aidraft.field.redeemInterest"
    const val AIDRAFT_FIELD_TAXES: String = "aidraft.field.taxes"
    const val AIPANEL_FACT_DAY_OF_MONTH: String = "aipanel.fact.dayOfMonth"
    const val AIPANEL_FACT_PRINCIPAL: String = "aipanel.fact.principal"
    const val AIPANEL_FACT_INTO_WALLET: String = "aipanel.fact.intoWallet"
    const val AIPANEL_ACTION_APPROVE: String = "aipanel.action.approve"
    const val AIPANEL_ACTION_EDIT: String = "aipanel.action.edit"
    const val AIPANEL_ACTION_REJECT: String = "aipanel.action.reject"
    const val AIPANEL_ACTION_UNDO_REJECT: String = "aipanel.action.undoReject"
    const val AIPANEL_ACTION_APPROVE_SELECTED: String = "aipanel.action.approveSelected"
    const val AIPANEL_SELECTED_COUNT: String = "aipanel.selectedCount"
    const val AIPANEL_EMPTY: String = "aipanel.empty"
    const val AIPANEL_DRAFT_TITLE: String = "aipanel.draft.title"
    const val AIPANEL_DRAFT_BANNER: String = "aipanel.draft.banner"
    const val AIPANEL_DRAFT_SAVE: String = "aipanel.draft.save"
    const val AIPANEL_DRAFT_INVALID: String = "aipanel.draft.invalid"
    const val AIPANEL_REASONS: String = "aipanel.reasons"
    const val AIPANEL_CANDIDATES_TITLE: String = "aipanel.candidates.title"
    const val AIPANEL_CANDIDATE: String = "aipanel.candidate"
    const val AIPANEL_CANDIDATE_CONFIRMED: String = "aipanel.candidate.confirmed"
    const val AIPANEL_RETARGET_FAILED: String = "aipanel.retarget.failed"
    const val AIPANEL_DEPENDENCY_BLOCKED: String = "aipanel.dependency.blocked"
    const val AIOPERATION_CREATE_WALLET_TRANSACTION: String = "aioperation.create_wallet_transaction"
    const val AIOPERATION_CREATE_CREDIT_CARD_DEBT: String = "aioperation.create_credit_card_debt"
    const val AIOPERATION_PAY_CREDIT_CARD_INVOICE: String = "aioperation.pay_credit_card_invoice"
    const val AIOPERATION_RECORD_STOCK_PURCHASE: String = "aioperation.record_stock_purchase"
    const val AIOPERATION_RECORD_STOCK_SALE: String = "aioperation.record_stock_sale"
    const val AIOPERATION_RECORD_DIVIDEND: String = "aioperation.record_dividend"
    const val AIOPERATION_APPLY_TO_BOND: String = "aioperation.apply_to_bond"
    const val AIOPERATION_REDEEM_BOND: String = "aioperation.redeem_bond"
    const val AIPANEL_DRAFT_BANNER_TITLE: String = "aipanel.draft.bannerTitle"
    const val SAVINGS_STOCKS_FUNDS_TABLE_HEADER_LAST_UPDATE: String = "savings.stocksFunds.table.header.lastUpdate"
    const val TICKER_DETAIL_LAST_UPDATE: String = "tickerDetail.lastUpdate"
    const val YAHOO_COOLDOWN_TITLE: String = "yahoo.cooldown.title"
    const val YAHOO_COOLDOWN_MESSAGE: String = "yahoo.cooldown.message"

    // AI chat history
    const val AI_HISTORY_DEFAULT_TITLE: String = "aihistory.defaultTitle"
    const val AI_HISTORY_ERROR_SAVE: String = "aihistory.error.save"
    const val AI_HISTORY_ERROR_EMPTY_TITLE: String = "aihistory.error.emptyTitle"
    const val AI_HISTORY_ERROR_NOT_FOUND: String = "aihistory.error.notFound"
    const val AI_HISTORY_SIDEBAR_TITLE: String = "aihistory.sidebar.title"
    const val AI_HISTORY_SIDEBAR_NEW: String = "aihistory.sidebar.new"
    const val AI_HISTORY_SIDEBAR_SEARCH: String = "aihistory.sidebar.search"
    const val AI_HISTORY_SIDEBAR_COLLAPSE: String = "aihistory.sidebar.collapse"
    const val AI_HISTORY_SIDEBAR_EXPAND: String = "aihistory.sidebar.expand"
    const val AI_HISTORY_SIDEBAR_DELETE_ALL: String = "aihistory.sidebar.deleteAll"
    const val AI_HISTORY_SIDEBAR_EMPTY: String = "aihistory.sidebar.empty"
    const val AI_HISTORY_SIDEBAR_NO_RESULTS: String = "aihistory.sidebar.noResults"
    const val AI_HISTORY_SIDEBAR_PENDING: String = "aihistory.sidebar.pending"
    const val AI_HISTORY_CHAT_RENAME: String = "aihistory.chat.rename"
    const val AI_HISTORY_CHAT_DELETE: String = "aihistory.chat.delete"
    const val AI_HISTORY_RENAME_TITLE: String = "aihistory.rename.title"
    const val AI_HISTORY_RENAME_HEADER: String = "aihistory.rename.header"
    const val AI_HISTORY_DELETE_HEADER: String = "aihistory.delete.header"
    const val AI_HISTORY_DELETE_MESSAGE: String = "aihistory.delete.message"
    const val AI_HISTORY_DELETE_ALL_HEADER: String = "aihistory.deleteAll.header"
    const val AI_HISTORY_DELETE_ALL_MESSAGE: String = "aihistory.deleteAll.message"
    const val AI_HISTORY_PANEL_GROUP: String = "aihistory.panel.group"

    // Data exchange (import/export)
    const val DATA_EXCHANGE_EXPORT_BUTTON: String = "dataexchange.export.button"
    const val DATA_EXCHANGE_EXPORT_CHOOSER: String = "dataexchange.export.chooser"
    const val DATA_EXCHANGE_EXPORT_DONE_MESSAGE: String = "dataexchange.export.done.message"
    const val DATA_EXCHANGE_EXPORT_DONE_TITLE: String = "dataexchange.export.done.title"
    const val DATA_EXCHANGE_EXPORT_ERROR: String = "dataexchange.export.error"
    const val DATA_EXCHANGE_EXPORT_FORMAT: String = "dataexchange.export.format"
    const val DATA_EXCHANGE_EXPORT_FORMAT_CSV: String = "dataexchange.export.format.csv"
    const val DATA_EXCHANGE_EXPORT_FORMAT_XLSX: String = "dataexchange.export.format.xlsx"
    const val DATA_EXCHANGE_EXPORT_NOTICE: String = "dataexchange.export.notice"
    const val DATA_EXCHANGE_EXPORT_RUNNING: String = "dataexchange.export.running"
    const val DATA_EXCHANGE_EXPORT_SELECTED: String = "dataexchange.export.selected"
    const val DATA_EXCHANGE_EXPORT_TITLE: String = "dataexchange.export.title"
    const val DATA_EXCHANGE_IMPORT_BACK: String = "dataexchange.import.back"
    const val DATA_EXCHANGE_IMPORT_BUTTON: String = "dataexchange.import.button"
    const val DATA_EXCHANGE_IMPORT_CHOOSE_BUTTON: String = "dataexchange.import.choose.button"
    const val DATA_EXCHANGE_IMPORT_CHOOSE_CHOOSER: String = "dataexchange.import.choose.chooser"
    const val DATA_EXCHANGE_IMPORT_CHOOSE_FILTER: String = "dataexchange.import.choose.filter"
    const val DATA_EXCHANGE_IMPORT_CHOOSE_PROMPT: String = "dataexchange.import.choose.prompt"
    const val DATA_EXCHANGE_IMPORT_CLOSE: String = "dataexchange.import.close"
    const val DATA_EXCHANGE_IMPORT_COLUMN_COLUMN: String = "dataexchange.import.column.column"
    const val DATA_EXCHANGE_IMPORT_COLUMN_PROBLEM: String = "dataexchange.import.column.problem"
    const val DATA_EXCHANGE_IMPORT_COLUMN_RECORD: String = "dataexchange.import.column.record"
    const val DATA_EXCHANGE_IMPORT_COLUMN_ROW: String = "dataexchange.import.column.row"
    const val DATA_EXCHANGE_IMPORT_DONE_ADDED: String = "dataexchange.import.done.added"
    const val DATA_EXCHANGE_IMPORT_DONE_BANNER: String = "dataexchange.import.done.banner"
    const val DATA_EXCHANGE_IMPORT_DONE_IGNORED: String = "dataexchange.import.done.ignored"
    const val DATA_EXCHANGE_IMPORT_ERROR_TITLE: String = "dataexchange.import.error.title"
    const val DATA_EXCHANGE_IMPORT_ERRORS_BANNER: String = "dataexchange.import.errors.banner"
    const val DATA_EXCHANGE_IMPORT_FAILED: String = "dataexchange.import.failed"
    const val DATA_EXCHANGE_IMPORT_FILE: String = "dataexchange.import.file"
    const val DATA_EXCHANGE_IMPORT_HINT: String = "dataexchange.import.hint"
    const val DATA_EXCHANGE_IMPORT_NOTHING: String = "dataexchange.import.nothing"
    const val DATA_EXCHANGE_IMPORT_READING: String = "dataexchange.import.reading"
    const val DATA_EXCHANGE_IMPORT_RUNNING: String = "dataexchange.import.running"
    const val DATA_EXCHANGE_IMPORT_STEP_FILE: String = "dataexchange.import.step.file"
    const val DATA_EXCHANGE_IMPORT_STEP_PREVIEW: String = "dataexchange.import.step.preview"
    const val DATA_EXCHANGE_IMPORT_STEP_RESULT: String = "dataexchange.import.step.result"
    const val DATA_EXCHANGE_IMPORT_TAB_DUPLICATES: String = "dataexchange.import.tab.duplicates"
    const val DATA_EXCHANGE_IMPORT_TAB_NEW: String = "dataexchange.import.tab.new"
    const val DATA_EXCHANGE_IMPORT_TAB_PROBLEMS: String = "dataexchange.import.tab.problems"
    const val DATA_EXCHANGE_IMPORT_TABLE_DUPLICATES: String = "dataexchange.import.table.duplicates"
    const val DATA_EXCHANGE_IMPORT_TABLE_ENTITY: String = "dataexchange.import.table.entity"
    const val DATA_EXCHANGE_IMPORT_TABLE_ERRORS: String = "dataexchange.import.table.errors"
    const val DATA_EXCHANGE_IMPORT_TABLE_NEW: String = "dataexchange.import.table.new"
    const val DATA_EXCHANGE_IMPORT_TABLE_OK: String = "dataexchange.import.table.ok"
    const val DATA_EXCHANGE_IMPORT_TABLE_SHEET: String = "dataexchange.import.table.sheet"
    const val DATA_EXCHANGE_IMPORT_TABLE_STATE: String = "dataexchange.import.table.state"
    const val DATA_EXCHANGE_IMPORT_TITLE: String = "dataexchange.import.title"
    const val DATA_EXCHANGE_SETTINGS_TEMPLATE: String = "dataexchange.settings.template"
    const val DATA_EXCHANGE_TEMPLATE_DONE: String = "dataexchange.template.done"
    const val DATA_EXCHANGE_TEMPLATE_TITLE: String = "dataexchange.template.title"
    const val DATA_EXCHANGE_ENTITY_PREFIX: String = "dataexchange.entity."
    const val DATA_EXCHANGE_GROUP_PREFIX: String = "dataexchange.group."
    const val DATA_EXCHANGE_PROBLEM_PREFIX: String = "dataexchange.problem."

    const val SETTINGS_MCP_TITLE: String = "settings.mcp.title"
    const val SETTINGS_MCP_HINT: String = "settings.mcp.hint"
    const val SETTINGS_MCP_ENABLED: String = "settings.mcp.enabled"
    const val SETTINGS_MCP_READ_ONLY: String = "settings.mcp.readOnly"
    const val SETTINGS_MCP_RUNNING: String = "settings.mcp.running"
    const val SETTINGS_MCP_STOPPED: String = "settings.mcp.stopped"
    const val SETTINGS_MCP_FAILED: String = "settings.mcp.failed"
    const val SETTINGS_MCP_ADDRESS: String = "settings.mcp.address"
    const val SETTINGS_MCP_TOKEN: String = "settings.mcp.token"
    const val SETTINGS_MCP_COPY: String = "settings.mcp.copy"
    const val SETTINGS_MCP_SHOW: String = "settings.mcp.show"
    const val SETTINGS_MCP_HIDE: String = "settings.mcp.hide"
    const val SETTINGS_MCP_REGENERATE: String = "settings.mcp.regenerate"
    const val SETTINGS_MCP_REGENERATE_CONFIRM: String = "settings.mcp.regenerate.confirm"
    const val SETTINGS_MCP_COPY_COMMAND: String = "settings.mcp.copyCommand"
    const val SETTINGS_MCP_COPIED: String = "settings.mcp.copied"
    const val SETTINGS_MCP_SHOW_CALLS: String = "settings.mcp.showCalls"
    const val MCP_CALLS_TITLE: String = "mcp.calls.title"
    const val MCP_CALLS_WHEN: String = "mcp.calls.when"
    const val MCP_CALLS_TOOL: String = "mcp.calls.tool"
    const val MCP_CALLS_OUTCOME: String = "mcp.calls.outcome"
    const val MCP_CALLS_DETAIL: String = "mcp.calls.detail"
    const val MCP_CALLS_EMPTY: String = "mcp.calls.empty"
    const val MCP_CALLS_OUTCOME_OK: String = "mcp.calls.outcome.ok"
    const val MCP_CALLS_OUTCOME_ERROR: String = "mcp.calls.outcome.error"
    const val MCP_CALLS_OUTCOME_REFUSED: String = "mcp.calls.outcome.refused"
    const val MCP_CALLS_CLEAR: String = "mcp.calls.clear"
    const val MCP_CALLS_CLEAR_CONFIRM: String = "mcp.calls.clear.confirm"
}
