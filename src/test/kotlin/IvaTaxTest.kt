import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import sales.IvaTax
import sales.OrderItemDraft

class IvaTaxTest {

    private val iva = IvaTax()

    @Test
    fun `should apply IVA when item is taxable`() {
        val item = OrderItemDraft(
            productCode = "P1",
            productName = "Laptop",
            category = "ELECTRONICS",
            unitPrice = 1000.0,
            quantity = 1,
            taxable = true
        )

        assertTrue(iva.appliesTo(item))

        val tax = iva.calculate(item, 1000.0)
        assertEquals(160.0, tax)
    }

    @Test
    fun `should not apply IVA when item is not taxable`() {
        val item =  OrderItemDraft(
            productCode = "P2",
            productName = "Libro",
            category = "BOOKS",
            unitPrice = 500.0,
            quantity = 1,
            taxable = false
        )

        assertFalse(iva.appliesTo(item))
    }
}
