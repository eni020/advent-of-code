package year2026

import aoc.AocResult
import kotlin.collections.associateWith
import kotlin.math.min

fun day4(input: List<String>, additionalInput: List<String>): AocResult {
    val result = AocResult()

    val barcodeMap = input.toSet().associateWith { line ->
        if (line.toSet().count { it != '?' } <= 1) 1 else findInstruction(line).length
    }

    result.partOne = input.sumOf { barcodeMap[it]!! }.toString()
    result.partTwo = findInstruction(input.joinToString("")).length.toString()

    return result
}

private fun findInstruction(barcode: String): String {
    var instruction = barcode[0].toString()
    var idx = instruction.length
    while (idx < barcode.length) {
        val barcodePart = barcode.takeLast(barcode.length - idx)
        val match = (0 until min(barcodePart.length, instruction.length))
            .none { barcodePart[it] != '?' && instruction[it] != '?' && barcodePart[it] != instruction[it] }
        if (match) {
            idx += instruction.length
            instruction = instruction.mapIndexed { i, char ->
                if (char != '?' || barcodePart.length <= i) char else barcodePart[i]
            }.joinToString("")
        } else {
            instruction = barcode.take(instruction.length + 1)
            idx = instruction.length
        }
    }
    return instruction
}
