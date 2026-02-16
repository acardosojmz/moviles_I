package events.domain.model

import java.time.LocalTime

data class TimeRange(
    val start: LocalTime,
    val end: LocalTime
) {

    init {
        require(end.isAfter(start)) {
            "End time must be after start time"
        }
    }

    fun overlaps(other: TimeRange): Boolean {
        return start < other.end && end > other.start
    }

}