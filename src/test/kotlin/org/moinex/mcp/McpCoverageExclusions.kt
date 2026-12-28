/*
 * Filename: McpCoverageExclusions.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp

/**
 * Service functions that no MCP tool reaches, and why. A key is a whole service or `Service.function`. Adding a
 * function to a service without a tool or an entry here fails [McpCoverageTest].
 */
object McpCoverageExclusions {
    private const val SECRETS = "Secrets and provider settings of the built-in assistant stay out of reach."
    private const val ASSISTANT = "Internals of the built-in assistant; the MCP client is its own assistant."
    private const val PREFERENCES = "Visual preference or screen helper, not the user's data."
    private const val AUDIT = "The record of MCP calls belongs to the user; a client must not write or erase it."
    private const val INTERNAL = "Internal step that runs as part of operations the tools already perform."
    private const val STARTUP = "Automatic refresh of the app, offered by the update and recalculation tools."
    private const val DERIVED = "Screen helper over data the list, summary and analysis tools already return."

    private fun entries(
        reason: String,
        vararg names: String,
    ) = names.associateWith { reason }

    private fun of(
        reason: String,
        service: String,
        vararg functions: String,
    ) = functions.associate { "$service.$it" to reason }

    val all: Map<String, String> =
        entries(SECRETS, "AiCredentialStore", "LlmProviderFactory") +
            entries(
                ASSISTANT,
                "AiChatService",
                "ProposeChangesTool",
                "QueryFinanceTool",
                "FindMatchingTransactionsTool",
                "StatementIngestService",
                "TransactionMatchingService",
            ) +
            entries(PREFERENCES, "CalculatorService", "PreferencesService", "ThemeService") +
            entries(AUDIT, "McpAuditService") +
            entries("Checks GitHub for a new version; not the user's data.", "ReleaseUpdateService") +
            entries(INTERNAL, "BondDailySeries", "TickerMarketDataService") +
            of(INTERNAL, "NetWorthService", "deleteSnapshotsOutsideRange", "save", "saveBatch") +
            of(
                ASSISTANT,
                "AiChatHistoryService",
                "appendMessages",
                "applyConfiguredRetention",
                "applyRetention",
                "createChat",
                "latestChatId",
                "saveChangeSet",
                "updateChange",
            ) +
            of(INTERNAL, "NotificationService", "registerUiListener", "send", "withoutNotifications") +
            of(STARTUP, "BenchmarkService", "syncIbovespa") +
            of(DERIVED, "BenchmarkService", "getIbovespa") +
            of(
                STARTUP,
                "BondInterestCalculationService",
                "calculateAndStoreMonthlyInterest",
                "calculateInterestForAllBondsIfNeeded",
            ) +
            of(
                DERIVED,
                "BondInterestCalculationService",
                "getCurrentMonthInterest",
                "getLatestCalculation",
                "getMonthlyInterestHistory",
            ) +
            of(
                DERIVED,
                "BondService",
                "estimateNetInterest",
                "getAllBondsTotalAccumulatedInterest",
                "getAllOperations",
                "getCurrentMonthInterest",
                "getOperationCountByBond",
                "getOperationsByDateBefore",
                "getTotalCurrentValue",
                "getTotalInvestedValueByMonth",
                "isAmountOnly",
                "yieldPercentage",
            ) +
            of(DERIVED, "CategoryService", "existsById", "getNonArchivedCategoriesOrderedByName") +
            of(
                DERIVED,
                "CreditCardService",
                "getAllNonArchivedCreditCardsOrderedByDebtCountDesc",
                "getAllPaidPaymentsByMonth",
                "getAllPaidPaymentsByWalletsFromDateOnward",
                "getAllPaidPaymentsFromDateOnward",
                "getCreditCardCreditSuggestions",
                "getCreditCardDebtSuggestions",
                "getDebtAtDate",
                "getDebtCountByCategory",
                "getDebtCountByCreditCard",
                "getDebtsBetweenForAnalysis",
                "getEarliestPaymentDate",
                "getLatestPaymentDate",
                "getNextInvoiceDate",
                "getOldestNonArchivedPaymentDate",
                "getPaymentsByMonth",
                "getTotalDebtAmountByMonth",
                "getTotalDebtAmountByYear",
                "getTotalEffectivePaidPaymentsByMonth",
                "getTotalEffectivePaidPaymentsByWalletAndMonth",
                "getTotalPaidPaymentsByYear",
                "getTotalPaymentsByCategoriesAndDateTimeBetween",
                "getTotalPendingPaymentsByMonth",
                "getTotalPendingPaymentsByYear",
                "isInvoicePaid",
            ) +
            of("An empty spreadsheet for typing data by hand.", "ExportService", "exportTemplate") +
            of(DERIVED, "FundamentalAnalysisService", "getAnalysis") +
            of(DERIVED, "FundamentalScoringService", "labelFor", "median") +
            of(INTERNAL, "InvestmentTargetService", "validate") +
            of(STARTUP, "MarketIndicatorService", "ensureHistory") +
            of(DERIVED, "MarketIndicatorService", "getIndicatorHistoryBetween") +
            of(
                STARTUP,
                "MarketService",
                "getBrazilianMarketIndicatorsOrFetch",
                "getMarketQuotesAndCommoditiesOrFetch",
                "updateBrazilianMarketIndicatorsIfStale",
                "updateMarketQuotesAndCommoditiesIfStale",
            ) +
            of(
                DERIVED,
                "RecurringCreditCardDebtService",
                "getAllRecurringByCreditCard",
                "getProjectedOccurrences",
                "getProjectedOccurrencesByCard",
                "getProjectedOccurrencesForMonthAndCreditCard",
                "getTotalProjectedAmountForMonth",
                "getTotalProjectedAmountForMonthAndCreditCard",
                "getTotalProjectedAmountForYear",
                "getTotalProjectedAmountUntilMonth",
            ) +
            of(INTERNAL, "RecurringCreditCardDebtService", "materializeForMonth") +
            of(
                DERIVED,
                "RecurringTransactionService",
                "getAllRecurringTransactionsByType",
                "getExpectedRemainingAmountFromRecurringTransaction",
                "getFutureRecurringTransactionsByYear",
                "getLastTransactionDate",
            ) +
            of(STARTUP, "TickerPriceHistoryService", "initializePriceHistory", "syncDaily") +
            of(DERIVED, "TickerPriceHistoryService", "getClosestPriceBeforeDate", "getDailyPrices", "getPricePoints") +
            of(STARTUP, "TickerService", "updateAllNonArchivedTickersPrices") +
            of(
                DERIVED,
                "TickerService",
                "getAllNonArchivedSales",
                "getCryptoExchangeCountByTicker",
                "getDividendCountByTicker",
                "getPurchaseCountByTicker",
                "getSaleCountByTicker",
                "getTotalInvestedValueByMonth",
                "getTransactionCountByTicker",
            ) +
            of(INTERNAL, "WalletService", "removeAllVirtualWalletsFromMasterWallet") +
            of(
                DERIVED,
                "WalletService",
                "existsByName",
                "existsByNameAndIdNot",
                "existsWalletTypeByName",
                "getAllNonArchivedConfirmedWalletTransactionsByMonthForAnalysis",
                "getAllNonArchivedLastWalletTransactions",
                "getAllNonArchivedWalletTransactionsByMonthForAnalysis",
                "getAllNonArchivedWalletTransactionsByType",
                "getAllNonArchivedWalletTransactionsByWalletAndMonth",
                "getAllNonArchivedWalletTransactionsByYear",
                "getAllNonArchivedWalletsOrderedByTransactionCountDesc",
                "getAllTransfersByWalletsFromDate",
                "getAllWalletTransactionsByMonth",
                "getAllWalletTransactionsByWalletAfterDate",
                "getAllWalletTransactionsByWalletAndMonth",
                "getAllWalletTransactionsByWalletsAfterDate",
                "getCountOfVirtualWalletsByMasterWalletId",
                "getEarliestTransactionDateByWallets",
                "getFirstWalletTransactionDate",
                "getOldestNonArchivedTransactionDate",
                "getOldestWalletTransactionDate",
                "getTotalWalletTransactionAmountByCategoriesAndTypeAndDateTimeBetween",
                "getTransferSuggestions",
                "getTransfersByWalletAndMonth",
                "getUnallocatedBalance",
                "getWalletTransactionAndTransferCountByCategory",
                "getWalletTransactionAndTransferCountByWallet",
                "getWalletTransactionSuggestionsByType",
            ) +
            of(DERIVED, "WishlistService", "getItemCountByCategory")
}
