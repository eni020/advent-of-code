package year2024

import aoc.AocResult
import common.CompassDirection
import common.Position

fun day6(input: List<String>, additionalInput: List<String>): AocResult {
    val result = AocResult()

    val obstructions: MutableList<Position> = mutableListOf()
    var guardStartPosition: Position? = null
    val rowNum = input.size - 1
    val maxColumn = input[0].length - 1
    for (row in input.indices) {
        for (column in input[row].indices) {
            val value = input[row][column]
            val actPosition = Position(row, column)
            if (value == '#') {
                obstructions.add(actPosition)
            }
            if (value == '^') {
                guardStartPosition = actPosition
            }
        }
    }

    val stepsWithCompassDirection: MutableList<Pair<Position, CompassDirection>> = mutableListOf(guardStartPosition!! to CompassDirection.NORTH)
    val maxPos = Position(rowNum, maxColumn)
    isGuardStuck(stepsWithCompassDirection, maxPos, obstructions)
    val asd: MutableSet<Position> = mutableSetOf()
    stepsWithCompassDirection.forEach { step ->
        if (step.first != stepsWithCompassDirection.first().first) {
            val obs = obstructions.toMutableList()
            obs.add(step.first)
            if (isGuardStuck(mutableListOf(guardStartPosition to CompassDirection.NORTH), maxPos, obs)) {
                asd.add(step.first)
            }
        }
    }

    result.partOne = stepsWithCompassDirection.map { it.first }.distinct().size.toString()
    result.partTwo = asd.size.toString()

    return result
}

private fun isGuardStuck(
    stepsWithCompassDirection: MutableList<Pair<Position, CompassDirection>>,
    maxPos: Position,
    obstructions: List<Position>
): Boolean {
    var direction = stepsWithCompassDirection.last().second
    val maxRow = maxPos.row
    val maxColumn = maxPos.column
    var r = stepsWithCompassDirection.last().first.row + direction.xAxis
    while (r in 0..maxRow) {
        var c = stepsWithCompassDirection.last().first.column + direction.yAxis
        while (c in 0..maxColumn) {
            if (obstructions.contains(Position(r, c))) {
                r -= direction.xAxis
                c -= direction.yAxis
                direction = direction.turnRight()
                stepsWithCompassDirection.removeLast()
            }
            val element = Pair(Position(r, c), direction)
            if (stepsWithCompassDirection.contains(element)) {
                return true
            }
            stepsWithCompassDirection.add(element)

            if (direction.yAxis == 0) {
                break
            }
            c += direction.yAxis
        }
        if (direction.xAxis == 0) {
            break
        }
        r += direction.xAxis
    }
    return false
}
