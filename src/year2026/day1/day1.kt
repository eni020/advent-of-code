package year2026.day1

import java.io.File
import kotlin.time.measureTime

fun main() {
    val timeTaken = measureTime {
        var resultPartOne: Long
        var resultPartTwo: Long

        val containers = File("src/year2026/day1/input1.txt").readLines().map { it.toLong() }
        val orderedContainers =
            containers.groupingBy { it }.eachCount().entries.sortedByDescending { (_, count) -> count }.map { it.key }
        resultPartOne = orderedContainers.subList(0, 3).reduce { acc, num -> acc * num }
        resultPartTwo = orderedContainers
            .subList(orderedContainers.size - 3, orderedContainers.size)
            .reduce { acc, num -> acc * num }

        println("Answer for Part One: $resultPartOne")
        println("Answer for Part Two: $resultPartTwo")
    }
    println(timeTaken)
}