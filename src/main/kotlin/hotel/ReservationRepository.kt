package hotel

interface ReservationRepository {
    fun save(reservation: Reservation)
    fun delete(reservation: Reservation)
    fun findByRoom(room: Room): List<Reservation>
    fun findAll(): List<Reservation>
}


