import aoc.AocResult
import aoc.AocRunner

fun main(args: Array<String>) {
    require(args.size >= 2) {
        "Usage: <year> <day>"
    }

    val year = args[0].toInt()
    val day = args[1].toInt()
    val solve = getSolveFunction(year, day)
    AocRunner.run(year, day, solve)
}

private fun getSolveFunction(year: Int, day: Int): (List<String>, List<String>) -> AocResult {
    val className = "year$year.Day${day}Kt"
    val method = Class.forName(className).getMethod("day$day", List::class.java, List::class.java)

    return { input, additionalInput -> method.invoke(null, input, additionalInput) as AocResult }
}