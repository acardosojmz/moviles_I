package hotel

class NoDiscountPolicy : DiscountPolicy {

    override fun apply(
        basePrice: Double,
        reservation: Reservation
    ): Double = basePrice
}
