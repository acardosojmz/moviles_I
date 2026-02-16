package events.domain.repository

import events.domain.model.Attendee

interface AttendeeRepository {

    fun save(attendee: Attendee)

    fun findById(id: String): Attendee

}