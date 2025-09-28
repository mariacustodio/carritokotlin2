package billing

import java.io.File
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

object InvoiceWriter {
    private val dir = File("invoices").apply { if (!exists()) mkdirs() }
    private val fmt = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss")

    fun save(invoice: Invoice): File {
        val name = "Factura-${LocalDateTime.now().format(fmt)}.txt"
        val file = File(dir, name)
        file.writeText(invoice.render())
        return file
    }
}
