package year2024

import aoc.AocResult
import common.Direction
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

    val stepsWithDirection: MutableList<Pair<Position, Direction>> = mutableListOf(guardStartPosition!! to Direction.NORTH)
    val maxPos = Position(rowNum, maxColumn)
    isGuardStuck(stepsWithDirection, maxPos, obstructions)
    val asd: MutableSet<Position> = mutableSetOf()
    stepsWithDirection.forEach { step ->
        if (step.first != stepsWithDirection.first().first) {
            val obs = obstructions.toMutableList()
            obs.add(step.first)
            if (isGuardStuck(mutableListOf(guardStartPosition to Direction.NORTH), maxPos, obs)) {
                asd.add(step.first)
            }
        }
    }

    result.partOne = stepsWithDirection.map { it.first }.distinct().size.toString()
    result.partTwo = asd.size.toString()

    return result
}

private fun isGuardStuck(
    stepsWithDirection: MutableList<Pair<Position, Direction>>,
    maxPos: Position,
    obstructions: List<Position>
): Boolean {
    var direction = stepsWithDirection.last().second
    val maxRow = maxPos.row
    val maxColumn = maxPos.column
    var r = stepsWithDirection.last().first.row + direction.xAxis
    while (r in 0..maxRow) {
        var c = stepsWithDirection.last().first.column + direction.yAxis
        while (c in 0..maxColumn) {
            if (obstructions.contains(Position(r, c))) {
                r -= direction.xAxis
                c -= direction.yAxis
                direction = direction.turnRight()
                stepsWithDirection.removeLast()
            }
            val element = Pair(Position(r, c), direction)
            if (stepsWithDirection.contains(element)) {
                return true
            }
            stepsWithDirection.add(element)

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
