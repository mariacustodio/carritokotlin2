import app.util.Input
import app.util.Logger
import billing.Invoice
import billing.InvoiceWriter
import domain.cart.Cart
import domain.cart.CartItem
import domain.models.Inventory
import domain.models.Product

fun main() {
    val inventory = Inventory(
        listOf(
            Product(1, "Café 250g", 3.50, 10),
            Product(2, "Té verde", 2.25, 8),
            Product(3, "Galletas", 1.75, 15)
        )
    )
    val cart = Cart()
    Logger.info("Aplicación iniciada")

    loop@ while (true) {
        println("\n=== MENÚ ===")
        println("1) Ver productos")
        println("2) Agregar al carrito")
        println("3) Eliminar del carrito")
        println("4) Ver carrito")
        println("5) Facturar")
        println("0) Salir")

        when (Input.readInt("Elige opción: ", 0, 5)) {
            1 -> {
                println("\nID  Nombre            Precio  Stock")
                inventory.all().forEach { p ->
                    println(
                        "${p.id.toString().padEnd(3)} " +
                                "${p.name.padEnd(16)} " +
                                "${"%.2f".format(p.price).padEnd(7)} ${p.stock}"
                    )
                }
            }

            2 -> {
                val id = Input.readInt("ID del producto: ")
                val qty = Input.readInt("Cantidad: ", 1)
                val p = inventory.get(id)
                if (p == null) {
                    println("No existe ese producto")
                    Logger.warn("ID inexistente: $id")
                } else if (!inventory.hasStock(id, qty)) {
                    println("No hay stock suficiente")
                    Logger.warn("Sin stock: id=$id qty=$qty")
                } else {
                    cart.add(CartItem(p.id, p.name, p.price, qty))
                    println("Agregado al carrito: ${p.name} x$qty")
                }
            }

            3 -> {
                val id = Input.readInt("ID a eliminar del carrito: ")
                cart.remove(id)
                println("Eliminado del carrito (si existía)")
            }

            4 -> {
                if (cart.isEmpty()) {
                    println("Carrito vacío")
                } else {
                    println("\nCarrito:")
                    cart.all().forEach { i ->
                        println("- ${i.name} x${i.qty} @ ${"%.2f".format(i.unitPrice)} = ${"%.2f".format(i.lineTotal())}")
                    }
                    println("Total parcial: ${"%.2f".format(cart.total())}")
                }
            }

            5 -> {
                if (cart.isEmpty()) {
                    println("Carrito vacío"); continue@loop
                }
                val invoice = Invoice.fromCart(cart)
                println("\n" + invoice.render())

                // Guardar factura a archivo
                val saved = InvoiceWriter.save(invoice)
                println("Factura guardada en: ${saved.absolutePath}")

                // Actualiza inventario
                cart.all().forEach { inventory.decrease(it.productId, it.qty) }
                Logger.info("Compra confirmada. Total=${invoice.grandTotal} | Archivo=${saved.absolutePath}")

                // Limpia carrito; el usuario puede seguir comprando
                cart.clear()
                println("Gracias por su compra. Puede seguir comprando.")
            }

            0 -> {
                println("¡Adiós!")
                Logger.info("Aplicación finalizada")
                break@loop
            }
        }
    }
}
