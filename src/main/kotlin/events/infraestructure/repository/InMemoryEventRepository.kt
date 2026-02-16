package events.infraestructure.repository

import events.domain.model.Event
import events.domain.repository.EventRepository

class InMemoryEventRepository : EventRepository {

    private val events = mutableMapOf<String, Event>()

    override fun save(event: Event) {
        events[event.id] = event
    }

    override fun findById(id: String): Event =
        events[id] ?: throw NoSuchElementException("Event not found")
}