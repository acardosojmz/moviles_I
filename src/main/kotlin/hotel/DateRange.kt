package hotel

import java.time.LocalDate
import java.time.temporal.ChronoUnit

data class DateRange(
    val checkIn: LocalDate,
    val checkOut: LocalDate
) {
    init {
        require(checkOut.isAfter(checkIn)) {
            "Check-out must be after check-in"
        }
    }

    fun overlaps(other: DateRange): Boolean {
        return checkIn < other.checkOut && other.checkIn < checkOut
    }

    fun nights(): Long =
        ChronoUnit.DAYS.between(checkIn, checkOut)
}
