package events.infraestructure.repository

import events.domain.model.Attendee
import events.domain.repository.AttendeeRepository

class InMemoryAttendeeRepository : AttendeeRepository {

    private val attendees = mutableMapOf<String, Attendee>()

    override fun save(attendee: Attendee) {
        attendees[attendee.id] = attendee
    }

    override fun findById(id: String): Attendee =
        attendees[id] ?: throw NoSuchElementException("Attendee not found")
}