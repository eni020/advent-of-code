import aoc.AocResult

data class DayTestCase(
    val day: Int,
    val expectedPartOne: Any?,
    val expectedPartTwo: Any?,
    val solve: (List<String>) -> AocResult,
    val sharedSample: Boolean = true,
)