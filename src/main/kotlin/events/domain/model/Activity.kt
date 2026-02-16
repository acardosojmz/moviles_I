package events.domain.model

import events.domain.model.TimeRange

class Activity(
    val id: String,
    val name: String,
    val speaker: String,
    val schedule: TimeRange,
    val maxCapacity: Int
) {

    private val registeredAttendees = mutableSetOf<String>()

    fun register(attendeeId: String) {

        if (isFull()) {
            throw IllegalStateException("Activity is full")
        }

        registeredAttendees.add(attendeeId)
    }

    fun isFull(): Boolean =
        registeredAttendees.size >= maxCapacity

    fun isAttendeeRegistered(attendeeId: String): Boolean =
        registeredAttendees.contains(attendeeId)

    fun getAttendees(): Set<String> =
        registeredAttendees.toSet()
}