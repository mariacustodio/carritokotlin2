package domain.models

class Inventory(initial: List<Product>) {
    private val products = initial.associateBy { it.id }.toMutableMap()

    fun all(): List<Product> = products.values.sortedBy { it.id }
    fun get(id: Int): Product? = products[id]
    fun hasStock(id: Int, qty: Int): Boolean =
        products[id]?.stock?.let { it >= qty } == true

    fun decrease(id: Int, qty: Int) { products[id]?.let { it.stock -= qty } }
    fun increase(id: Int, qty: Int) { products[id]?.let { it.stock += qty } }
}
