import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import sales.IepsTax
import sales.OrderItemDraft

class IepsTaxTest {

    private val ieps = IepsTax(rate = 0.08)

    @Test
    fun `should apply IEPS to alcohol products`() {
        val item = OrderItemDraft(
            productCode = "A1",
            productName = "Whisky",
            category = "ALCOHOL",
            unitPrice = 1000.0,
            quantity = 1,
            taxable = true
        )

        assertTrue(ieps.appliesTo(item))

        val tax = ieps.calculate(item, 1000.0)
        assertEquals(80.0, tax)
    }

    @Test
    fun `should not apply IEPS to non alcohol products`() {
        val item = OrderItemDraft(
            productCode = "F1",
            productName = "Pan",
            category = "FOOD",
            unitPrice = 50.0,
            quantity = 1,
            taxable = true
        )

        assertFalse(ieps.appliesTo(item))
    }
}
