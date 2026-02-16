import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import sales.CheckoutUseCase
import sales.Customer
import sales.IvaTax
import sales.OrderItemDraft
import sales.OrderPricingService
import sales.OrderRepositoryInMemory
import sales.Product
import sales.ProductRepositoryInMemory


class CheckoutUseCaseTest {

    private lateinit var productRepository: ProductRepositoryInMemory
    private lateinit var orderRepository: OrderRepositoryInMemory
    private lateinit var pricingService: OrderPricingService
    private lateinit var checkout: CheckoutUseCase

    @BeforeEach
    fun setup() {
        productRepository = ProductRepositoryInMemory()
        orderRepository = OrderRepositoryInMemory()

        pricingService = OrderPricingService(
            taxes = listOf(IvaTax()),
            promotions = emptyList()
        )

        checkout = CheckoutUseCase(
            productRepository = productRepository,
            orderRepository = orderRepository,
            pricingService = pricingService
        )

        productRepository.save(
            Product(
                code = "P1",
                description = "Laptop",
                category = "ELECTRONICS",
                price = 1000.0,
                stock = 5
            )
        )
    }

    @Test
    fun `should create order and reduce stock when stock is sufficient`() {
        val customer = Customer("1", "Juan", "juan@mail.com")

        val items = listOf(
            OrderItemDraft(
                productCode = "P1",
                productName = "Laptop",
                category = "ELECTRONICS",
                unitPrice = 1000.0,
                quantity = 2,
                taxable = true
            )
        )

        // Act
        checkout.checkout(customer, items)

        // Assert - order created
        assertEquals(1, orderRepository.findAll().size)

        // Assert - stock reduced
        val updatedProduct = productRepository.findByCode("P1")!!
        assertEquals(3, updatedProduct.stock)
    }

    @Test
    fun `should fail checkout and not create order when stock is insufficient`() {
        val customer = Customer("1", "Juan", "juan@mail.com")

        val items = listOf(
            OrderItemDraft(
                productCode = "P1",
                productName = "Laptop",
                category = "ELECTRONICS",
                unitPrice = 1000.0,
                quantity = 10,
                taxable = true
            )
        )

        // Act + Assert
        assertThrows<IllegalStateException> {
            checkout.checkout(customer, items)
        }

        // Assert - no order created
        assertEquals(0, orderRepository.findAll().size)

        // Assert - stock unchanged
        val product = productRepository.findByCode("P1")!!
        assertEquals(5, product.stock)
    }

    @Test
    fun `should reduce stock correctly`() {
        val product = Product(
            code = "P2",
            description = "Monitor",
            category = "ELECTRONICS",
            price = 500.0,
            stock = 10
        )

        productRepository.save(product)

        // Act
        checkout.reduceStock("P2", 3)

        // Assert
        val updated = productRepository.findByCode("P2")!!
        assertEquals(7, updated.stock)
    }
}
