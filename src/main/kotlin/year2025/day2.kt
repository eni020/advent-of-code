package year2025

import aoc.AocResult
import kotlin.math.max
import kotlin.math.min

fun day2(input: List<String>, additionalInput: List<String>): AocResult {
    val result = AocResult()

    var partOneSum = 0L
    var partTwoSum = 0L

    val ranges: List<LongRange> =
        input[0].split(',')
            .map { s -> s.substringBefore('-').toLong()..s.substringAfter('-').toLong() }
    ranges.forEach { range ->
        val first = range.first
        val last = range.last
        var numStartRange = getFirstPart(first)..getFirstPart(last)
        if (numStartRange.first > numStartRange.last) {
            numStartRange = numStartRange.first..numStartRange.last * 10
        }

        val invalidIds: MutableSet<Long> = mutableSetOf()
        val numParts: MutableSet<String> = mutableSetOf()
        for (numStart in numStartRange) {
            val numPartString = numStart.toString()
            for (endIdx in numPartString.length downTo 1) {
                val numPart = numPartString.substring(0, endIdx)
                if (numParts.contains(numPart)) {
                    break
                }
                numParts.add(numPart)
                val repeat = min(max(first.toString().length / endIdx, 2), last.toString().length)
                if (repeat < 2) {
                    break
                }
                var numString = numPart.repeat(repeat)

                if (numString.toLong() < first) {
                    numString += numPart
                }

                val num = numString.toLong()
                if (num in range) {
                    if (numString == numPart + numPart) {
                        partOneSum += num
                    }
                    invalidIds.add(num)
                }
            }
        }

        partTwoSum += invalidIds.sum()
    }

    result.partOne = partOneSum.toString()
    result.partTwo = partTwoSum.toString()

    return result
}

private fun getFirstPart(num: Long): Long {
    val numString = num.toString()
    val halfLength = numString.length / 2
    val endIndex = if (halfLength != 0) halfLength else 1
    return numString.substring(0, endIndex).toLong()
}
