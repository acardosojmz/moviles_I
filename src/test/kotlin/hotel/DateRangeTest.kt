package hotel

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import java.time.LocalDate

class DateRangeTest {

    @Test
    fun `should calculate correct number of nights`() {
        val range = DateRange(
            LocalDate.of(2026, 2, 10),
            LocalDate.of(2026, 2, 15)
        )

        assertEquals(5, range.nights())
    }

    @Test
    fun `should detect overlapping ranges`() {
        val r1 = DateRange(
            LocalDate.of(2026, 2, 10),
            LocalDate.of(2026, 2, 15)
        )

        val r2 = DateRange(
            LocalDate.of(2026, 2, 14),
            LocalDate.of(2026, 2, 20)
        )

        assertTrue(r1.overlaps(r2))
    }

    @Test
    fun `should detect non overlapping ranges`() {
        val r1 = DateRange(
            LocalDate.of(2026, 2, 1),
            LocalDate.of(2026, 2, 5)
        )

        val r2 = DateRange(
            LocalDate.of(2026, 2, 6),
            LocalDate.of(2026, 2, 10)
        )

        assertFalse(r1.overlaps(r2))
    }
}
