import java.io.File
import java.util.*

object PuzzleAnswerHelper {

    private val properties = Properties().apply {
        val file = File(".local/puzzle-answers.properties")

        if (file.exists()) {
            file.inputStream().use { load(it) }
        }
    }

    fun get(year: Int, day: Int, part: String): String? {
        val property = properties.getProperty("$year.$day.part$part")
        return if(property != "null") property else null
    }
}