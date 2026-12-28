/*
 * Filename: WalletWriteTools.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp.tools

import org.moinex.common.constant.Constants
import org.moinex.model.Category
import org.moinex.model.enums.RecurringTransactionFrequency
import org.moinex.model.enums.RecurringTransactionStatus
import org.moinex.model.enums.WalletTransactionType
import org.moinex.model.wallettransaction.RecurringTransaction
import org.moinex.model.wallettransaction.Transfer
import org.moinex.model.wallettransaction.Wallet
import org.moinex.model.wallettransaction.WalletTransaction
import org.moinex.model.wallettransaction.WalletType
import org.moinex.service.CategoryService
import org.moinex.service.wallet.RecurringTransactionService
import org.moinex.service.wallet.WalletService
import org.springframework.stereotype.Component
import java.math.BigDecimal

/** Changes to wallets, categories, transactions, transfers and recurring transactions. */
@Component
class WalletWriteTools(
    private val walletService: WalletService,
    private val categoryService: CategoryService,
    private val recurringTransactionService: RecurringTransactionService,
    private val support: McpWriteSupport,
) : McpToolProvider {
    override fun tools() = walletTools() + categoryTools() + transactionTools() + transferTools() + recurringTools()

    private fun walletTools() =
        listOf(
            McpTool(
                name = "create_wallet",
                description = "Creates a wallet (account).",
                inputSchema =
                    schema {
                        string("name", "Unique name.", required = true)
                        integer("walletTypeId", "From list_wallet_types.", required = true)
                        decimal("balance", "Initial balance, default 0.")
                    },
                writes = true,
                covers = listOf("WalletService.createWallet"),
            ) { args ->
                val wallet =
                    Wallet(
                        type = support.required<WalletType>(args, "walletTypeId"),
                        name = args.requiredString("name"),
                        balance = args.decimal("balance") ?: BigDecimal.ZERO,
                    )
                written(walletService.createWallet(wallet))
            },
            McpTool(
                name = "update_wallet",
                description = "Renames a wallet or changes its type.",
                inputSchema =
                    schema {
                        integer("walletId", "Wallet to change.", required = true)
                        string("name", "New name.")
                        integer("walletTypeId", "New type, from list_wallet_types.")
                    },
                writes = true,
                covers = listOf("WalletService.renameWallet", "WalletService.changeWalletType"),
            ) { args ->
                val wallet = support.required<Wallet>(args, "walletId")
                args.string("name")?.let { walletService.renameWallet(wallet.copyWith(name = it)) }
                args.int("walletTypeId")?.let {
                    walletService.changeWalletType(wallet.copyWith(type = support.get<WalletType>(it)))
                }
                written(wallet.id)
            },
            McpTool(
                name = "set_wallet_balance",
                description =
                    "Overwrites the balance of a wallet, without a transaction explaining the difference. Prefer " +
                        "create_transaction unless the user wants to correct the balance itself.",
                inputSchema =
                    schema {
                        integer("walletId", "Wallet to correct.", required = true)
                        decimal("balance", "New balance.", required = true)
                    },
                writes = true,
                destructive = true,
                covers = listOf("WalletService.updateWalletBalance"),
            ) { args ->
                val wallet = support.required<Wallet>(args, "walletId")
                walletService.updateWalletBalance(wallet.copyWith(balance = args.requiredDecimal("balance")))
                written(wallet.id)
            },
            byId("archive_wallet", "Archives a wallet.", "walletId", "WalletService.archiveWallet") {
                walletService.archiveWallet(it)
            },
            byId("unarchive_wallet", "Brings an archived wallet back.", "walletId", "WalletService.unarchiveWallet") {
                walletService.unarchiveWallet(it)
            },
            byId(
                "delete_wallet",
                "Deletes a wallet that has no transactions or transfers.",
                "walletId",
                "WalletService.deleteWallet",
                destructive = true,
            ) { walletService.deleteWallet(it) },
        )

    private fun categoryTools() =
        listOf(
            McpTool(
                name = "create_category",
                description = "Creates a category for transactions and card purchases.",
                inputSchema = schema { string("name", "Unique name.", required = true) },
                writes = true,
                covers = listOf("CategoryService.createCategory"),
            ) { args ->
                written(categoryService.createCategory(Category(name = args.requiredString("name"))))
            },
            McpTool(
                name = "rename_category",
                description = "Renames a category.",
                inputSchema =
                    schema {
                        integer("categoryId", "Category to rename.", required = true)
                        string("name", "New name.", required = true)
                    },
                writes = true,
                covers = listOf("CategoryService.renameCategory"),
            ) { args ->
                val category = support.required<Category>(args, "categoryId")
                categoryService.renameCategory(
                    Category(id = category.id, name = args.requiredString("name"), isArchived = category.isArchived),
                )
                written(category.id)
            },
            byId("archive_category", "Archives a category.", "categoryId", "CategoryService.archiveCategory") {
                categoryService.archiveCategory(it)
            },
            byId(
                "unarchive_category",
                "Brings an archived category back.",
                "categoryId",
                "CategoryService.unarchiveCategory",
            ) { categoryService.unarchiveCategory(it) },
            byId(
                "delete_category",
                "Deletes a category that nothing uses.",
                "categoryId",
                "CategoryService.deleteCategory",
                destructive = true,
            ) { categoryService.deleteCategory(it) },
        )

    private fun transactionTools() =
        listOf(
            McpTool(
                name = "create_transaction",
                description =
                    "Records an income or an expense in a wallet. A CONFIRMED one changes the balance at once.",
                inputSchema =
                    schema {
                        enum<WalletTransactionType>("type", "INCOME or EXPENSE.", required = true)
                        decimal("amount", "Positive amount.", required = true)
                        walletMovement(required = true)
                    },
                writes = true,
                covers = listOf("WalletService.createWalletTransaction"),
            ) { args ->
                val movement = support.movement(args)
                val transaction =
                    WalletTransaction.from(movement, args.requiredEnum("type"), args.requiredDecimal("amount"))
                written(walletService.createWalletTransaction(transaction, publishNotification = true))
            },
            McpTool(
                name = "update_transaction",
                description = "Changes a transaction. Only the given fields change; balances follow.",
                inputSchema =
                    schema {
                        integer("transactionId", "Transaction to change.", required = true)
                        enum<WalletTransactionType>("type", "INCOME or EXPENSE.")
                        decimal("amount", "Positive amount.")
                        walletMovement(required = false)
                    },
                writes = true,
                covers = listOf("WalletService.updateWalletTransaction"),
            ) { args ->
                val copy = support.movement(args, support.required<WalletTransaction>(args, "transactionId"))
                args.enum<WalletTransactionType>("type")?.let { copy.type = it }
                args.decimal("amount")?.let {
                    require(it > BigDecimal.ZERO) { "Amount must be positive" }
                    copy.amount = it
                }
                walletService.updateWalletTransaction(copy)
                written(copy.id)
            },
            byId(
                "delete_transaction",
                "Deletes a transaction and gives its amount back to the wallet.",
                "transactionId",
                "WalletService.deleteWalletTransaction",
                destructive = true,
            ) { walletService.deleteWalletTransaction(it) },
        )

    private fun transferTools() =
        listOf(
            McpTool(
                name = "create_transfer",
                description = "Moves money from one wallet to another.",
                inputSchema = schema { transfer(required = true) },
                writes = true,
                covers = listOf("WalletService.createTransfer"),
            ) { args ->
                val transfer =
                    Transfer(
                        senderWallet = support.required(args, "senderWalletId"),
                        receiverWallet = support.required(args, "receiverWalletId"),
                        date = support.dateTime(args),
                        amount = args.requiredDecimal("amount"),
                        description = args.string("description").orEmpty(),
                        category = args.int("categoryId")?.let { support.get<Category>(it) },
                    )
                written(walletService.createTransfer(transfer))
            },
            McpTool(
                name = "update_transfer",
                description = "Changes a transfer. Only the given fields change; balances follow.",
                inputSchema =
                    schema {
                        integer("transferId", "Transfer to change.", required = true)
                        transfer(required = false)
                    },
                writes = true,
                covers = listOf("WalletService.updateTransfer"),
            ) { args ->
                val current = support.required<Transfer>(args, "transferId")
                val updated =
                    Transfer(
                        id = current.id,
                        senderWallet = support.optional(args, "senderWalletId", current.senderWallet),
                        receiverWallet = support.optional(args, "receiverWalletId", current.receiverWallet),
                        date = support.dateTime(args, current.date),
                        amount = args.decimal("amount") ?: current.amount,
                        description = args.text("description", current.description).orEmpty(),
                        category = args.int("categoryId")?.let { support.get<Category>(it) } ?: current.category,
                    )
                walletService.updateTransfer(updated)
                written(updated.id)
            },
            byId(
                "delete_transfer",
                "Deletes a transfer and returns the money to the sender.",
                "transferId",
                "WalletService.deleteTransfer",
                destructive = true,
            ) { walletService.deleteTransfer(it) },
        )

    private fun recurringTools() =
        listOf(
            McpTool(
                name = "create_recurring_transaction",
                description = "Creates an income or expense that repeats.",
                inputSchema =
                    schema {
                        recurring(required = true)
                        date("startDate", "First occurrence.", required = true)
                    },
                writes = true,
                covers = listOf("RecurringTransactionService.createRecurringTransaction"),
            ) { args ->
                val startDate = args.requiredDate("startDate")
                val recurring =
                    RecurringTransaction(
                        startDate = startDate,
                        endDate = args.date("endDate") ?: Constants.RECURRING_TRANSACTION_DEFAULT_END_DATE,
                        nextDueDate = startDate,
                        frequency = args.requiredEnum<RecurringTransactionFrequency>("frequency"),
                        status = RecurringTransactionStatus.ACTIVE,
                        includeInNetWorth = args.boolean("includeInNetWorth") ?: true,
                        description = args.string("description").orEmpty(),
                        wallet = support.required(args, "walletId"),
                        category = support.required(args, "categoryId"),
                        type = args.requiredEnum("type"),
                        amount = args.requiredDecimal("amount"),
                        includeInAnalysis = args.boolean("includeInAnalysis") ?: true,
                    )
                written(recurringTransactionService.createRecurringTransaction(recurring))
            },
            McpTool(
                name = "update_recurring_transaction",
                description = "Changes a recurring transaction. Only the given fields change.",
                inputSchema =
                    schema {
                        integer("recurringTransactionId", "Recurring transaction to change.", required = true)
                        recurring(required = false)
                        date("nextDueDate", "Next occurrence.")
                        enum<RecurringTransactionStatus>("status", "INACTIVE pauses it.")
                    },
                writes = true,
                covers = listOf("RecurringTransactionService.updateRecurringTransaction"),
            ) { args ->
                val current = support.required<RecurringTransaction>(args, "recurringTransactionId")
                val updated =
                    RecurringTransaction(
                        id = current.id,
                        startDate = current.startDate,
                        endDate = args.date("endDate") ?: current.endDate,
                        nextDueDate = args.date("nextDueDate") ?: current.nextDueDate,
                        frequency = args.enum<RecurringTransactionFrequency>("frequency") ?: current.frequency,
                        status = args.enum<RecurringTransactionStatus>("status") ?: current.status,
                        includeInNetWorth = args.boolean("includeInNetWorth") ?: current.includeInNetWorth,
                        description = args.text("description", current.description).orEmpty(),
                        wallet = support.optional(args, "walletId", current.wallet),
                        category = support.optional(args, "categoryId", current.category),
                        type = args.enum<WalletTransactionType>("type") ?: current.type,
                        amount = args.decimal("amount") ?: current.amount,
                        includeInAnalysis = args.boolean("includeInAnalysis") ?: current.includeInAnalysis,
                    )
                recurringTransactionService.updateRecurringTransaction(updated)
                written(updated.id)
            },
            byId(
                "delete_recurring_transaction",
                "Deletes a recurring transaction. What it already created stays.",
                "recurringTransactionId",
                "RecurringTransactionService.deleteRecurringTransaction",
                destructive = true,
            ) { recurringTransactionService.deleteRecurringTransaction(it) },
        )

    private fun SchemaBuilder.transfer(required: Boolean) {
        integer("senderWalletId", "Wallet the money leaves.", required)
        integer("receiverWalletId", "Wallet the money enters.", required)
        decimal("amount", "Positive amount.", required)
        date("date", "Date of the transfer, default today.")
        integer("categoryId", "Category, from list_categories.")
        string("description", "Free text.")
    }

    private fun SchemaBuilder.recurring(required: Boolean) {
        integer("walletId", "Wallet, from list_wallets.", required)
        integer("categoryId", "Category, from list_categories.", required)
        enum<WalletTransactionType>("type", "INCOME or EXPENSE.", required)
        decimal("amount", "Positive amount.", required)
        enum<RecurringTransactionFrequency>("frequency", "How often it repeats.", required)
        date("endDate", "Last day it may occur, default none.")
        string("description", "Free text.")
        boolean("includeInAnalysis", "Count it in the analyses, default true.")
        boolean("includeInNetWorth", "Count it in the net worth projection, default true.")
    }

    private fun Wallet.copyWith(
        name: String = this.name,
        type: WalletType = this.type,
        balance: BigDecimal = this.balance,
    ) = Wallet(
        id = id,
        type = type,
        name = name,
        balance = balance,
        isArchived = isArchived,
        masterWallet = masterWallet,
    )
}
