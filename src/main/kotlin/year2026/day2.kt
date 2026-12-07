package year2026

import aoc.AocResult

private val waypoints = arrayOf('r', 'o', 'y', 'g', 'b', 'v')

fun day2(input: List<String>, additionalInput: List<String>): AocResult {
    val result = AocResult()

    val program = input[0]
    val reversedWaypoints = waypoints.reversed()
    val rearrangedProgram = program.toMutableList()
        .sortedBy { if(waypoints.indexOf(it) == 0) 0 else reversedWaypoints.indexOf(it) + 1 }

    result.partOne = getDistance(program.toList()).toString()
    result.partTwo = getDistance(rearrangedProgram).toString()

    return result
}

private fun getDistance(program: List<Char>): Long {
    var distance = 0L
    program.indices.forEach { index ->
        val previousPosition = if (index == 0) 0 else waypoints.indexOf(program[index - 1])
        val actDistance = waypoints.indexOf(program[index]) - previousPosition
        distance += actDistance + (if (actDistance <= 0) 6 else 0)
    }
    return distance
}