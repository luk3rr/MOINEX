/*
 * Filename: Schema.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp.tools

/** Builds the JSON Schema of a tool's arguments. */
class SchemaBuilder {
    private val properties = linkedMapOf<String, Map<String, Any>>()
    private val required = mutableListOf<String>()

    fun string(
        name: String,
        description: String,
        required: Boolean = false,
    ) = add(name, required, mapOf("type" to "string", "description" to description))

    fun integer(
        name: String,
        description: String,
        required: Boolean = false,
    ) = add(name, required, mapOf("type" to "integer", "description" to description))

    fun boolean(
        name: String,
        description: String,
        required: Boolean = false,
    ) = add(name, required, mapOf("type" to "boolean", "description" to description))

    fun decimal(
        name: String,
        description: String,
        required: Boolean = false,
    ) = string(name, "$description Decimal string, e.g. \"1234.56\".", required)

    fun date(
        name: String,
        description: String,
        required: Boolean = false,
    ) = add(name, required, mapOf("type" to "string", "format" to "date", "description" to "$description YYYY-MM-DD."))

    fun month(
        name: String,
        description: String,
        required: Boolean = false,
    ) = add(
        name,
        required,
        mapOf("type" to "string", "pattern" to "^\\d{4}-\\d{2}$", "description" to "$description YYYY-MM."),
    )

    inline fun <reified E : Enum<E>> enum(
        name: String,
        description: String,
        required: Boolean = false,
    ) = choice(name, description, enumValues<E>().map { it.name }, required)

    fun choice(
        name: String,
        description: String,
        values: List<String>,
        required: Boolean = false,
    ) = add(name, required, mapOf("type" to "string", "enum" to values, "description" to description))

    fun strings(
        name: String,
        description: String,
        required: Boolean = false,
    ) = add(
        name,
        required,
        mapOf("type" to "array", "items" to mapOf("type" to "string"), "description" to description),
    )

    fun integers(
        name: String,
        description: String,
        required: Boolean = false,
    ) = add(
        name,
        required,
        mapOf("type" to "array", "items" to mapOf("type" to "integer"), "description" to description),
    )

    fun objects(
        name: String,
        description: String,
        required: Boolean = false,
        item: SchemaBuilder.() -> Unit,
    ) = add(name, required, mapOf("type" to "array", "items" to schema(item), "description" to description))

    fun paging() {
        integer("limit", "Items per page, default ${Page.DEFAULT_LIMIT}, at most ${Page.MAX_LIMIT}.")
        integer("offset", "Items to skip, default 0.")
    }

    fun build(): Map<String, Any> =
        mapOf(
            "type" to "object",
            "properties" to properties,
            "required" to required,
            "additionalProperties" to false,
        )

    private fun add(
        name: String,
        isRequired: Boolean,
        schema: Map<String, Any>,
    ) {
        properties[name] = schema
        if (isRequired) required.add(name)
    }
}

fun schema(build: SchemaBuilder.() -> Unit = {}): Map<String, Any> = SchemaBuilder().apply(build).build()

/** One page of a list result, with the total so the model knows whether to ask for more. */
object Page {
    const val DEFAULT_LIMIT = 50
    const val MAX_LIMIT = 200

    fun <T> of(
        args: McpArgs,
        items: List<T>,
        view: (T) -> Any,
    ): Map<String, Any> {
        val limit = (args.int("limit") ?: DEFAULT_LIMIT).coerceIn(1, MAX_LIMIT)
        val offset = (args.int("offset") ?: 0).coerceAtLeast(0)
        return mapOf(
            "total" to items.size,
            "limit" to limit,
            "offset" to offset,
            "items" to items.drop(offset).take(limit).map(view),
        )
    }
}
