/*
 * Filename: PlanningWriteTools.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp.tools

import org.moinex.common.constant.Constants
import org.moinex.model.CalendarEvent
import org.moinex.model.Category
import org.moinex.model.enums.BudgetGroupTransactionFilter
import org.moinex.model.enums.CalendarEventType
import org.moinex.model.enums.GoalFundingStrategy
import org.moinex.model.enums.WishlistItemPriority
import org.moinex.model.financialplanning.BudgetGroup
import org.moinex.model.financialplanning.FIRECalculatorSettings
import org.moinex.model.financialplanning.FinancialPlan
import org.moinex.model.goal.Goal
import org.moinex.model.wallettransaction.Wallet
import org.moinex.model.wishlist.WishlistItem
import org.moinex.model.wishlist.WishlistItemLink
import org.moinex.service.CalendarService
import org.moinex.service.NotificationService
import org.moinex.service.ai.AiChatHistoryService
import org.moinex.service.financialplanning.FIRECalculatorService
import org.moinex.service.financialplanning.FinancialPlanningService
import org.moinex.service.goal.GoalService
import org.moinex.service.wallet.WalletService
import org.moinex.service.wishlist.WishlistService
import org.springframework.stereotype.Component
import java.math.BigDecimal

/** Changes to goals, budget plans, the FIRE settings, the wishlist, the calendar, notifications and chats. */
@Component
class PlanningWriteTools(
    private val goalService: GoalService,
    private val walletService: WalletService,
    private val financialPlanningService: FinancialPlanningService,
    private val fireCalculatorService: FIRECalculatorService,
    private val wishlistService: WishlistService,
    private val calendarService: CalendarService,
    private val notificationService: NotificationService,
    private val aiChatHistoryService: AiChatHistoryService,
    private val support: McpWriteSupport,
) : McpToolProvider {
    override fun tools() =
        goalTools() + planTools() + wishlistTools() + calendarTools() + notificationTools() + chatTools()

    private fun goalTools() =
        listOf(
            McpTool(
                name = "create_goal",
                description = "Creates a savings goal, on its own or inside a master wallet.",
                inputSchema =
                    schema {
                        goal(required = true)
                        decimal("initialBalance", "Amount already saved, default 0.")
                        enum<GoalFundingStrategy>(
                            "fundingStrategy",
                            "Required with masterWalletId and an initial balance: NEW_DEPOSIT adds the money to the " +
                                "master wallet, ALLOCATE_FROM_EXISTING sets aside money already there.",
                        )
                    },
                writes = true,
                covers = listOf("GoalService.createGoal"),
            ) { args ->
                val initialBalance = args.decimal("initialBalance") ?: BigDecimal.ZERO
                val master = args.int("masterWalletId")?.let { support.get<Wallet>(it) }
                val strategy = args.enum<GoalFundingStrategy>("fundingStrategy")
                require(master == null || initialBalance.signum() == 0 || strategy != null) {
                    "fundingStrategy is required with masterWalletId and an initial balance"
                }
                val goal =
                    Goal(
                        initialBalance = initialBalance,
                        targetBalance = args.requiredDecimal("targetBalance"),
                        targetDate = args.requiredDate("targetDate"),
                        motivation = args.string("motivation").orEmpty(),
                        name = args.requiredString("name"),
                        type =
                            walletService
                                .getAllWalletTypes()
                                .first { it.name == Constants.GOAL_DEFAULT_WALLET_TYPE_NAME },
                        masterWallet = master,
                    )
                written(goalService.createGoal(goal, strategy.takeIf { master != null }))
            },
            McpTool(
                name = "update_goal",
                description =
                    "Changes a goal, including its saved balance. Only the given fields change. For a goal inside a " +
                        "master wallet, changing the balance changes the master balance by the same amount.",
                inputSchema =
                    schema {
                        integer("goalId", "Goal to change.", required = true)
                        goal(required = false)
                        decimal("balance", "Saved amount.")
                        boolean("standalone", "true takes the goal out of its master wallet.")
                    },
                writes = true,
                destructive = true,
                covers = listOf("GoalService.updateGoal"),
            ) { args ->
                val current = support.required<Goal>(args, "goalId")
                val master =
                    if (args.boolean("standalone") == true) {
                        null
                    } else {
                        args.int("masterWalletId")?.let { support.get<Wallet>(it) } ?: current.masterWallet
                    }
                val updated =
                    Goal(
                        id = current.id,
                        initialBalance = BigDecimal.ZERO,
                        targetBalance = args.decimal("targetBalance") ?: current.targetBalance,
                        targetDate = args.date("targetDate") ?: current.targetDate,
                        completionDate = current.completionDate,
                        motivation = args.text("motivation", current.motivation).orEmpty(),
                        name = args.string("name") ?: current.name,
                        type = current.type,
                        isArchived = current.isArchived,
                        masterWallet = master,
                    )
                updated.balance = args.decimal("balance") ?: current.balance
                goalService.updateGoal(updated)
                written(updated.id)
            },
            byId("complete_goal", "Marks a goal as reached.", "goalId", "GoalService.completeGoal") {
                goalService.completeGoal(it)
            },
            byId("reopen_goal", "Reopens a completed goal.", "goalId", "GoalService.reopenGoal") {
                goalService.reopenGoal(it)
            },
            byId("archive_goal", "Archives a goal.", "goalId", "GoalService.archiveGoal") {
                goalService.archiveGoal(it)
            },
            byId("unarchive_goal", "Brings an archived goal back.", "goalId", "GoalService.unarchiveGoal") {
                goalService.unarchiveGoal(it)
            },
            byId(
                "delete_goal",
                "Deletes a goal that has no transactions or transfers.",
                "goalId",
                "GoalService.deleteGoal",
                destructive = true,
            ) { goalService.deleteGoal(it) },
        )

    private fun planTools() =
        listOf(
            McpTool(
                name = "create_financial_plan",
                description =
                    "Creates a budget plan. It becomes the active plan and the previous one is archived. The " +
                        "percentages of the groups must add up to 100.",
                inputSchema =
                    schema {
                        string("name", "Unique name.", required = true)
                        decimal("baseIncome", "Monthly income the percentages apply to.", required = true)
                        date("startDate", "When it starts, default today.")
                        groups(required = true)
                    },
                writes = true,
                covers = listOf("FinancialPlanningService.createPlan"),
            ) { args ->
                val plan =
                    FinancialPlan(
                        name = args.requiredString("name"),
                        baseIncome = args.requiredDecimal("baseIncome"),
                        budgetGroups =
                            args
                                .objects("groups")
                                .orEmpty()
                                .map { group(it, null) }
                                .toMutableList(),
                        startDate = args.date("startDate") ?: support.today(),
                    )
                written(financialPlanningService.createPlan(plan))
            },
            McpTool(
                name = "update_financial_plan",
                description =
                    "Changes a budget plan. When groups is given it replaces the list: a group with an id is " +
                        "changed, one without is added and a missing one is removed.",
                inputSchema =
                    schema {
                        integer("planId", "Plan to change.", required = true)
                        string("name", "New name.")
                        decimal("baseIncome", "Monthly income the percentages apply to.")
                        groups(required = false)
                    },
                writes = true,
                destructive = true,
                covers = listOf("FinancialPlanningService.updatePlan"),
            ) { args ->
                val current = support.required<FinancialPlan>(args, "planId")
                val existing = current.budgetGroups.associateBy { it.id }
                val groups =
                    args.objects("groups")?.map { item ->
                        group(
                            item,
                            item.int("id")?.let {
                                existing[it] ?: throw McpToolException("The plan has no group with id $it")
                            },
                        )
                    } ?: current.budgetGroups.map { it.copyOf() }
                val updated =
                    FinancialPlan(
                        id = current.id,
                        name = args.string("name") ?: current.name,
                        baseIncome = args.decimal("baseIncome") ?: current.baseIncome,
                        budgetGroups = groups.toMutableList(),
                        startDate = current.startDate,
                        endDate = current.endDate,
                        archived = current.archived,
                    )
                financialPlanningService.updatePlan(updated)
                written(updated.id)
            },
            McpTool(
                name = "set_fire_settings",
                description = "Saves the inputs of the financial independence calculator.",
                inputSchema =
                    schema {
                        decimal("currentNetWorth", "Net worth today.", required = true)
                        decimal("monthlyContribution", "Amount invested per month.", required = true)
                        decimal("annualReturnRate", "Expected yearly return in percent.", required = true)
                        decimal("monthlyExpense", "Monthly expense to cover.", required = true)
                        decimal("withdrawalRate", "Yearly withdrawal rate in percent.", required = true)
                        integer("currentAge", "Age in years.", required = true)
                    },
                writes = true,
                covers = listOf("FIRECalculatorService.saveSettings"),
            ) { args ->
                val saved =
                    fireCalculatorService.saveSettings(
                        FIRECalculatorSettings(
                            currentNetWorth = args.requiredDecimal("currentNetWorth"),
                            monthlyContribution = args.requiredDecimal("monthlyContribution"),
                            annualReturnRate = args.requiredDecimal("annualReturnRate"),
                            monthlyExpense = args.requiredDecimal("monthlyExpense"),
                            withdrawalRate = args.requiredDecimal("withdrawalRate"),
                            currentAge = args.requiredInt("currentAge"),
                        ),
                    )
                written(saved.id)
            },
        )

    private fun wishlistTools() =
        listOf(
            McpTool(
                name = "create_wishlist_item",
                description = "Adds something to buy to the wishlist.",
                inputSchema = schema { item(required = true) },
                writes = true,
                covers = listOf("WishlistService.createItem"),
            ) { args ->
                val item =
                    WishlistItem(
                        title = args.requiredString("title"),
                        estimatedPrice = args.requiredDecimal("estimatedPrice"),
                        targetDate = args.date("targetDate"),
                        category = support.required<Category>(args, "categoryId"),
                        priority = args.enum<WishlistItemPriority>("priority") ?: WishlistItemPriority.MEDIUM,
                        notes = args.string("notes"),
                        createdAt = support.now(),
                    )
                written(wishlistService.createItem(item, links(args).orEmpty()))
            },
            McpTool(
                name = "update_wishlist_item",
                description = "Changes a wishlist item. Only the given fields change; links replaces the whole list.",
                inputSchema =
                    schema {
                        integer("itemId", "Item to change.", required = true)
                        item(required = false)
                    },
                writes = true,
                covers = listOf("WishlistService.updateItem", "WishlistService.getLinksForItem"),
            ) { args ->
                val current = support.required<WishlistItem>(args, "itemId")
                val updated =
                    WishlistItem(
                        id = current.id,
                        title = args.string("title") ?: current.title,
                        estimatedPrice = args.decimal("estimatedPrice") ?: current.estimatedPrice,
                        targetDate = args.date("targetDate") ?: current.targetDate,
                        status = current.status,
                        priority = args.enum<WishlistItemPriority>("priority") ?: current.priority,
                        notes = args.text("notes", current.notes),
                        category = support.optional(args, "categoryId", current.category),
                        createdAt = current.createdAt,
                        purchasedAt = current.purchasedAt,
                        walletTransaction = current.walletTransaction,
                        creditCardDebt = current.creditCardDebt,
                    )
                val links =
                    links(args)
                        ?: wishlistService.getLinksForItem(current.id!!).map {
                            WishlistItemLink(id = it.id, url = it.url, label = it.label)
                        }
                wishlistService.updateItem(updated, links)
                written(updated.id)
            },
            McpTool(
                name = "mark_wishlist_item_purchased",
                description =
                    "Links an item to what paid for it: a wallet transaction or a card purchase, recorded before " +
                        "with create_transaction or create_card_debt. Give exactly one of the two ids.",
                inputSchema =
                    schema {
                        integer("itemId", "Item bought.", required = true)
                        integer("transactionId", "Wallet transaction that paid it.")
                        integer("debtId", "Card purchase that paid it.")
                    },
                writes = true,
                covers =
                    listOf(
                        "WishlistService.markAsPurchasedWithWallet",
                        "WishlistService.markAsPurchasedWithCreditCard",
                    ),
            ) { args ->
                val id = args.requiredInt("itemId")
                val transactionId = args.int("transactionId")
                val debtId = args.int("debtId")
                require((transactionId == null) != (debtId == null)) { "Give transactionId or debtId, not both" }
                if (transactionId != null) {
                    wishlistService.markAsPurchasedWithWallet(id, transactionId)
                } else {
                    wishlistService.markAsPurchasedWithCreditCard(id, debtId!!)
                }
                written(id)
            },
            byId(
                "mark_wishlist_item_pending",
                "Undoes a purchase: deletes the linked transaction or card purchase too.",
                "itemId",
                "WishlistService.markAsPending",
                destructive = true,
            ) { wishlistService.markAsPending(it) },
            byId(
                "delete_wishlist_item",
                "Deletes a wishlist item, and the transaction or card purchase linked to it.",
                "itemId",
                "WishlistService.deleteItem",
                destructive = true,
            ) { wishlistService.deleteItem(it) },
        )

    private fun calendarTools() =
        listOf(
            McpTool(
                name = "create_calendar_event",
                description = "Adds an event to the calendar.",
                inputSchema = schema { event(required = true) },
                writes = true,
                covers = listOf("CalendarService.createEvent"),
            ) { args ->
                val event =
                    CalendarEvent(
                        date = args.requiredDate("date"),
                        title = args.requiredString("title"),
                        description = args.string("description").orEmpty(),
                        eventType = args.requiredEnum<CalendarEventType>("eventType"),
                    )
                calendarService.createEvent(event)
                written(event.id)
            },
            McpTool(
                name = "update_calendar_event",
                description = "Changes a calendar event. Only the given fields change.",
                inputSchema =
                    schema {
                        integer("eventId", "Event to change.", required = true)
                        event(required = false)
                    },
                writes = true,
                covers = listOf("CalendarService.updateEvent"),
            ) { args ->
                val current = support.required<CalendarEvent>(args, "eventId")
                val updated =
                    CalendarEvent(
                        id = current.id,
                        date = args.date("date") ?: current.date,
                        title = args.string("title") ?: current.title,
                        description = args.text("description", current.description),
                        eventType = args.enum<CalendarEventType>("eventType") ?: current.eventType,
                    )
                calendarService.updateEvent(updated)
                written(updated.id)
            },
            byId(
                "delete_calendar_event",
                "Deletes a calendar event.",
                "eventId",
                "CalendarService.deleteEvent",
                destructive = true,
            ) { calendarService.deleteEvent(it) },
        )

    private fun notificationTools() =
        listOf(
            McpTool(
                name = "mark_notifications_read",
                description = "Marks one notification as read, or all of them.",
                inputSchema = schema { integer("notificationId", "Notification, default all.") },
                writes = true,
                covers = listOf("NotificationService.markAsRead", "NotificationService.markAllAsRead"),
            ) { args ->
                val id = args.int("notificationId")
                if (id == null) notificationService.markAllAsRead() else notificationService.markAsRead(id)
                written(id)
            },
            McpTool(
                name = "delete_all_notifications",
                description = "Empties the notification center.",
                inputSchema = schema(),
                writes = true,
                destructive = true,
                covers = listOf("NotificationService.deleteAll"),
            ) {
                notificationService.deleteAll()
                mapOf("deleted" to "all")
            },
        )

    private fun chatTools() =
        listOf(
            McpTool(
                name = "rename_ai_chat",
                description = "Renames a conversation of the app's assistant.",
                inputSchema =
                    schema {
                        integer("chatId", "Conversation, from list_ai_chats.", required = true)
                        string("title", "New title.", required = true)
                    },
                writes = true,
                covers = listOf("AiChatHistoryService.renameChat"),
            ) { args ->
                val id = args.requiredInt("chatId")
                aiChatHistoryService.renameChat(id, args.requiredString("title"))
                written(id)
            },
            byId(
                "delete_ai_chat",
                "Deletes a conversation of the app's assistant.",
                "chatId",
                "AiChatHistoryService.deleteChat",
                destructive = true,
            ) { aiChatHistoryService.deleteChat(it) },
            McpTool(
                name = "delete_all_ai_chats",
                description = "Deletes every conversation of the app's assistant.",
                inputSchema = schema(),
                writes = true,
                destructive = true,
                covers = listOf("AiChatHistoryService.deleteAllChats"),
            ) {
                aiChatHistoryService.deleteAllChats()
                mapOf("deleted" to "all")
            },
        )

    private fun group(
        args: McpArgs,
        current: BudgetGroup?,
    ): BudgetGroup =
        BudgetGroup(
            id = current?.id,
            name = args.string("name") ?: current?.name ?: throw McpToolException("Each new group needs a name"),
            targetPercentage =
                args.decimal("targetPercentage")
                    ?: current?.targetPercentage
                    ?: throw McpToolException("Each new group needs targetPercentage"),
            categories =
                args.ints("categoryIds")?.map { support.get<Category>(it) }?.toMutableSet()
                    ?: current?.categories?.toMutableSet()
                    ?: mutableSetOf(),
            transactionTypeFilter =
                args.enum<BudgetGroupTransactionFilter>("transactionTypeFilter")
                    ?: current?.transactionTypeFilter
                    ?: BudgetGroupTransactionFilter.EXPENSE,
        )

    private fun BudgetGroup.copyOf() =
        BudgetGroup(
            id = id,
            name = name,
            targetPercentage = targetPercentage,
            categories = categories.toMutableSet(),
            transactionTypeFilter = transactionTypeFilter,
        )

    private fun links(args: McpArgs): List<WishlistItemLink>? =
        args.objects("links")?.map { WishlistItemLink(url = it.requiredString("url"), label = it.string("label")) }

    private fun SchemaBuilder.goal(required: Boolean) {
        string("name", "Unique name, also among wallets.", required)
        decimal("targetBalance", "Amount to reach.", required)
        date("targetDate", "When to reach it.", required)
        string("motivation", "Why.")
        integer("masterWalletId", "Wallet that holds the money, for a virtual goal.")
    }

    private fun SchemaBuilder.groups(required: Boolean) {
        objects("groups", "Budget groups.", required) {
            integer("id", "Existing group, when changing a plan.")
            string("name", "Name of the group.")
            decimal("targetPercentage", "Share of the base income, 0 to 100.")
            integers("categoryIds", "Categories counted in the group, at least one.")
            enum<BudgetGroupTransactionFilter>("transactionTypeFilter", "What it counts, default EXPENSE.")
        }
    }

    private fun SchemaBuilder.item(required: Boolean) {
        string("title", "What to buy.", required)
        decimal("estimatedPrice", "Expected price.", required)
        integer("categoryId", "Category, from list_categories.", required)
        enum<WishlistItemPriority>("priority", "Default MEDIUM.")
        date("targetDate", "When to buy it.")
        string("notes", "Free text.")
        objects("links", "Where to buy it.") {
            string("url", "Address.", required = true)
            string("label", "Name of the link.")
        }
    }

    private fun SchemaBuilder.event(required: Boolean) {
        string("title", "Title.", required)
        date("date", "Day of the event.", required)
        enum<CalendarEventType>("eventType", "Kind of event.", required)
        string("description", "Free text.")
    }
}
