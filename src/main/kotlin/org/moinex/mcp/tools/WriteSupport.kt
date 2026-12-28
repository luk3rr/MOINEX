/*
 * Filename: WriteSupport.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp.tools

import jakarta.persistence.EntityManager
import org.moinex.common.ClockProvider
import org.moinex.model.dto.WalletTransactionContextDTO
import org.moinex.model.enums.WalletTransactionStatus
import org.moinex.model.wallettransaction.Wallet
import org.moinex.model.wallettransaction.WalletTransaction
import org.springframework.stereotype.Component
import java.time.LocalDate
import java.time.LocalDateTime

/** Finds the records the write tools refer to by id, and fills dates the way the dialogs of the app do. */
@Component
class McpWriteSupport(
    private val entityManager: EntityManager,
    private val clockProvider: ClockProvider,
) {
    fun <T : Any> find(
        type: Class<T>,
        id: Int,
    ): T =
        entityManager.find(type, id)
            ?: throw McpToolException("There is no ${type.simpleName} with id $id", "NOT_FOUND")

    fun today(): LocalDate = clockProvider.today()

    fun now(): LocalDateTime = clockProvider.now()

    /** The given date at the current time of day, or now. */
    fun dateTime(
        args: McpArgs,
        name: String = "date",
    ): LocalDateTime = args.date(name)?.atTime(clockProvider.now().toLocalTime()) ?: clockProvider.now()

    /** [current] moved to the given date, keeping its time of day. */
    fun dateTime(
        args: McpArgs,
        current: LocalDateTime,
        name: String = "date",
    ): LocalDateTime = args.date(name)?.atTime(current.toLocalTime()) ?: current

    /** Pending for a date in the future and confirmed otherwise, unless the status is given. */
    fun status(
        args: McpArgs,
        date: LocalDateTime,
    ): WalletTransactionStatus =
        args.enum<WalletTransactionStatus>("status")
            ?: if (date.toLocalDate().isAfter(today())) {
                WalletTransactionStatus.PENDING
            } else {
                WalletTransactionStatus.CONFIRMED
            }

    /** The wallet side of an investment operation, from the arguments of [walletMovement]. */
    fun movement(args: McpArgs): WalletTransactionContextDTO {
        val date = dateTime(args)
        return WalletTransactionContextDTO(
            wallet = required<Wallet>(args, "walletId"),
            date = date,
            category = required(args, "categoryId"),
            description = args.string("description").orEmpty(),
            status = status(args, date),
            includeInAnalysis = args.boolean("includeInAnalysis") ?: true,
        )
    }

    /** A copy of [current] with the given arguments applied; the original stays as the database has it. */
    fun movement(
        args: McpArgs,
        current: WalletTransaction,
    ): WalletTransaction =
        WalletTransaction(
            id = current.id,
            date = dateTime(args, current.date),
            status = args.enum<WalletTransactionStatus>("status") ?: current.status,
            description = args.text("description", current.description).orEmpty(),
            includeInAnalysis = args.boolean("includeInAnalysis") ?: current.includeInAnalysis,
            wallet = optional(args, "walletId", current.wallet),
            category = optional(args, "categoryId", current.category),
            type = current.type,
            amount = current.amount,
        )
}

inline fun <reified T : Any> McpWriteSupport.get(id: Int): T = find(T::class.java, id)

inline fun <reified T : Any> McpWriteSupport.required(
    args: McpArgs,
    name: String,
): T = get(args.requiredInt(name))

/** The record named by the argument, or [current] when the argument is not given. */
inline fun <reified T : Any> McpWriteSupport.optional(
    args: McpArgs,
    name: String,
    current: T,
): T = args.int(name)?.let { get<T>(it) } ?: current

/** The arguments of the wallet side of an operation. [required] is false when changing an existing one. */
fun SchemaBuilder.walletMovement(required: Boolean) {
    integer("walletId", "Wallet the money leaves or enters, from list_wallets.", required)
    integer("categoryId", "Category, from list_categories.", required)
    date("date", "Date of the operation, default today.")
    enum<WalletTransactionStatus>("status", "Default PENDING for a future date, CONFIRMED otherwise.")
    string("description", "Free text.")
    boolean("includeInAnalysis", "Count it in the analyses, default true.")
}

/** The answer of a write that only needs to say which record it was about. */
fun written(id: Int?): Map<String, Any?> = mapOf("id" to id)

/** A tool that does one operation on the record with the given id. */
fun byId(
    name: String,
    description: String,
    idName: String,
    covers: String,
    destructive: Boolean = false,
    operation: (Int) -> Unit,
): McpTool =
    McpTool(
        name = name,
        description = description,
        inputSchema = schema { integer(idName, "Id of the record, as returned by the list tools.", required = true) },
        writes = true,
        destructive = destructive,
        covers = listOf(covers),
    ) { args ->
        val id = args.requiredInt(idName)
        operation(id)
        written(id)
    }
