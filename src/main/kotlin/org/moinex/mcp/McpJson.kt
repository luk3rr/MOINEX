/*
 * Filename: McpJson.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp

import com.fasterxml.jackson.databind.DeserializationFeature
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.ObjectMapper
import jakarta.persistence.Entity
import java.math.BigDecimal
import java.time.temporal.Temporal
import java.time.temporal.TemporalAccessor
import kotlin.reflect.KProperty1
import kotlin.reflect.full.declaredMemberProperties
import kotlin.reflect.full.primaryConstructor

/**
 * Turns what the tools return into plain JSON values. Decimal numbers become strings, so money never goes through a
 * floating point number, and dates use ISO-8601. Database entities are refused on purpose: a tool has to say which of
 * their fields it shows.
 */
object McpJson {
    val mapper: ObjectMapper = ObjectMapper().enable(DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS)

    fun write(value: Any?): String = mapper.writeValueAsString(plain(value))

    fun plain(value: Any?): Any? =
        when (value) {
            null, is String, is Boolean, is Int, is Long, is JsonNode -> value
            is BigDecimal -> value.toPlainString()
            is Double -> BigDecimal.valueOf(value).toPlainString()
            is Float -> BigDecimal(value.toString()).toPlainString()
            is Number -> value
            is Enum<*> -> value.name
            is Temporal, is TemporalAccessor -> value.toString()
            is Map<*, *> -> value.entries.associate { it.key.toString() to plain(it.value) }
            is Iterable<*> -> value.map(::plain)
            is Array<*> -> value.map(::plain)
            is Pair<*, *> -> listOf(plain(value.first), plain(value.second))
            else -> dataClass(value)
        }

    private fun dataClass(value: Any): Map<String, Any?> {
        val type = value::class
        require(type.isData && type.java.getAnnotation(Entity::class.java) == null) {
            "${type.simpleName} cannot be written as JSON; map it to the fields a tool should show"
        }
        val properties = type.declaredMemberProperties.associateBy { it.name }
        return type.primaryConstructor!!
            .parameters
            .mapNotNull { parameter -> properties[parameter.name] }
            .associate { property ->
                @Suppress("UNCHECKED_CAST")
                property.name to plain((property as KProperty1<Any, Any?>).get(value))
            }
    }
}
