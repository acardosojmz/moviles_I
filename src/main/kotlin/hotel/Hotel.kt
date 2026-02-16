package hotel

class Hotel(
    private val rooms: List<Room>,
    private val reservationRepository: ReservationRepository,
    private val availabilityService: AvailabilityService,
    private val priceCalculator: PriceCalculator
) {

    fun makeReservation(
        roomNumber: Int,
        guest: Guest,
        dateRange: DateRange
    ): Reservation {

        val room = rooms.find { it.number == roomNumber }
            ?: throw IllegalArgumentException("Room not found")

        if (!availabilityService.isRoomAvailable(room, dateRange)) {
            throw IllegalStateException("Room not available for selected dates")
        }

        val reservation = Reservation(room, guest, dateRange)

        reservationRepository.save(reservation)
        guest.addReservation(reservation)

        return reservation
    }

    fun cancelReservation(reservation: Reservation) {
        reservationRepository.delete(reservation)
        reservation.guest.removeReservation(reservation)
    }

    fun calculateReservationCost(reservation: Reservation): Double {
        return priceCalculator.calculate(reservation)
    }
}
