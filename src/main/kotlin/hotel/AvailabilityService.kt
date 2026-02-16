package hotel

class AvailabilityService(
    private val reservationRepository: ReservationRepository
) {

    fun isRoomAvailable(room: Room, dateRange: DateRange): Boolean {
        val existingReservations = reservationRepository.findByRoom(room)

        return existingReservations.none {
            it.dateRange.overlaps(dateRange)
        }
    }
}
