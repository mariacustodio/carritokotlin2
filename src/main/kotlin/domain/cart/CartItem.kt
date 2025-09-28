package domain.cart

data class CartItem(
    val productId: Int,
    var name: String,
    var unitPrice: Double,
    var qty: Int
) {
    fun lineTotal(): Double = unitPrice * qty
}
