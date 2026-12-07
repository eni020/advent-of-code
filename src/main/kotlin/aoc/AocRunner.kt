package aoc

import java.io.File
import kotlin.time.measureTime

object AocRunner {

    fun run(
        year: Int,
        day: Int,
        solve: (List<String>, List<String>) -> AocResult
    ) {
        val inputFile = File(
            "src/main/resources/year$year/day$day.txt"
        )
        val additionalInputFile = File(
            "src/main/resources/year$year/day${day}_additional.txt"
        )
        val additionalInput = if (additionalInputFile.canRead()) additionalInputFile.readLines() else emptyList()

        require(inputFile.exists()) {
            "Input file not found: ${inputFile.path}"
        }

        lateinit var result: AocResult

        val executionTime = measureTime {
            result = solve(inputFile.readLines(), additionalInput)
        }

        println()
        println("Advent of Code $year - Day $day")
        println("--------------------------------")
        println("Part One: ${result.partOne}")
        println("Part Two: ${result.partTwo}")
        println("--------------------------------")
        println("Execution time: $executionTime")
    }
}