package year2024

import aoc.AocResult
import common.BaseNRangeUtil

fun day7(input: List<String>, additionalInput: List<String>): AocResult {
    val result = AocResult()

    var resultPartOne = 0L
    var resultPartTwo = 0L

    val equations = input.map { line ->
        val splitLine = line.split(": ")
        splitLine[0].trim().toLong() to splitLine[1].split(" ").map { it.toLong() }
    }

    for (equation in equations) {
        val testResult = equation.first
        val operands = equation.second
        val operatorCount = operands.size - 1
        for (operatorSequence in BaseNRangeUtil.getBaseNRange(2, operatorCount)) {
            val result = handleOperator(operatorSequence, operands)

            if (result == testResult) {
                resultPartOne += testResult
                break
            }
        }

        for (operatorSequence in BaseNRangeUtil.getBaseNRange(3, operatorCount)) {
            val result = handleOperator(operatorSequence, operands)

            if (result == testResult) {
                resultPartTwo += testResult
                break
            }
        }
    }

    result.partOne = resultPartOne.toString()
    result.partTwo = resultPartTwo.toString()

    return result
}

private fun handleOperator(
    operators: String,
    operands: List<Long>
): Long {
    var result = operands[0]
    for (operator in operators.withIndex()) {
        val actOperand = operands[operator.index + 1]
        when (operator.value) {
            '0' -> { result += actOperand }
            '1' -> { result *= actOperand }
            '2' -> { result = (result.toString() + actOperand.toString()).toLong() }
        }
    }
    return result
}


