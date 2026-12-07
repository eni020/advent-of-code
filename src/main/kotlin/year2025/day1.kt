package year2025

import aoc.AocResult

fun day1(input: List<String>, additionalInput: List<String>): AocResult {
    val result = AocResult()

    var position = 50
    var zeroPositionCount = 0L
    var zeroClickCount = 0L

   input.forEach { line: String ->
        val direction: Int = if (line[0] == 'R') 1 else -1
        var step: Int = line.substring(1).toInt()
        if (step > 100) {
            val rotation = step / 100
            step %= 100
            zeroClickCount += rotation
        }

        val prevPosition = position
        position += (direction * step)

        if (position == 0 || position == 100) {
            position = 0
            zeroPositionCount++
            zeroClickCount++
        } else if (position < 0) {
            position += 100
            if (prevPosition != 0) {
                zeroClickCount++
            }
        } else if (position > 100) {
            position -= 100
            zeroClickCount++
        }
    }


    result.partOne = zeroPositionCount.toString()
    result.partTwo = zeroClickCount.toString()

    return result
}
