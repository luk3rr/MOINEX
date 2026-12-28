/*
 * Filename: CreditCardWriteTools.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp.tools

import org.moinex.common.constant.Constants
import org.moinex.common.extension.toRounded
import org.moinex.model.Category
import org.moinex.model.creditcard.CreditCard
import org.moinex.model.creditcard.CreditCardCredit
import org.moinex.model.creditcard.CreditCardDebt
import org.moinex.model.creditcard.CreditCardOperator
import org.moinex.model.creditcard.RecurringCreditCardDebt
import org.moinex.model.dto.CreditCardInvoicePaymentDTO
import org.moinex.model.enums.CreditCardCreditType
import org.moinex.model.enums.CreditCardRecurringFrequency
import org.moinex.model.enums.RecurringTransactionStatus
import org.moinex.model.wallettransaction.Wallet
import org.moinex.service.creditcard.CreditCardService
import org.moinex.service.creditcard.RecurringCreditCardDebtService
import org.springframework.stereotype.Component
import java.math.BigDecimal
import java.time.YearMonth

/** Changes to credit cards, their purchases, invoices, credits and recurring purchases. */
@Component
class CreditCardWriteTools(
    private val creditCardService: CreditCardService,
    private val recurringCreditCardDebtService: RecurringCreditCardDebtService,
    private val support: McpWriteSupport,
) : McpToolProvider {
    override fun tools() = cardTools() + debtTools() + invoiceTools() + recurringTools()

    private fun cardTools() =
        listOf(
            McpTool(
                name = "create_credit_card",
                description = "Adds a credit card.",
                inputSchema = schema { card(required = true) },
                writes = true,
                covers = listOf("CreditCardService.createCreditCard"),
            ) { args ->
                val card =
                    CreditCard(
                        operator = support.required<CreditCardOperator>(args, "operatorId"),
                        defaultBillingWallet = args.int("billingWalletId")?.let { support.get<Wallet>(it) },
                        name = args.requiredString("name"),
                        billingDueDay = args.requiredInt("dueDay"),
                        closingDay = args.requiredInt("closingDay"),
                        maxDebt = args.requiredDecimal("limit"),
                        lastFourDigits = args.string("lastFourDigits")?.takeIf { it.isNotBlank() },
                    )
                written(creditCardService.createCreditCard(card))
            },
            McpTool(
                name = "update_credit_card",
                description = "Changes a credit card. Only the given fields change.",
                inputSchema =
                    schema {
                        integer("creditCardId", "Card to change.", required = true)
                        card(required = false)
                    },
                writes = true,
                covers = listOf("CreditCardService.updateCreditCard"),
            ) { args ->
                val current = support.required<CreditCard>(args, "creditCardId")
                val updated =
                    CreditCard(
                        id = current.id,
                        operator = support.optional(args, "operatorId", current.operator),
                        defaultBillingWallet =
                            args.int("billingWalletId")?.let { support.get<Wallet>(it) }
                                ?: current.defaultBillingWallet,
                        name = args.string("name") ?: current.name,
                        billingDueDay = args.int("dueDay") ?: current.billingDueDay,
                        closingDay = args.int("closingDay") ?: current.closingDay,
                        maxDebt = args.decimal("limit") ?: current.maxDebt,
                        availableRebate = current.availableRebate,
                        lastFourDigits = args.text("lastFourDigits", current.lastFourDigits),
                        isArchived = current.isArchived,
                    )
                creditCardService.updateCreditCard(updated)
                written(updated.id)
            },
            byId(
                "archive_credit_card",
                "Archives a card that has nothing left to pay.",
                "creditCardId",
                "CreditCardService.archiveCreditCard",
            ) { creditCardService.archiveCreditCard(it) },
            byId(
                "unarchive_credit_card",
                "Brings an archived card back.",
                "creditCardId",
                "CreditCardService.unarchiveCreditCard",
            ) { creditCardService.unarchiveCreditCard(it) },
            byId(
                "delete_credit_card",
                "Deletes a card that has no purchases.",
                "creditCardId",
                "CreditCardService.deleteCreditCard",
                destructive = true,
            ) { creditCardService.deleteCreditCard(it) },
        )

    private fun debtTools() =
        listOf(
            McpTool(
                name = "create_card_debt",
                description = "Records a purchase on a credit card, in one or more installments.",
                inputSchema = schema { debt(required = true) },
                writes = true,
                covers =
                    listOf("CreditCardService.createDebt", "CreditCardService.invoiceMonthForPurchaseDate"),
            ) { args ->
                val card = support.required<CreditCard>(args, "creditCardId")
                val date = support.dateTime(args, "purchaseDate")
                val debt =
                    CreditCardDebt(
                        category = support.required<Category>(args, "categoryId"),
                        installments = args.int("installments") ?: 1,
                        creditCard = card,
                        date = date,
                        amount = args.requiredDecimal("amount"),
                        description = args.string("description").orEmpty(),
                    )
                val invoiceMonth =
                    args.month("invoiceMonth")
                        ?: creditCardService.invoiceMonthForPurchaseDate(card, date.toLocalDate())
                written(creditCardService.createDebt(debt, invoiceMonth, publishNotification = true))
            },
            McpTool(
                name = "update_card_debt",
                description = "Changes a card purchase. Only the given fields change; installments follow.",
                inputSchema =
                    schema {
                        integer("debtId", "Purchase to change.", required = true)
                        debt(required = false)
                    },
                writes = true,
                covers = listOf("CreditCardService.updateDebt"),
            ) { args ->
                val current = support.required<CreditCardDebt>(args, "debtId")
                val updated =
                    CreditCardDebt(
                        id = current.id,
                        category = support.optional(args, "categoryId", current.category),
                        installments = args.int("installments") ?: current.installments,
                        recurringSource = current.recurringSource,
                        creditCard = support.optional(args, "creditCardId", current.creditCard),
                        date = support.dateTime(args, current.date, "purchaseDate"),
                        amount = args.decimal("amount") ?: current.amount,
                        description = args.text("description", current.description).orEmpty(),
                    )
                val invoiceMonth =
                    args.month("invoiceMonth")
                        ?: YearMonth.from(
                            creditCardService.getPaymentsByDebtOrderedByInstallment(current.id!!).first().date,
                        )
                creditCardService.updateDebt(updated, invoiceMonth)
                written(updated.id)
            },
            byId(
                "delete_card_debt",
                "Deletes a card purchase and all its installments.",
                "debtId",
                "CreditCardService.deleteDebt",
                destructive = true,
            ) { creditCardService.deleteDebt(it) },
            McpTool(
                name = "refund_card_debt",
                description = "Refunds a card purchase. A refunded purchase cannot be changed again.",
                inputSchema =
                    schema {
                        integer("debtId", "Purchase to refund.", required = true)
                        string("description", "Why it was refunded.")
                    },
                writes = true,
                destructive = true,
                covers = listOf("CreditCardService.refundDebt"),
            ) { args ->
                val id = args.requiredInt("debtId")
                creditCardService.refundDebt(id, args.string("description"))
                written(id)
            },
        )

    private fun invoiceTools() =
        listOf(
            McpTool(
                name = "pay_card_invoice",
                description =
                    "Pays a card invoice from a wallet, all of it or part of it, optionally using the card's " +
                        "rebate balance.",
                inputSchema =
                    schema {
                        integer("creditCardId", "Card of the invoice.", required = true)
                        month("invoiceMonth", "Month of the invoice.", required = true)
                        integer("walletId", "Wallet that pays, default the card's billing wallet.")
                        decimal("amount", "Amount to pay, default everything still pending.")
                        decimal("rebate", "Rebate to use, default 0.")
                    },
                writes = true,
                destructive = true,
                covers =
                    listOf(
                        "CreditCardService.payInvoice",
                        "CreditCardService.getTotalPendingPaymentsByCreditCardAndMonth",
                    ),
            ) { args ->
                val card = support.required<CreditCard>(args, "creditCardId")
                val month = args.requiredMonth("invoiceMonth")
                val walletId =
                    args.int("walletId")
                        ?: card.defaultBillingWallet?.id
                        ?: throw McpToolException("walletId is required: the card has no billing wallet")
                val pending =
                    creditCardService.getTotalPendingPaymentsByCreditCardAndMonth(card.id!!, month)
                require(pending.signum() > 0) { "There is nothing to pay in the invoice of $month" }
                val amount = args.decimal("amount") ?: pending
                creditCardService.payInvoice(
                    CreditCardInvoicePaymentDTO(
                        creditCardId = card.id!!,
                        billingWalletId = walletId,
                        invoiceDate = month,
                        amount = amount,
                        rebate = args.decimal("rebate") ?: BigDecimal.ZERO,
                    ),
                )
                mapOf("id" to card.id, "paid" to amount.toRounded(), "pendingBefore" to pending.toRounded())
            },
            McpTool(
                name = "add_card_credit",
                description = "Adds a credit to a card, such as cashback. It cannot be removed afterwards.",
                inputSchema =
                    schema {
                        integer("creditCardId", "Card that receives it.", required = true)
                        enum<CreditCardCreditType>("type", "Kind of credit.", required = true)
                        decimal("amount", "Positive amount.", required = true)
                        date("date", "Date, default today.")
                        string("description", "Free text.")
                    },
                writes = true,
                destructive = true,
                covers = listOf("CreditCardService.addRebate"),
            ) { args ->
                val credit =
                    CreditCardCredit(
                        type = args.requiredEnum("type"),
                        creditCard = support.required(args, "creditCardId"),
                        date = support.dateTime(args),
                        amount = args.requiredDecimal("amount"),
                        description = args.string("description").orEmpty(),
                    )
                creditCardService.addRebate(credit)
                written(credit.creditCard.id)
            },
        )

    private fun recurringTools() =
        listOf(
            McpTool(
                name = "create_recurring_card_debt",
                description = "Creates a card purchase that repeats, such as a subscription.",
                inputSchema =
                    schema {
                        recurring(required = true)
                        date("startDate", "When it starts.", required = true)
                    },
                writes = true,
                covers = listOf("RecurringCreditCardDebtService.createRecurring"),
            ) { args ->
                val startDate = args.requiredDate("startDate")
                val recurring =
                    RecurringCreditCardDebt(
                        creditCard = support.required(args, "creditCardId"),
                        category = support.required(args, "categoryId"),
                        amount = args.requiredDecimal("amount"),
                        description = args.string("description")?.takeIf { it.isNotBlank() },
                        dayOfMonth = args.requiredInt("dayOfMonth"),
                        frequency = args.requiredEnum<CreditCardRecurringFrequency>("frequency"),
                        startDate = startDate,
                        endDate = args.date("endDate") ?: Constants.RECURRING_TRANSACTION_DEFAULT_END_DATE,
                        nextInvoiceMonth = YearMonth.from(startDate),
                    )
                written(recurringCreditCardDebtService.createRecurring(recurring))
            },
            McpTool(
                name = "update_recurring_card_debt",
                description = "Changes a recurring card purchase. Only the given fields change.",
                inputSchema =
                    schema {
                        integer("recurringDebtId", "Recurring purchase to change.", required = true)
                        recurring(required = false)
                        enum<RecurringTransactionStatus>("status", "INACTIVE pauses it.")
                    },
                writes = true,
                covers = listOf("RecurringCreditCardDebtService.updateRecurring"),
            ) { args ->
                val current = support.required<RecurringCreditCardDebt>(args, "recurringDebtId")
                val updated =
                    RecurringCreditCardDebt(
                        id = current.id,
                        creditCard = support.optional(args, "creditCardId", current.creditCard),
                        category = support.optional(args, "categoryId", current.category),
                        amount = args.decimal("amount") ?: current.amount,
                        description = args.text("description", current.description),
                        dayOfMonth = args.int("dayOfMonth") ?: current.dayOfMonth,
                        frequency = args.enum<CreditCardRecurringFrequency>("frequency") ?: current.frequency,
                        startDate = current.startDate,
                        endDate = args.date("endDate") ?: current.endDate,
                        nextInvoiceMonth = current.nextInvoiceMonth,
                        status = args.enum<RecurringTransactionStatus>("status") ?: current.status,
                    )
                recurringCreditCardDebtService.updateRecurring(updated)
                written(updated.id)
            },
            byId(
                "delete_recurring_card_debt",
                "Deletes a recurring card purchase. The purchases it already created stay.",
                "recurringDebtId",
                "RecurringCreditCardDebtService.deleteRecurring",
                destructive = true,
            ) { recurringCreditCardDebtService.deleteRecurring(it) },
        )

    private fun SchemaBuilder.card(required: Boolean) {
        string("name", "Unique name.", required)
        integer("operatorId", "From list_card_operators.", required)
        integer("closingDay", "Day of month the invoice closes.", required)
        integer("dueDay", "Day of month the invoice is due.", required)
        decimal("limit", "Credit limit.", required)
        integer("billingWalletId", "Wallet that usually pays the invoice.")
        string("lastFourDigits", "Last four digits of the card.")
    }

    private fun SchemaBuilder.debt(required: Boolean) {
        integer("creditCardId", "Card, from list_credit_cards.", required)
        integer("categoryId", "Category, from list_categories.", required)
        decimal("amount", "Total amount of the purchase.", required)
        integer("installments", "Number of installments, default 1.")
        date("purchaseDate", "Date of the purchase, default today.")
        month("invoiceMonth", "Invoice of the first installment, default according to the closing day.")
        string("description", "Free text.")
    }

    private fun SchemaBuilder.recurring(required: Boolean) {
        integer("creditCardId", "Card, from list_credit_cards.", required)
        integer("categoryId", "Category, from list_categories.", required)
        decimal("amount", "Amount of each purchase.", required)
        integer("dayOfMonth", "Day of month it is charged.", required)
        enum<CreditCardRecurringFrequency>("frequency", "How often it repeats.", required)
        date("endDate", "Last day it may occur, default none.")
        string("description", "Free text.")
    }
}
