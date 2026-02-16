package hotel

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import java.time.LocalDate

class HotelTest {

    private lateinit var repository: ReservationRepository
    private lateinit var availabilityService: AvailabilityService
    private lateinit var hotel: Hotel
    private lateinit var room: Room

    @BeforeEach
    fun setup() {

        room = Room(1, RoomType.STANDARD, 100.0)

        repository = InMemoryReservationRepository()
        availabilityService = AvailabilityService(repository)

        val priceCalculator = FixedPriceCalculator(500.0)

        hotel = Hotel(
            rooms = listOf(room),
            reservationRepository = repository,
            availabilityService = availabilityService,
            priceCalculator = priceCalculator
        )
    }

    @Test
    fun `should create reservation successfully`() {

        val guest = Guest("Juan", "123")

        val range = DateRange(
            LocalDate.of(2026, 2, 10),
            LocalDate.of(2026, 2, 15)
        )

        val reservation = hotel.makeReservation(1, guest, range)

        assertNotNull(reservation)
        assertEquals(1, repository.findAll().size)
        assertEquals(1, guest.getReservationHistory().size)
    }

    @Test
    fun `should throw exception when room does not exist`() {

        val guest = Guest("Juan", "123")

        val range = DateRange(
            LocalDate.of(2026, 2, 10),
            LocalDate.of(2026, 2, 15)
        )

        assertThrows(IllegalArgumentException::class.java) {
            hotel.makeReservation(99, guest, range)
        }
    }

    @Test
    fun `should throw exception when room is not available`() {

        val guest1 = Guest("Juan", "123")
        val guest2 = Guest("Pedro", "456")

        val range = DateRange(
            LocalDate.of(2026, 2, 10),
            LocalDate.of(2026, 2, 15)
        )

        hotel.makeReservation(1, guest1, range)

        assertThrows(IllegalStateException::class.java) {
            hotel.makeReservation(1, guest2, range)
        }
    }

    @Test
    fun `should cancel reservation correctly`() {

        val guest = Guest("Juan", "123")

        val range = DateRange(
            LocalDate.of(2026, 2, 10),
            LocalDate.of(2026, 2, 15)
        )

        val reservation = hotel.makeReservation(1, guest, range)

        hotel.cancelReservation(reservation)

        assertEquals(0, repository.findAll().size)
        assertEquals(0, guest.getReservationHistory().size)
    }

    @Test
    fun `should calculate reservation cost`() {

        val guest = Guest("Juan", "123")

        val range = DateRange(
            LocalDate.of(2026, 2, 10),
            LocalDate.of(2026, 2, 15)
        )

        val reservation = hotel.makeReservation(1, guest, range)

        val cost = hotel.calculateReservationCost(reservation)

        assertEquals(500.0, cost)
    }
}
