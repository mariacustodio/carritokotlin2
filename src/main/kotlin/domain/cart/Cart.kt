package domain.cart

class Cart {
    private val items = linkedMapOf<Int, CartItem>()  // clave = productId

    fun add(item: CartItem) {
        val existing = items[item.productId]
        if (existing == null) items[item.productId] = item
        else existing.qty += item.qty
    }

    fun remove(productId: Int) { items.remove(productId) }
    fun clear() { items.clear() }
    fun isEmpty(): Boolean = items.isEmpty()
    fun all(): List<CartItem> = items.values.toList()
    fun total(): Double = items.values.sumOf { it.lineTotal() }
}
