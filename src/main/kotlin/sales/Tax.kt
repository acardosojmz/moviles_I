package sales

interface Tax {
    fun appliesTo(item: OrderItemDraft): Boolean
    fun calculate(item: OrderItemDraft,  baseAmount: Double): Double
}

