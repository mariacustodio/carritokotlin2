package billing

import app.Config
import domain.cart.Cart

data class InvoiceLine(
    val name: String,
    val qty: Int,
    val unitPrice: Double,
    val lineTotal: Double
)

data class Invoice(
    val lines: List<InvoiceLine>,
    val subtotal: Double,
    val taxRate: Double,
    val tax: Double,
    val grandTotal: Double
) {
    fun render(): String {
        val sb = StringBuilder()
        sb.appendLine("==== FACTURA ====")
        lines.forEach {
            sb.appendLine("- ${it.name} x${it.qty} @ ${"%.2f".format(it.unitPrice)} = ${"%.2f".format(it.lineTotal)}")
        }
        sb.appendLine("Subtotal: ${"%.2f".format(subtotal)}")
        sb.appendLine("Impuesto (${(taxRate*100).toInt()}%): ${"%.2f".format(tax)}")
        sb.appendLine("TOTAL: ${"%.2f".format(grandTotal)}")
        return sb.toString()
    }

    companion object {
        fun fromCart(cart: Cart): Invoice {
            val lines = cart.all().map { InvoiceLine(it.name, it.qty, it.unitPrice, it.lineTotal()) }
            val subtotal = lines.sumOf { it.lineTotal }
            val tax = subtotal * Config.TAX_RATE
            val grand = subtotal + tax
            return Invoice(lines, subtotal, Config.TAX_RATE, tax, grand)
        }
    }
}
