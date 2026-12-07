package year2025

import aoc.AocResult

fun day7(input: List<String>, additionalInput: List<String>): AocResult {
    val result = AocResult()

    var partOneCount = 0L

    val grid = input.map { it.toList() }.toMutableList()

    var visitedInPreviousLine = mapOf(grid[0].indexOf('S') to 1.toLong())
    for (rowIdx in 1..grid.lastIndex) {
        if (grid[rowIdx].distinct().size == 1) {
            continue
        }
        val visitedInActLine = mutableMapOf<Int, Long>()
        val splitters = mutableSetOf<Int>()
        for (column in visitedInPreviousLine.keys) {
            val cnt = visitedInPreviousLine[column]!!
            if (grid[rowIdx][column] == '^') {
                splitters.add(column)
                visitedInActLine.compute(column - 1) { _, value -> (value ?: 0) + cnt }
                visitedInActLine.compute(column + 1) { _, value -> (value ?: 0) + cnt }
            } else {
                visitedInActLine.compute(column) { _, value -> (value ?: 0) + cnt }
            }
        }
        partOneCount += splitters.size
        visitedInPreviousLine = visitedInActLine
    }

    result.partOne = partOneCount.toString()
    result.partTwo = visitedInPreviousLine.values.sum().toString()

    return result
}
