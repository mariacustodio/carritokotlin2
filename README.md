# Carrito de Compras en Kotlin (Consola)

## Cómo ejecutar
1. Abrir el proyecto en IntelliJ (JDK 17).
2. Ejecutar `Main.kt` (Run ▶).
3. Menú: 1) Ver productos · 2) Agregar · 3) Eliminar · 4) Ver carrito · 5) Facturar · 0) Salir

## Configuración
- IVA: `app/Config.kt` → `TAX_RATE = 0.13`

## Salidas
- Logs: `logs/app.log`
- Facturas: `invoices/Factura-YYYYMMDD-HHMMSS.txt`

## Estructura (src/main/kotlin)
- `app/Config.kt`, `app/util/Logger.kt`, `app/util/Input.kt`
- `billing/Invoice.kt`, `billing/InvoiceWriter.kt`
- `domain/models/Product.kt`, `domain/models/Inventory.kt`
- `domain/cart/CartItem.kt`, `domain/cart/Cart.kt`
- `Main.kt`
