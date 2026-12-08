package year2026

import aoc.AocResult
import common.Position

fun day7(input: List<String>, additionalInput: List<String>): AocResult {
    val result = AocResult()

    val instructionMap = input.associate { line ->
        val splitLine = line.split(" ")
        val location = splitLine[0]
        val instruction = LocationInstruction()
        if (splitLine[2] == "at") {
            instruction.position = Position.getFromString(splitLine[3])
        } else if (splitLine[3] == "from") {
            instruction.position = Position.getFromString(splitLine[2])
            instruction.from = splitLine[4]
        } else { // splitLine[2] is between
            instruction.between = Pair(splitLine[3], splitLine[5])
        }
        location to instruction
    }.toMutableMap()

    findPosition(instructionMap, "SHOVEL")

    result.partOne = instructionMap["SHOVEL"]!!.position!!.toString()
    result.partTwo = null

    return result
}

fun findPosition(instructionMap: MutableMap<String, LocationInstruction>, location: String) {
    val instruction = instructionMap[location]!!
    if (instruction.from == null && instruction.between == null) {
        return
    }
    if (instruction.from != null) {
        findPosition(instructionMap, instruction.from!!)
        instruction.position = instructionMap[instruction.from]!!.position!!
            .getRelativePosition(instruction.position!!.rotate180Degrees())
        instruction.from = null
    }
    if (instruction.between != null) {
        val betweenLocations = instruction.between!!
        findPosition(instructionMap, betweenLocations.first)
        findPosition(instructionMap, betweenLocations.second)
        val firstPosition = instructionMap[betweenLocations.first]!!.position!!
        val secondPosition = instructionMap[betweenLocations.second]!!.position!!
        instruction.position = Position(
            firstPosition.row - ((firstPosition.row - secondPosition.row) / 2),
            firstPosition.column - ((firstPosition.column - secondPosition.column) / 2)
        )
        instruction.between = null
    }
}

data class LocationInstruction(
    var position: Position? = null,
    var from: String? = null,
    var between: Pair<String, String>? = null
)