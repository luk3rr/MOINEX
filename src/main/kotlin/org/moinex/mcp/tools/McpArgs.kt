/*
 * Filename: McpArgs.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp.tools

import com.fasterxml.jackson.databind.JsonNode
import java.math.BigDecimal
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeParseException

/** The arguments of one call, read with errors that name the argument and say what was expected. */
class McpArgs(
    private val node: JsonNode,
) {
    fun has(name: String): Boolean = node.hasNonNull(name)

    fun string(name: String): String? = value(name)?.let { if (it.isTextual) it.asText() else fail(name, "a string") }

    fun requiredString(name: String): String = string(name)?.takeIf { it.isNotBlank() } ?: missing(name)

    fun int(name: String): Int? =
        value(name)?.let { if (it.isIntegralNumber && it.canConvertToInt()) it.asInt() else fail(name, "an integer") }

    fun requiredInt(name: String): Int = int(name) ?: missing(name)

    fun boolean(name: String): Boolean? =
        value(name)?.let { if (it.isBoolean) it.asBoolean() else fail(name, "a boolean") }

    fun decimal(name: String): BigDecimal? =
        value(name)?.let {
            when {
                it.isNumber -> it.decimalValue()
                it.isTextual -> it.asText().toBigDecimalOrNull() ?: fail(name, DECIMAL_HINT)
                else -> fail(name, DECIMAL_HINT)
            }
        }

    fun date(name: String): LocalDate? = parsed(name, "a date as YYYY-MM-DD", LocalDate::parse)

    fun requiredDate(name: String): LocalDate = date(name) ?: missing(name)

    fun month(name: String): YearMonth? = parsed(name, "a month as YYYY-MM", YearMonth::parse)

    fun requiredDecimal(name: String): BigDecimal = decimal(name) ?: missing(name)

    fun requiredMonth(name: String): YearMonth = month(name) ?: missing(name)

    inline fun <reified E : Enum<E>> requiredEnum(name: String): E =
        enum<E>(name) ?: throw McpToolException("$name is required")

    fun strings(name: String): List<String>? =
        array(name)?.map { if (it.isTextual) it.asText() else fail(name, "a list of strings") }

    fun ints(name: String): List<Int>? =
        array(name)?.map {
            if (it.isIntegralNumber && it.canConvertToInt()) it.asInt() else fail(name, "a list of integers")
        }

    fun objects(name: String): List<McpArgs>? =
        array(name)?.map { if (it.isObject) McpArgs(it) else fail(name, "a list of objects") }

    /** The text of [name] when given, where an empty text clears the value, or [current] when not given. */
    fun text(
        name: String,
        current: String?,
    ): String? = if (has(name)) string(name)?.takeIf { it.isNotBlank() } else current

    private fun array(name: String): List<JsonNode>? =
        value(name)?.let { if (it.isArray) it.toList() else fail(name, "a list") }

    inline fun <reified E : Enum<E>> enum(name: String): E? {
        val text = string(name) ?: return null
        return enumValues<E>().firstOrNull { it.name.equals(text, ignoreCase = true) }
            ?: throw McpToolException("$name must be one of ${enumValues<E>().joinToString { it.name }}")
    }

    private fun <T> parsed(
        name: String,
        expected: String,
        parse: (String) -> T,
    ): T? =
        string(name)?.let {
            try {
                parse(it)
            } catch (e: DateTimeParseException) {
                fail(name, expected)
            }
        }

    private fun value(name: String): JsonNode? = node.get(name)?.takeUnless { it.isNull }

    private fun fail(
        name: String,
        expected: String,
    ): Nothing = throw McpToolException("$name must be $expected")

    private fun missing(name: String): Nothing = throw McpToolException("$name is required")

    private companion object {
        const val DECIMAL_HINT = "a decimal string such as \"1234.56\""
    }
}
