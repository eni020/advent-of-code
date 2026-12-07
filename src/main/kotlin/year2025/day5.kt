package year2025

import aoc.AocResult
import kotlin.math.max
import kotlin.math.min

fun day5(input: List<String>, additionalInput: List<String>): AocResult {
    val result = AocResult()

    var partOneCount = 0L

    var afterBlankLine = false
    val ranges = mutableListOf<LongRange>()
    input.forEach { line ->
        if (afterBlankLine) {
            if (ranges.any { r -> line.toLong() in r }) {
                partOneCount++
            }
        } else if (line == "") {
            afterBlankLine = true
        } else {
            ranges.add(line.substringBefore('-').toLong()..line.substringAfter('-').toLong())
        }
    }

    val uniqueRanges = mutableListOf<LongRange>()
    for (idx in ranges.indices) {
        var range = ranges[idx]
        var urIdx = 0
        while (urIdx in uniqueRanges.indices) {
            val uniqueRange = uniqueRanges[urIdx]
            if (listOf(range.first, range.last).any { it in uniqueRange }
                || listOf(uniqueRange.first, uniqueRange.last).any { it in range }) {
                range = min(range.first, uniqueRange.first)..max(range.last, uniqueRange.last)
                uniqueRanges.remove(uniqueRange)
            } else {
                urIdx++
            }
        }
        uniqueRanges.add(range)
    }

    result.partOne = partOneCount.toString()
    result.partTwo = uniqueRanges.sumOf { it.last - it.first + 1 }.toString()

    return result
}
