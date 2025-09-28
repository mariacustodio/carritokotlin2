package app.util

import app.Config
import java.io.File
import java.io.FileWriter
import java.io.PrintWriter
import java.io.StringWriter
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

object Logger {
    private val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
    private val logFile: File by lazy {
        val dir = File(Config.LOG_DIR)
        if (!dir.exists()) dir.mkdirs()
        File(dir, Config.LOG_FILE)
    }

    @Synchronized fun info(msg: String) = write("INFO", msg)
    @Synchronized fun warn(msg: String) = write("WARN", msg)
    @Synchronized fun error(msg: String, t: Throwable? = null) {
        write("ERROR", msg)
        if (t != null) appendStacktrace(t)
    }

    private fun write(level: String, msg: String) {
        val now = LocalDateTime.now().format(formatter)
        val line = "[$now][$level] $msg"
        PrintWriter(FileWriter(logFile, true)).use { out -> out.println(line) }
    }

    private fun appendStacktrace(t: Throwable) {
        val sw = StringWriter()
        t.printStackTrace(PrintWriter(sw))
        PrintWriter(FileWriter(logFile, true)).use { out -> out.println(sw.toString()) }
    }
}
