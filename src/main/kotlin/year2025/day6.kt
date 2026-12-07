package year2025

import aoc.AocResult

fun day6(input: List<String>, additionalInput: List<String>): AocResult {
    val result = AocResult()

    var partOneSum = 0L
    var partTwoSum = 0L

    val problems = mutableListOf<MutableList<Long>>()
    val inputLines = input.toMutableList()

    for (line in inputLines) {
        val elements = line.split(' ').map { it.trim() }.filter { it.isNotBlank() }
        for (idx in elements.indices) {
            problems.add(mutableListOf())
            val element = elements[idx]
            val num = element.toLongOrNull()
            if (num != null) {
                problems[idx].add(num)
            } else {
                partOneSum += handleOperation(problems[idx], element)
            }
        }
    }

    val operandLine = inputLines.last()
    inputLines.remove(operandLine)
    var previousPosition = -1
    for (idx in operandLine.indices.reversed()) {
        if (operandLine[idx] != ' ') {
            val nums = mutableListOf<String>()
            inputLines.forEach { line ->
                val endIdx = if (previousPosition == -1) line.length else previousPosition
                val linePart = line.substring(idx, endIdx)
                for (cIdx in linePart.indices) {
                    val char = linePart[cIdx].toString().trim()
                    if (nums.size <= cIdx) {
                        nums.add(char)
                    } else {
                        nums[cIdx] += char
                    }
                }
            }
            partTwoSum += handleOperation(
                nums.filter { it.isNotBlank() }.map { it.toLong() },
                operandLine[idx].toString()
            )
            previousPosition = idx
        }
    }

    result.partOne = partOneSum.toString()
    result.partTwo = partTwoSum.toString()

    return result
}

fun handleOperation(nums: List<Long>, operand: String): Long {
    if (operand == "+") {
        return nums.sum()
    } else if (operand == "*") {
        return nums.reduce { acc, num -> acc * num }
    }
    return 0
}