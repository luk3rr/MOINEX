/*
 * Filename: CreditCardReadTools.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp.tools

import org.moinex.common.ClockProvider
import org.moinex.model.creditcard.CreditCard
import org.moinex.service.creditcard.CreditCardService
import org.moinex.service.creditcard.RecurringCreditCardDebtService
import org.springframework.stereotype.Component

/** Credit cards, their purchases, invoices, credits and recurring charges. */
@Component
class CreditCardReadTools(
    private val creditCardService: CreditCardService,
    private val recurringDebtService: RecurringCreditCardDebtService,
    private val clockProvider: ClockProvider,
) : McpToolProvider {
    override fun tools() =
        listOf(
            listCreditCards(),
            listCardOperators(),
            listCardDebts(),
            getCardDebt(),
            getCardInvoice(),
            listCardCredits(),
            listRecurringCardDebts(),
        )

    private fun listCreditCards() =
        McpTool(
            name = "list_credit_cards",
            description =
                "Credit cards with limit, available credit, pending total and the current invoice month and status.",
            inputSchema = schema { boolean("includeArchived", "Also list archived cards.") },
            covers =
                listOf(
                    "CreditCardService.getAllNonArchivedCreditCardsOrderedByName",
                    "CreditCardService.getAllArchivedCreditCards",
                    "CreditCardService.getAvailableCredit",
                    "CreditCardService.getTotalPendingPaymentsByCreditCard",
                    "CreditCardService.currentInvoiceMonth",
                ),
        ) { args ->
            val cards =
                creditCardService.getAllNonArchivedCreditCardsOrderedByName() +
                    if (args.boolean("includeArchived") == true) {
                        creditCardService.getAllArchivedCreditCards()
                    } else {
                        emptyList()
                    }
            mapOf("currency" to CURRENCY, "items" to cards.map(::summary))
        }

    private fun summary(card: CreditCard): Map<String, Any?> {
        val month = creditCardService.currentInvoiceMonth(card)
        return card.view() +
            mapOf(
                "availableCredit" to creditCardService.getAvailableCredit(card.id!!),
                "pendingTotal" to creditCardService.getTotalPendingPaymentsByCreditCard(card.id!!),
                "currentInvoice" to
                    mapOf(
                        "month" to month,
                        "amount" to creditCardService.getInvoiceAmount(card.id!!, month),
                        "status" to creditCardService.getInvoiceStatus(card.id!!, month),
                    ),
            )
    }

    private fun listCardOperators() =
        McpTool(
            name = "list_card_operators",
            description = "Credit card operators (brands), with their ids.",
            inputSchema = schema(),
            covers = listOf("CreditCardService.getAllCreditCardOperatorsOrderedByName"),
        ) {
            mapOf("items" to creditCardService.getAllCreditCardOperatorsOrderedByName().map { ref(it.id, it.name) })
        }

    private fun listCardDebts() =
        McpTool(
            name = "list_card_debts",
            description = "Purchases made with credit cards, newest first. The amount is the total of the purchase.",
            inputSchema =
                schema {
                    integer("creditCardId", "Only this card.")
                    integer("categoryId", "Only this category.")
                    date("from", "First purchase day, inclusive.")
                    date("to", "Last purchase day, inclusive.")
                    string("query", "Text contained in the description, ignoring case.")
                    decimal("minAmount", "Smallest total.")
                    decimal("maxAmount", "Largest total.")
                    paging()
                },
            covers = listOf("CreditCardService.getAllDebts"),
        ) { args ->
            val cardId = args.int("creditCardId")
            val categoryId = args.int("categoryId")
            val range = DateRange.of(args)
            val amounts = AmountRange.of(args)
            val query = args.string("query")
            val debts =
                creditCardService
                    .getAllDebts()
                    .filter {
                        (cardId == null || it.creditCard.id == cardId) &&
                            (categoryId == null || it.category.id == categoryId) &&
                            it.date in range &&
                            it.amount in amounts &&
                            it.description.matches(query)
                    }.sortedByDescending { it.date }
            mapOf("currency" to CURRENCY) + Page.of(args, debts) { it.view() }
        }

    private fun getCardDebt() =
        McpTool(
            name = "get_card_debt",
            description = "One card purchase with each of its installments, paid or not.",
            inputSchema = schema { integer("id", "Card debt id.", required = true) },
            covers =
                listOf(
                    "CreditCardService.getCreditCardDebtById",
                    "CreditCardService.getPaymentsByDebtOrderedByInstallment",
                ),
        ) { args ->
            val id = args.requiredInt("id")
            creditCardService.getCreditCardDebtById(id).view() +
                mapOf(
                    "currency" to CURRENCY,
                    "payments" to creditCardService.getPaymentsByDebtOrderedByInstallment(id).map { it.view() },
                )
        }

    private fun getCardInvoice() =
        McpTool(
            name = "get_card_invoice",
            description = "The invoice of one card in one month: total, status and the installments in it.",
            inputSchema =
                schema {
                    integer("creditCardId", "Card id.", required = true)
                    month("month", "Invoice month; the current invoice when omitted.")
                },
            covers =
                listOf(
                    "CreditCardService.getPaymentsByCreditCardAndMonth",
                    "CreditCardService.getInvoiceAmount",
                    "CreditCardService.getInvoiceStatus",
                    "CreditCardService.getTotalAdvancePaidForInvoice",
                ),
        ) { args ->
            val cardId = args.requiredInt("creditCardId")
            val card =
                (
                    creditCardService.getAllNonArchivedCreditCardsOrderedByName() +
                        creditCardService.getAllArchivedCreditCards()
                ).firstOrNull { it.id == cardId }
                    ?: throw McpToolException("No credit card with id $cardId", "NOT_FOUND")
            val month = args.month("month") ?: creditCardService.currentInvoiceMonth(card)
            mapOf(
                "currency" to CURRENCY,
                "creditCard" to ref(card.id, card.name),
                "month" to month,
                "amount" to creditCardService.getInvoiceAmount(cardId, month),
                "advancePaid" to creditCardService.getTotalAdvancePaidForInvoice(cardId, month),
                "status" to creditCardService.getInvoiceStatus(cardId, month),
                "installments" to creditCardService.getPaymentsByCreditCardAndMonth(cardId, month).map { it.view() },
            )
        }

    private fun listCardCredits() =
        McpTool(
            name = "list_card_credits",
            description = "Credits given to cards, such as cashback and refunds, newest first.",
            inputSchema =
                schema {
                    integer("creditCardId", "Only this card.")
                    paging()
                },
            covers = listOf("CreditCardService.getAllCreditCardCredits"),
        ) { args ->
            val cardId = args.int("creditCardId")
            val credits =
                creditCardService
                    .getAllCreditCardCredits()
                    .filter { cardId == null || it.creditCard.id == cardId }
                    .sortedByDescending { it.date }
            mapOf("currency" to CURRENCY) + Page.of(args, credits) { it.view() }
        }

    private fun listRecurringCardDebts() =
        McpTool(
            name = "list_recurring_card_debts",
            description = "Charges that repeat on a card, such as subscriptions, and what they will cost ahead.",
            inputSchema = schema { month("month", "Month to project; the current one when omitted.") },
            covers =
                listOf(
                    "RecurringCreditCardDebtService.getAllRecurringDebts",
                    "RecurringCreditCardDebtService.getProjectedOccurrencesForMonth",
                ),
        ) { args ->
            val month = args.month("month") ?: clockProvider.currentMonth()
            mapOf(
                "currency" to CURRENCY,
                "items" to recurringDebtService.getAllRecurringDebts().map { it.view() },
                "projectedMonth" to month,
                "projected" to
                    recurringDebtService.getProjectedOccurrencesForMonth(month).map {
                        mapOf(
                            "recurringDebtId" to it.recurringDebt.id,
                            "description" to it.recurringDebt.description,
                            "creditCard" to ref(it.recurringDebt.creditCard.id, it.recurringDebt.creditCard.name),
                            "date" to it.occurrenceDate,
                            "amount" to it.amount,
                        )
                    },
            )
        }
}
