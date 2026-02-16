package events.domain.service

import events.domain.repository.AttendeeRepository
import events.domain.repository.EventRepository

class RegistrationService(
    private val eventRepository: EventRepository,
    private val attendeeRepository: AttendeeRepository
) {

    fun register(
        eventId: String,
        activityId: String,
        attendeeId: String
    ) {

        val event = eventRepository.findById(eventId)
        val attendee = attendeeRepository.findById(attendeeId)
        val activity = event.findActivity(activityId)

        if (activity.isFull()) {
            throw IllegalStateException("Activity is full")
        }

        if (attendee.hasScheduleConflict(activity)) {
            throw IllegalStateException("Schedule conflict detected")
        }

        activity.register(attendeeId)
        attendee.registerActivity(activity)
    }
}