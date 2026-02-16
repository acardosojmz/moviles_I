package hotel

class SeasonalPriceCalculator(
    private val discountPolicy: DiscountPolicy
) : PriceCalculator {

    override fun calculate(reservation: Reservation): Double {

        val base = reservation.room.pricePerNight *
                reservation.dateRange.nights()

        return discountPolicy.apply(base, reservation)
    }
}
