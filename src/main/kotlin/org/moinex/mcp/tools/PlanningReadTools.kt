/*
 * Filename: PlanningReadTools.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp.tools

import org.moinex.common.ClockProvider
import org.moinex.common.extension.isZero
import org.moinex.model.goal.Goal
import org.moinex.service.CalendarService
import org.moinex.service.NotificationService
import org.moinex.service.ai.AiChatHistoryService
import org.moinex.service.financialplanning.FIRECalculatorService
import org.moinex.service.financialplanning.FinancialPlanningService
import org.moinex.service.goal.GoalService
import org.moinex.service.wishlist.WishlistService
import org.springframework.stereotype.Component
import java.math.BigDecimal
import java.math.RoundingMode

/** Goals, budget plans, FIRE, wishlist, calendar, notifications and the assistant conversations. */
@Component
class PlanningReadTools(
    private val goalService: GoalService,
    private val planningService: FinancialPlanningService,
    private val fireService: FIRECalculatorService,
    private val wishlistService: WishlistService,
    private val calendarService: CalendarService,
    private val notificationService: NotificationService,
    private val chatHistoryService: AiChatHistoryService,
    private val clockProvider: ClockProvider,
) : McpToolProvider {
    override fun tools() =
        listOf(
            listGoals(),
            listPlans(),
            getPlanStatus(),
            getFire(),
            listWishlist(),
            listCalendarEvents(),
            listNotifications(),
            listAiChats(),
            getAiChat(),
        )

    private fun progressPercentage(goal: Goal): BigDecimal {
        val span = goal.targetBalance.subtract(goal.initialBalance)
        if (span.isZero()) {
            return if (goal.balance >= goal.targetBalance) HUNDRED else BigDecimal.ZERO
        }
        return goal.balance
            .subtract(goal.initialBalance)
            .multiply(HUNDRED)
            .divide(span, 1, RoundingMode.HALF_UP)
            .coerceIn(BigDecimal.ZERO, HUNDRED)
    }

    private fun listGoals() =
        McpTool(
            name = "list_goals",
            description = "Savings goals with current and target balance, target date and progress.",
            inputSchema = schema { boolean("includeArchived", "Also list archived goals.") },
            covers = listOf("GoalService.getAllGoals", "GoalService.getGoalById"),
        ) { args ->
            val all = args.boolean("includeArchived") == true
            mapOf(
                "currency" to CURRENCY,
                "items" to
                    goalService
                        .getAllGoals()
                        .filter { all || !it.isArchived }
                        .sortedBy { it.targetDate }
                        .map { it.view() + ("progressPct" to progressPercentage(it)) },
            )
        }

    private fun listPlans() =
        McpTool(
            name = "list_plans",
            description = "Budget plans with their groups, target percentages and categories.",
            inputSchema = schema { boolean("includeArchived", "Also list archived plans.") },
            covers =
                listOf(
                    "FinancialPlanningService.getAllPlans",
                    "FinancialPlanningService.getActivePlan",
                    "FinancialPlanningService.getNonArchivedPlan",
                    "FinancialPlanningService.getPlanForPeriod",
                ),
        ) { args ->
            val all = args.boolean("includeArchived") == true
            mapOf(
                "currency" to CURRENCY,
                "items" to planningService.getAllPlans().filter { all || !it.archived }.map { it.view() },
            )
        }

    private fun getPlanStatus() =
        McpTool(
            name = "get_plan_status",
            description =
                "Spent against target for each budget group in one month, and optionally the history of the months " +
                    "before it.",
            inputSchema =
                schema {
                    integer("planId", "Plan id; the plan of that month when omitted.")
                    month("month", "Month, the current one when omitted.")
                    integer("historyMonths", "Also return this many previous months (at most 24).")
                },
            covers =
                listOf(
                    "FinancialPlanningService.getPlanStatus",
                    "FinancialPlanningService.getHistoricalData",
                    "FinancialPlanningService.getHistoricalDataAcrossPlans",
                ),
        ) { args ->
            val month = args.month("month") ?: clockProvider.currentMonth()
            val plan =
                args.int("planId")?.let { id ->
                    planningService.getAllPlans().firstOrNull { it.id == id }
                        ?: throw McpToolException("No plan with id $id", "NOT_FOUND")
                } ?: planningService.getPlanForPeriod(month) ?: planningService.getActivePlan()
                    ?: throw McpToolException("There is no budget plan", "NOT_FOUND")
            val groups =
                planningService.getPlanStatus(plan.id!!, month).map {
                    val target =
                        plan.baseIncome.multiply(it.group.targetPercentage).divide(HUNDRED, 2, RoundingMode.HALF_UP)
                    mapOf(
                        "group" to ref(it.group.id, it.group.name),
                        "targetPercentage" to it.group.targetPercentage,
                        "targetAmount" to target,
                        "spentAmount" to it.spentAmount,
                        "remaining" to target.subtract(it.spentAmount),
                    )
                }
            val history =
                args.int("historyMonths")?.coerceIn(1, MAX_HISTORY_MONTHS)?.let {
                    planningService.getHistoricalData(plan.id!!, month.minusMonths(it.toLong()), month.minusMonths(1))
                }
            mapOf(
                "currency" to CURRENCY,
                "plan" to ref(plan.id, plan.name),
                "month" to month,
                "baseIncome" to plan.baseIncome,
                "groups" to groups,
                "history" to history,
            )
        }

    private fun getFire() =
        McpTool(
            name = "get_fire",
            description = "The saved FIRE (financial independence) settings and the projection they produce.",
            inputSchema = schema(),
            covers = listOf("FIRECalculatorService.getSettings", "FIRECalculatorService.calculate"),
        ) {
            val settings =
                fireService.getSettings() ?: return@McpTool mapOf("available" to false)
            val projection = fireService.calculate(settings)
            mapOf(
                "available" to true,
                "currency" to CURRENCY,
                "settings" to
                    mapOf(
                        "currentNetWorth" to settings.currentNetWorth,
                        "monthlyContribution" to settings.monthlyContribution,
                        "annualReturnRate" to settings.annualReturnRate,
                        "monthlyExpense" to settings.monthlyExpense,
                        "withdrawalRate" to settings.withdrawalRate,
                        "currentAge" to settings.currentAge,
                    ),
                "fireTarget" to projection.fireTarget,
                "monthsToFire" to projection.monthsToFire,
                "fireDate" to projection.fireDate,
                "ageAtFire" to projection.ageAtFire,
                "projectedNetWorthAtFire" to projection.projectedNetWorthAtFire,
            )
        }

    private fun listWishlist() =
        McpTool(
            name = "list_wishlist",
            description = "Items the user wants to buy, with estimated price, priority, status and links.",
            inputSchema = schema(),
            covers = listOf("WishlistService.getAllItems", "WishlistService.getLinksForItem"),
        ) {
            mapOf(
                "currency" to CURRENCY,
                "items" to
                    wishlistService.getAllItems().map { item ->
                        mapOf(
                            "id" to item.id,
                            "title" to item.title,
                            "estimatedPrice" to item.estimatedPrice,
                            "targetDate" to item.targetDate,
                            "status" to item.status,
                            "priority" to item.priority,
                            "notes" to item.notes,
                            "category" to ref(item.category.id, item.category.name),
                            "purchasedAt" to item.purchasedAt,
                            "walletTransactionId" to item.walletTransaction?.id,
                            "creditCardDebtId" to item.creditCardDebt?.id,
                            "links" to
                                wishlistService.getLinksForItem(item.id!!).map {
                                    mapOf("id" to it.id, "url" to it.url, "label" to it.label)
                                },
                        )
                    },
            )
        }

    private fun listCalendarEvents() =
        McpTool(
            name = "list_calendar_events",
            description = "Events of the app's calendar.",
            inputSchema =
                schema {
                    date("from", "First day, inclusive.")
                    date("to", "Last day, inclusive.")
                },
            covers = listOf("CalendarService.getAllEvents"),
        ) { args ->
            val range = DateRange.of(args)
            mapOf(
                "items" to
                    calendarService
                        .getAllEvents()
                        .filter { it.date in range }
                        .sortedBy { it.date }
                        .map { it.view() },
            )
        }

    private fun listNotifications() =
        McpTool(
            name = "list_notifications",
            description = "Notifications of the app, newest first.",
            inputSchema =
                schema {
                    boolean("unreadOnly", "Only unread notifications.")
                    paging()
                },
            covers =
                listOf(
                    "NotificationService.getAll",
                    "NotificationService.getUnread",
                    "NotificationService.countUnread",
                ),
        ) { args ->
            val items =
                if (args.boolean("unreadOnly") == true) {
                    notificationService.getUnread()
                } else {
                    notificationService.getAll()
                }
            Page.of(args, items) { it.view() } + ("unread" to notificationService.countUnread())
        }

    private fun listAiChats() =
        McpTool(
            name = "list_ai_chats",
            description = "Stored conversations with the assistant built into the app, or those matching a text.",
            inputSchema = schema { string("query", "Text searched in the conversations.") },
            covers = listOf("AiChatHistoryService.listChats", "AiChatHistoryService.search"),
        ) { args ->
            val query = args.string("query")
            if (query.isNullOrBlank()) {
                mapOf("items" to chatHistoryService.listChats())
            } else {
                mapOf("matches" to chatHistoryService.search(query))
            }
        }

    private fun getAiChat() =
        McpTool(
            name = "get_ai_chat",
            description = "The messages of one stored conversation with the built-in assistant.",
            inputSchema = schema { integer("id", "Conversation id.", required = true) },
            covers = listOf("AiChatHistoryService.openChat"),
        ) { args ->
            val conversation = chatHistoryService.openChat(args.requiredInt("id"))
            mapOf(
                "chat" to conversation.chat,
                "messages" to
                    conversation.messages.map {
                        mapOf("role" to it.role, "text" to (it.displayText ?: it.content), "tool" to it.toolName)
                    },
            )
        }

    private companion object {
        const val MAX_HISTORY_MONTHS = 24
        val HUNDRED = BigDecimal(100)
    }
}
