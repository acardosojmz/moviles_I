package hotel


data class Reservation(
    val room: Room,
    val guest: Guest,
    val dateRange: DateRange
) {
    fun total(calculator: PriceCalculator): Double =
        calculator.calculate(this)
}
