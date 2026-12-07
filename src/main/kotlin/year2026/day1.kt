package year2026

import aoc.AocResult

fun day1(input: List<String>, additionalInput: List<String>): AocResult {
    val result = AocResult()

    val containers = input.map { it.toLong() }
    val orderedContainers =
        containers.groupingBy { it }.eachCount().entries.sortedByDescending { (_, count) -> count }.map { it.key }

    result.partOne = orderedContainers.take(3).reduce { acc, num -> acc * num }.toString()
    result.partTwo = orderedContainers.takeLast(3).reduce { acc, num -> acc * num }.toString()

    return result
}