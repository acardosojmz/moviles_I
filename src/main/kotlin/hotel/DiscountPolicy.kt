package hotel

interface DiscountPolicy {
    fun apply(basePrice: Double, reservation: Reservation): Double
}
