package events.domain.repository

import events.domain.model.Event

interface EventRepository {

    fun save(event: Event)

    fun findById(id: String): Event

}