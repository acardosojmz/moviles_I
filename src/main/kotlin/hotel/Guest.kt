package hotel

data class Guest(
    val name: String,
    val dni: String
) {
    private val reservations = mutableListOf<Reservation>()

    fun addReservation(reservation: Reservation) {
        reservations.add(reservation)
    }

    fun removeReservation(reservation: Reservation) {
        reservations.remove(reservation)
    }

    fun getReservationHistory(): List<Reservation> =
        reservations.toList()
}
