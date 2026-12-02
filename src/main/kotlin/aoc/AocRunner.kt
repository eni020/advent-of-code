package aoc

import java.io.File
import kotlin.time.measureTime

object AocRunner {

    fun run(
        year: Int,
        day: Int,
        solve: (List<String>) -> AocResult
    ) {
        val inputFile = File(
            "src/main/resources/year$year/day$day.txt"
        )

        require(inputFile.exists()) {
            "Input file not found: ${inputFile.path}"
        }

        lateinit var result: AocResult

        val executionTime = measureTime {
            result = solve(inputFile.readLines())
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