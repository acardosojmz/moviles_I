package hotel

import java.time.Month

//--- Descuento en temporada baja
class LowSeasonDiscountPolicy : DiscountPolicy {

    override fun apply(
        basePrice: Double,
        reservation: Reservation
    ): Double {

        val month = reservation.dateRange.checkIn.month

        return if (month in listOf(Month.MAY, Month.JUNE, Month.SEPTEMBER)) {
            basePrice * 0.8
        } else {
            basePrice
        }
    }
}
