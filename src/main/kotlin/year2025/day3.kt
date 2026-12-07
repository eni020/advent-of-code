package year2025

import aoc.AocResult
import kotlin.math.max

fun day3(input: List<String>, additionalInput: List<String>): AocResult {
    val result = AocResult()

    var partOneSum = 0L
    var partTwoSum = 0L

    input.forEach { line ->
        partOneSum += getLargestJoltage(line, 2)
        partTwoSum += getLargestJoltage(line, 12)
    }

    result.partOne = partOneSum.toString()
    result.partTwo = partTwoSum.toString()

    return result
}

private fun getLargestJoltage(line: String, joltageLength: Int): Long {
    var maxJoltage: MutableList<Int> = mutableListOf(line[0].toString().toInt())
    val offCount = line.length - joltageLength
    for (lineIdx in 1..<line.length) {
        val actDigit = line[lineIdx].toString().toInt()

        if (maxJoltage.size < joltageLength) {
            maxJoltage.add(actDigit)
        }
        val startIdx = max(lineIdx - offCount, 0)
        for (joltageIdx in startIdx..<maxJoltage.size) {
            if (maxJoltage[joltageIdx] < actDigit) {
                maxJoltage[joltageIdx] = actDigit
                maxJoltage = maxJoltage.take(joltageIdx + 1).toMutableList()
                break
            }
        }
    }

    return maxJoltage.joinToString("").toLong()
}
