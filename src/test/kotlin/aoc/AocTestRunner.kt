package aoc

import PuzzleAnswerHelper
import java.io.File
import kotlin.test.assertTrue
import kotlin.time.measureTime

object AocTestRunner {

    fun runOnSample(
        year: Int,
        day: Int,
        solve: (List<String>, List<String>) -> AocResult,
        expectedPartOne: String?,
        expectedPartTwo: String?,
        sharedSample: Boolean,
        hasAdditionalInput: Boolean,
    ) {

        println()
        println("Advent of Code $year - Day $day (sample)")

        val additionalInput = if (hasAdditionalInput) {
            readSample(year, "day${day}_additional.txt") ?: error("Additional input not found")
        } else {
            emptyList()
        }

        if (sharedSample) {
            val sharedSample = readSample(year, "day$day.txt") ?: error("Sample file not found")
            execute(sharedSample, additionalInput, solve, expectedPartOne, expectedPartTwo)
        } else {
            if (expectedPartOne != null) {
                val sample = readSample(year, "day${day}_part_one.txt")
                    ?: error("Part One sample not found for $year Day $day")

                execute(sample, additionalInput, solve, expectedPartOne, null)
            }

            if (expectedPartTwo != null) {
                val sample = readSample(year, "day${day}_part_two.txt")
                    ?: error("Part Two sample not found for $year Day $day")

                execute(sample, additionalInput, solve, null, expectedPartTwo)
            }
        }
    }

    fun runOnInput(
        year: Int,
        day: Int,
        solve: (List<String>, List<String>) -> AocResult,
        hasAdditionalInput: Boolean,
    ) {
        val resourcePath = "/year$year/day$day.txt"

        val input = File("src/main/resources$resourcePath")
                .takeIf { it.exists() }
                ?.readLines()
                ?: error("Input file not found: $resourcePath")

        val expectedPartOne = PuzzleAnswerHelper.get(year, day, "One")

        val expectedPartTwo = PuzzleAnswerHelper.get(year, day, "Two")

        println()
        if (expectedPartOne != null || expectedPartTwo != null) {
            println("Advent of Code $year - Day $day (input)")
            val additionalInput = if (hasAdditionalInput) {
                val additionalInputResourcePath = "/year$year/day${day}_additional.txt"
                File("src/main/resources$additionalInputResourcePath")
                    .takeIf { it.exists() }
                    ?.readLines()
                    ?: error("Input file not found: $additionalInputResourcePath")
            } else {
                emptyList()
            }
            execute(input, additionalInput, solve, expectedPartOne, expectedPartTwo)
        } else {
            println("Skipped: Advent of Code $year - Day $day (input)")
        }

    }

    private fun readSample(year: Int, filename: String): List<String>? {
        val resourcePath = "/year$year/$filename"

        return AocTestRunner::class.java
            .getResourceAsStream(resourcePath)
            ?.bufferedReader()
            ?.use { it.readLines() }
    }

    private fun execute(
        input: List<String>,
        additionalInput: List<String>,
        solve: (List<String>, List<String>) -> AocResult,
        expectedPartOne: Any?,
        expectedPartTwo: Any?
    ) {
        lateinit var result: AocResult

        val executionTime = measureTime {
            result =  solve(input, additionalInput)
        }

        println("--------------------------------")
        if (expectedPartOne != null) {
            println("Part One: ${result.partOne} (expected: $expectedPartOne)")
        }
        if (expectedPartTwo != null) {
            println("Part Two: ${result.partTwo} (expected: $expectedPartTwo)")
        }
        println("--------------------------------")
        println("Execution time: $executionTime")

        if (expectedPartOne != null) {
            assertTrue(expectedPartOne == result.partOne, "Part One failed")
        }
        if (expectedPartTwo != null) {
            assertTrue(expectedPartTwo == result.partTwo, "Part Two failed")
        }
    }
}