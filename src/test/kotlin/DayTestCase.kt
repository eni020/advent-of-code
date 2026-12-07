import aoc.AocResult

data class DayTestCase(
    val day: Int,
    val expectedPartOne: String?,
    val expectedPartTwo: String?,
    val solve: (List<String>, List<String>) -> AocResult,
    val sharedSample: Boolean = true,
    val hasAdditionalInput: Boolean = false,
)