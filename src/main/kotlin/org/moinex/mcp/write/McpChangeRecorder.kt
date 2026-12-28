/*
 * Filename: McpChangeRecorder.kt
 * Created on: December 28, 2026
 * Author: Lucas Araújo <araujolucas@dcc.ufmg.br>
 */

package org.moinex.mcp.write

import jakarta.annotation.PostConstruct
import jakarta.persistence.EntityManagerFactory
import org.hibernate.Hibernate
import org.hibernate.engine.spi.SessionFactoryImplementor
import org.hibernate.event.service.spi.EventListenerRegistry
import org.hibernate.event.spi.EventType
import org.hibernate.event.spi.PostDeleteEvent
import org.hibernate.event.spi.PostDeleteEventListener
import org.hibernate.event.spi.PostInsertEvent
import org.hibernate.event.spi.PostInsertEventListener
import org.hibernate.event.spi.PostUpdateEvent
import org.hibernate.event.spi.PostUpdateEventListener
import org.hibernate.persister.entity.EntityPersister
import org.moinex.model.Notification
import org.moinex.model.mcp.McpCall
import org.springframework.stereotype.Component
import java.math.BigDecimal

/** What happened to one record during a write. */
data class McpChange(
    val entity: String,
    val id: Any?,
    val action: String,
    val fields: Map<String, Any?>,
)

/**
 * Collects the records a write creates, changes and deletes, as Hibernate flushes them. Changes made by bulk queries
 * and to many-to-many links are not seen.
 */
@Component
class McpChangeRecorder(
    private val entityManagerFactory: EntityManagerFactory,
) : PostInsertEventListener,
    PostUpdateEventListener,
    PostDeleteEventListener {
    private class Entry(
        var action: String,
        val old: MutableMap<String, Any?> = linkedMapOf(),
        val new: MutableMap<String, Any?> = linkedMapOf(),
    )

    private val collector = ThreadLocal<LinkedHashMap<Pair<String, Any?>, Entry>>()

    @PostConstruct
    fun register() {
        val registry =
            entityManagerFactory
                .unwrap(SessionFactoryImplementor::class.java)
                .serviceRegistry
                .requireService(EventListenerRegistry::class.java)
        registry.appendListeners(EventType.POST_INSERT, this)
        registry.appendListeners(EventType.POST_UPDATE, this)
        registry.appendListeners(EventType.POST_DELETE, this)
    }

    /** Runs [block] and returns its value with the changes flushed while it ran. */
    fun <T> record(block: () -> T): Pair<T, List<McpChange>> {
        val entries = LinkedHashMap<Pair<String, Any?>, Entry>()
        collector.set(entries)
        return try {
            val value = block()
            value to entries.mapNotNull { (key, entry) -> toChange(key, entry) }
        } finally {
            collector.remove()
        }
    }

    override fun onPostInsert(event: PostInsertEvent) {
        val entry = entry(event.entity, event.id, CREATED) ?: return
        entry.new.putAll(values(event.persister, event.state).filterValues { it != null })
    }

    override fun onPostUpdate(event: PostUpdateEvent) {
        val entry = entry(event.entity, event.id, UPDATED) ?: return
        val new = values(event.persister, event.state)
        val old = event.oldState?.let { values(event.persister, it) }.orEmpty()
        new.forEach { (name, value) ->
            if (old.isEmpty() || old[name] != value) {
                if (name !in entry.old) entry.old[name] = old[name]
                entry.new[name] = value
            }
        }
    }

    override fun onPostDelete(event: PostDeleteEvent) {
        val entry = entry(event.entity, event.id, DELETED) ?: return
        entry.action = DELETED
        entry.new.clear()
        entry.old.clear()
        entry.old.putAll(values(event.persister, event.deletedState).filterValues { it != null })
    }

    override fun requiresPostCommitHandling(persister: EntityPersister): Boolean = false

    private fun entry(
        entity: Any,
        id: Any?,
        action: String,
    ): Entry? {
        val entries = collector.get() ?: return null
        if (entity is Notification || entity is McpCall) return null
        return entries.getOrPut(Hibernate.getClass(entity).simpleName to id) { Entry(action) }
    }

    private fun toChange(
        key: Pair<String, Any?>,
        entry: Entry,
    ): McpChange? {
        val fields: Map<String, Any?> =
            when (entry.action) {
                CREATED -> entry.new
                DELETED -> entry.old
                else ->
                    entry.new
                        .filter { (name, value) -> entry.old[name] != value }
                        .mapValues { (name, value) -> listOf(entry.old[name], value) }
            }
        if (entry.action == UPDATED && fields.isEmpty()) return null
        return McpChange(key.first, key.second, entry.action, fields)
    }

    private fun values(
        persister: EntityPersister,
        state: Array<out Any?>,
    ): Map<String, Any?> =
        persister.propertyNames
            .mapIndexed { index, name -> name to state[index] }
            .filterNot { (_, value) -> value is Collection<*> }
            .associate { (name, value) -> name to plain(value) }

    private fun plain(value: Any?): Any? =
        when {
            value == null -> null
            value is BigDecimal -> (if (value.scale() < 2) value.setScale(2) else value).toPlainString()
            value is Number || value is Boolean || value is String -> value
            value is Enum<*> -> value.name
            isEntity(value) ->
                mapOf(
                    "entity" to Hibernate.getClass(value).simpleName,
                    "id" to entityManagerFactory.persistenceUnitUtil.getIdentifier(value),
                )
            else -> value.toString()
        }

    private fun isEntity(value: Any): Boolean =
        entityManagerFactory.metamodel.entities.any { it.javaType == Hibernate.getClass(value) }

    private companion object {
        const val CREATED = "created"
        const val UPDATED = "updated"
        const val DELETED = "deleted"
    }
}
