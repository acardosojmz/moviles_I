package hotel

interface PriceCalculator {
    fun calculate(reservation: Reservation): Double
}
