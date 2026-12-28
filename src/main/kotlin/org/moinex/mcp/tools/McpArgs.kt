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
