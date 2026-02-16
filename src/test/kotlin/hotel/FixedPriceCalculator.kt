package hotel

class FixedPriceCalculator(
    private val fixedAmount: Double
) : PriceCalculator {

    override fun calculate(reservation: Reservation): Double {
        return fixedAmount
    }
}
