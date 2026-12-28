/*
 * Filename: EntityViews.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp.tools

import org.moinex.model.CalendarEvent
import org.moinex.model.Category
import org.moinex.model.Notification
import org.moinex.model.creditcard.CreditCard
import org.moinex.model.creditcard.CreditCardCredit
import org.moinex.model.creditcard.CreditCardDebt
import org.moinex.model.creditcard.CreditCardPayment
import org.moinex.model.creditcard.RecurringCreditCardDebt
import org.moinex.model.financialplanning.BudgetGroup
import org.moinex.model.financialplanning.FinancialPlan
import org.moinex.model.goal.Goal
import org.moinex.model.investment.Bond
import org.moinex.model.investment.BondOperation
import org.moinex.model.investment.CryptoExchange
import org.moinex.model.investment.Dividend
import org.moinex.model.investment.Ticker
import org.moinex.model.investment.TickerPurchase
import org.moinex.model.investment.TickerSale
import org.moinex.model.wallettransaction.RecurringTransaction
import org.moinex.model.wallettransaction.Transfer
import org.moinex.model.wallettransaction.Wallet
import org.moinex.model.wallettransaction.WalletTransaction

/** The fields of each record that the tools show, always with the ids a follow-up call needs. */
internal fun ref(
    id: Int?,
    name: String,
) = mapOf("id" to id, "name" to name)

internal fun Wallet.view() =
    mapOf(
        "id" to id,
        "name" to name,
        "type" to type.name,
        "balance" to balance,
        "archived" to isArchived,
        "masterWallet" to masterWallet?.let { ref(it.id, it.name) },
    )

internal fun Category.view() = mapOf("id" to id, "name" to name, "archived" to isArchived)

internal fun WalletTransaction.view() =
    mapOf(
        "id" to id,
        "date" to date,
        "type" to type,
        "status" to status,
        "amount" to amount,
        "description" to description,
        "wallet" to ref(wallet.id, wallet.name),
        "category" to ref(category.id, category.name),
        "includeInAnalysis" to includeInAnalysis,
    )

internal fun Transfer.view() =
    mapOf(
        "id" to id,
        "date" to date,
        "amount" to amount,
        "description" to description,
        "senderWallet" to ref(senderWallet.id, senderWallet.name),
        "receiverWallet" to ref(receiverWallet.id, receiverWallet.name),
        "category" to category?.let { ref(it.id, it.name) },
    )

internal fun RecurringTransaction.view() =
    mapOf(
        "id" to id,
        "type" to type,
        "amount" to amount,
        "description" to description,
        "frequency" to frequency,
        "status" to status,
        "startDate" to startDate,
        "endDate" to endDate,
        "nextDueDate" to nextDueDate,
        "wallet" to ref(wallet.id, wallet.name),
        "category" to ref(category.id, category.name),
        "includeInAnalysis" to includeInAnalysis,
        "includeInNetWorth" to includeInNetWorth,
    )

internal fun CreditCard.view() =
    mapOf(
        "id" to id,
        "name" to name,
        "operator" to ref(operator.id, operator.name),
        "closingDay" to closingDay,
        "billingDueDay" to billingDueDay,
        "limit" to maxDebt,
        "availableRebate" to availableRebate,
        "lastFourDigits" to lastFourDigits,
        "defaultBillingWallet" to defaultBillingWallet?.let { ref(it.id, it.name) },
        "archived" to isArchived,
    )

internal fun CreditCardDebt.view() =
    mapOf(
        "id" to id,
        "date" to date,
        "amount" to amount,
        "installments" to installments,
        "description" to description,
        "creditCard" to ref(creditCard.id, creditCard.name),
        "category" to ref(category.id, category.name),
        "recurringDebtId" to recurringSource?.id,
    )

internal fun CreditCardPayment.view() =
    mapOf(
        "id" to id,
        "debtId" to creditCardDebt.id,
        "description" to creditCardDebt.description,
        "category" to ref(creditCardDebt.category.id, creditCardDebt.category.name),
        "installment" to installment,
        "installments" to creditCardDebt.installments,
        "invoiceDate" to date,
        "amount" to amount,
        "paidAmount" to paidAmount,
        "rebateUsed" to rebateUsed,
        "paidWithWallet" to wallet?.let { ref(it.id, it.name) },
        "refunded" to refunded,
    )

internal fun CreditCardCredit.view() =
    mapOf(
        "id" to id,
        "date" to date,
        "amount" to amount,
        "type" to type,
        "description" to description,
        "creditCard" to ref(creditCard.id, creditCard.name),
    )

internal fun RecurringCreditCardDebt.view() =
    mapOf(
        "id" to id,
        "amount" to amount,
        "description" to description,
        "dayOfMonth" to dayOfMonth,
        "frequency" to frequency,
        "status" to status,
        "startDate" to startDate,
        "endDate" to endDate,
        "nextInvoiceMonth" to nextInvoiceMonth,
        "creditCard" to ref(creditCard.id, creditCard.name),
        "category" to ref(category.id, category.name),
    )

internal fun Ticker.view() =
    mapOf(
        "id" to id,
        "symbol" to symbol,
        "name" to name,
        "type" to type,
        "quantity" to currentQuantity,
        "currentUnitValue" to currentUnitValue,
        "averageUnitValue" to averageUnitValue,
        "priceUpdatedAt" to lastUpdate,
        "archived" to isArchived,
    )

internal fun TickerPurchase.view() =
    mapOf(
        "id" to id,
        "ticker" to ref(ticker.id, ticker.symbol),
        "quantity" to quantity,
        "unitPrice" to unitPrice,
        "walletTransaction" to walletTransaction?.view(),
    )

internal fun TickerSale.view() =
    mapOf(
        "id" to id,
        "ticker" to ref(ticker.id, ticker.symbol),
        "quantity" to quantity,
        "unitPrice" to unitPrice,
        "averageCost" to averageCost,
        "walletTransaction" to walletTransaction?.view(),
    )

internal fun Dividend.view() =
    mapOf(
        "id" to id,
        "ticker" to ref(ticker.id, ticker.symbol),
        "walletTransaction" to walletTransaction?.view(),
    )

internal fun CryptoExchange.view() =
    mapOf(
        "id" to id,
        "date" to date,
        "soldTicker" to ref(soldCrypto.id, soldCrypto.symbol),
        "receivedTicker" to ref(receivedCrypto.id, receivedCrypto.symbol),
        "soldQuantity" to soldQuantity,
        "receivedQuantity" to receivedQuantity,
        "description" to description,
    )

internal fun Bond.view() =
    mapOf(
        "id" to id,
        "name" to name,
        "symbol" to symbol,
        "type" to type,
        "issuer" to issuer,
        "maturityDate" to maturityDate,
        "interestType" to interestType,
        "interestIndex" to interestIndex,
        "interestRate" to interestRate,
        "archived" to archived,
    )

internal fun BondOperation.view() =
    mapOf(
        "id" to id,
        "bond" to ref(bond.id, bond.name),
        "operationType" to operationType,
        "quantity" to quantity,
        "unitPrice" to unitPrice,
        "fees" to fees,
        "taxes" to taxes,
        "netProfit" to netProfit,
        "spread" to spread,
        "walletTransaction" to walletTransaction?.view(),
    )

internal fun Goal.view() =
    mapOf(
        "id" to id,
        "name" to name,
        "balance" to balance,
        "initialBalance" to initialBalance,
        "targetBalance" to targetBalance,
        "targetDate" to targetDate,
        "completionDate" to completionDate,
        "motivation" to motivation,
        "archived" to isArchived,
        "masterWallet" to masterWallet?.let { ref(it.id, it.name) },
    )

internal fun BudgetGroup.view() =
    mapOf(
        "id" to id,
        "name" to name,
        "targetPercentage" to targetPercentage,
        "transactionTypeFilter" to transactionTypeFilter,
        "categories" to categories.map { ref(it.id, it.name) },
    )

internal fun FinancialPlan.view() =
    mapOf(
        "id" to id,
        "name" to name,
        "baseIncome" to baseIncome,
        "startDate" to startDate,
        "endDate" to endDate,
        "archived" to archived,
        "budgetGroups" to budgetGroups.map { it.view() },
    )

internal fun CalendarEvent.view() =
    mapOf("id" to id, "date" to date, "title" to title, "description" to description, "type" to eventType)

internal fun Notification.view() =
    mapOf(
        "id" to id,
        "type" to type,
        "title" to title,
        "message" to message,
        "status" to status,
        "createdAt" to createdAt,
        "actionUrl" to actionUrl,
    )
