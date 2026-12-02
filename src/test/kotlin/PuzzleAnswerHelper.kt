import java.io.File
import java.util.*

object PuzzleAnswerHelper {

    private val properties = Properties().apply {
        val file = File(".local/puzzle-answers.properties")

        if (file.exists()) {
            file.inputStream().use { load(it) }
        }
    }

    fun get(year: Int, day: Int, part: String): Long? =
        properties.getProperty("$year.$day.part$part")?.toLongOrNull()
}