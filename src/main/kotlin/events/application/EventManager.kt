package events.application

import events.domain.model.Activity
import events.domain.model.Attendee
import events.domain.model.Event
import events.domain.repository.AttendeeRepository
import events.domain.repository.EventRepository
import events.domain.service.RegistrationService

class EventManager(
    private val eventRepository: EventRepository,
    private val attendeeRepository: AttendeeRepository,
    private val registrationService: RegistrationService
) {

    fun createEvent(event: Event) =
        eventRepository.save(event)

    fun createAttendee(attendee: Attendee) =
        attendeeRepository.save(attendee)

    fun addActivity(eventId: String, activity: Activity) {
        val event = eventRepository.findById(eventId)
        event.addActivity(activity)
    }

    fun registerAttendee(
        eventId: String,
        activityId: String,
        attendeeId: String
    ) =
        registrationService.register(
            eventId,
            activityId,
            attendeeId
        )

    fun getAttendeeSchedule(attendeeId: String): List<Activity> =
        attendeeRepository.findById(attendeeId)
            .getActivities()
            .sortedBy { it.schedule.start }

    fun getActivityAttendees(
        eventId: String,
        activityId: String
    ): Set<String> {

        val event = eventRepository.findById(eventId)
        val activity = event.findActivity(activityId)

        return activity.getAttendees()
    }
}
