package hotel

class InMemoryReservationRepository : ReservationRepository {

    private val reservations = mutableListOf<Reservation>()

    override fun save(reservation: Reservation) {
        reservations.add(reservation)
    }

    override fun delete(reservation: Reservation) {
        reservations.remove(reservation)
    }

    override fun findByRoom(room: Room): List<Reservation> =
        reservations.filter { it.room.number == room.number }

    override fun findAll(): List<Reservation> =
        reservations.toList()
}
