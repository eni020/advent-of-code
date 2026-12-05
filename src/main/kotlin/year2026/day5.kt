package year2026

import aoc.AocResult
import common.DecimalToBaseNConverterUtil
import kotlin.math.floor

fun day5(input: List<String>): AocResult {
    val result = AocResult()

    var partOneSum = 0L

    val buttons = input[0].split(" ").map { it.substring(1, it.length - 1) }

    val numbers = mutableSetOf(0)
    var actNumbers = setOf<Int>()
    var iterations = 0
    while (numbers.size != actNumbers.size) {
        actNumbers = numbers.toSet()
        numbers.addAll(
            actNumbers.flatMap { number -> buttons.map { press(it, number) }.filter { it < 10000 }}
        )
        iterations++
        if (iterations == 3) {
            partOneSum = numbers.sum().toLong()
        }
    }

    println(partOneSum)


    result.partOne = partOneSum
    result.partTwo = numbers.sum().toLong()

    return result
}

fun press(button: String, displayed: Int): Int {
    return when {
        button.all { it.isDigit() } -> (displayed.toString() + button).toInt()
        button[0] == '*' -> displayed * button.drop(1).toInt()
        button[0] == '/' -> floor(displayed.toFloat() / button.drop(1).toFloat()).toInt()
        button.contains("->") -> displayed.toString().replace(button[0], button[3]).toInt()
        button == "oct" -> DecimalToBaseNConverterUtil.getBaseNFromDecimal(8, displayed).toInt()
        button == "bksp" -> if (displayed < 10) 0 else displayed.toString().dropLast(1).toInt()
        else -> displayed
    }
}