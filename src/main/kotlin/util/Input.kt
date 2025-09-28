package app.util

object Input {
    fun readInt(prompt: String, min: Int? = null, max: Int? = null): Int {
        while (true) {
            print(prompt)
            val line = readlnOrNull()?.trim()
            try {
                val value = line?.toInt() ?: throw NumberFormatException()
                if (min != null && value < min) throw IllegalArgumentException("Debe ser ≥ $min")
                if (max != null && value > max) throw IllegalArgumentException("Debe ser ≤ $max")
                return value
            } catch (t: Throwable) {
                Logger.warn("Entrada inválida: '$line' → ${t.message}")
                println("Entrada inválida. Inténtalo de nuevo.")
            }
        }
    }

    fun readNonEmpty(prompt: String): String {
        while (true) {
            print(prompt)
            val line = readlnOrNull()?.trim()
            if (!line.isNullOrEmpty()) return line
            Logger.warn("Cadena vacía en entrada")
            println("No puede estar vacío. Inténtalo de nuevo.")
        }
    }
}
