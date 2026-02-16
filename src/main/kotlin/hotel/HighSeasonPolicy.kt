package hotel

import java.time.Month

class HighSeasonPolicy : DiscountPolicy {

    override fun apply(
        basePrice: Double,
        reservation: Reservation
    ): Double {

        val month = reservation.dateRange.checkIn.month

        return if (month in listOf(Month.DECEMBER, Month.JANUARY, Month.JULY)) {
            basePrice * 1.25
        } else {
            basePrice
        }
    }
}
