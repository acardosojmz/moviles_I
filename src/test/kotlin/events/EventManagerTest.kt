package events

import events.application.EventManager
import events.domain.model.Activity
import events.domain.model.Attendee
import events.domain.model.Event
import events.domain.model.TimeRange
import events.domain.service.RegistrationService
import events.infraestructure.repository.InMemoryAttendeeRepository
import events.infraestructure.repository.InMemoryEventRepository


import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

import java.time.LocalDate
import java.time.LocalTime

class EventManagerTest {

    private lateinit var eventManager: EventManager

    private lateinit var eventRepository: InMemoryEventRepository
    private lateinit var attendeeRepository: InMemoryAttendeeRepository
    private lateinit var registrationService: RegistrationService

    private lateinit var event: Event
    private lateinit var activity1: Activity
    private lateinit var activity2: Activity
    private lateinit var overlappingActivity: Activity

    private lateinit var attendee: Attendee

    @BeforeEach
    fun setup() {

        eventRepository = InMemoryEventRepository()
        attendeeRepository = InMemoryAttendeeRepository()

        registrationService =
            RegistrationService(eventRepository, attendeeRepository)

        eventManager =
            EventManager(eventRepository, attendeeRepository, registrationService)

        event = Event(
            id = "E1",
            name = "Tech Event",
            date = LocalDate.now()
        )

        eventManager.createEvent(event)

        activity1 = Activity(
            id = "A1",
            name = "Kotlin",
            speaker = "John",
            schedule = TimeRange(
                LocalTime.of(10, 0),
                LocalTime.of(11, 0)
            ),
            maxCapacity = 2
        )

        activity2 = Activity(
            id = "A2",
            name = "Microservices",
            speaker = "Jane",
            schedule = TimeRange(
                LocalTime.of(11, 0),
                LocalTime.of(12, 0)
            ),
            maxCapacity = 2
        )

        overlappingActivity = Activity(
            id = "A3",
            name = "Docker",
            speaker = "Mike",
            schedule = TimeRange(
                LocalTime.of(10, 30),
                LocalTime.of(11, 30)
            ),
            maxCapacity = 2
        )

        eventManager.addActivity("E1", activity1)
        eventManager.addActivity("E1", activity2)
        eventManager.addActivity("E1", overlappingActivity)

        attendee = Attendee(
            id = "AT1",
            name = "Ambrosio",
            email = "test@mail.com"
        )

        eventManager.createAttendee(attendee)
    }

    @Test
    fun `should register attendee successfully`() {

        eventManager.registerAttendee("E1", "A1", "AT1")

        val schedule =
            eventManager.getAttendeeSchedule("AT1")

        assertEquals(1, schedule.size)
        assertEquals("A1", schedule.first().id)
    }

    @Test
    fun `should prevent overlapping activity registration`() {

        eventManager.registerAttendee("E1", "A1", "AT1")

        val exception = assertThrows(IllegalStateException::class.java) {

            eventManager.registerAttendee("E1", "A3", "AT1")

        }

        assertEquals(
            "Schedule conflict detected",
            exception.message
        )
    }

    @Test
    fun `should enforce max capacity`() {

        val attendee2 = Attendee("AT2", "User2", "user2@mail.com")
        val attendee3 = Attendee("AT3", "User3", "user3@mail.com")

        eventManager.createAttendee(attendee2)
        eventManager.createAttendee(attendee3)

        eventManager.registerAttendee("E1", "A1", "AT1")
        eventManager.registerAttendee("E1", "A1", "AT2")

        val exception = assertThrows(IllegalStateException::class.java) {

            eventManager.registerAttendee("E1", "A1", "AT3")

        }

        assertEquals(
            "Activity is full",
            exception.message
        )
    }

    @Test
    fun `should return schedule ordered by time`() {

        eventManager.registerAttendee("E1", "A2", "AT1")
        eventManager.registerAttendee("E1", "A1", "AT1")

        val schedule =
            eventManager.getAttendeeSchedule("AT1")

        assertEquals("A1", schedule[0].id)
        assertEquals("A2", schedule[1].id)
    }

    @Test
    fun `should return activity attendees`() {

        eventManager.registerAttendee("E1", "A1", "AT1")

        val attendees =
            eventManager.getActivityAttendees("E1", "A1")

        assertTrue(attendees.contains("AT1"))
        assertEquals(1, attendees.size)
    }
}
