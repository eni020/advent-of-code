package common

import kotlin.math.abs
import kotlin.math.sign

data class Position(
    val row: Int,
    val column: Int
) {
    fun getNeighbourDirection(other: Position): CompassDirection? {
        return CompassDirection.entries.find { it.isNeighbour(this, other) }
    }

    fun isNeighbour(other: Position, distance: Int = 1): Boolean {
        return isNeighbourStraight(other, distance) || isNeighbourDiagonally(other, distance)
    }

    fun isNeighbourStraight(other: Position, distance: Int = 1): Boolean {
        return isSame(row, other.row) && isNeighbour(column, other.column, distance)
                || isSame(column, other.column) && isNeighbour(row, other.row, distance)
    }

    fun isNeighbourDiagonally(other: Position, distance: Int = 1): Boolean {
        return isNeighbour(row, other.row, distance) && isNeighbour(column, other.column, distance)
    }

    fun getNeighbours(lastRow: Int, lastColumn: Int): Set<Position> {
        return setOf(
            Position(row - 1, column - 1),
            Position(row - 1, column),
            Position(row - 1, column + 1),
            Position(row, column - 1),
            Position(row, column + 1),
            Position(row + 1, column - 1),
            Position(row + 1, column),
            Position(row + 1, column + 1),
        ).filter { p ->
            p.row >= 0 && p.column >= 0 &&
            p.row <= lastRow && p.column <= lastColumn
        }.toSet()
    }
    
    fun getArea(other: Position): Long {
        return (abs(row - other.row) + 1).toLong() * (abs(column - other.column) + 1).toLong()
    }

    fun hasSameRowWith(other: Position): Boolean {
        return isSame(row, other.row)
    }

    fun hasSameColumnWith(other: Position): Boolean {
        return isSame(column, other.column)
    }

    fun getRelativePosition(other: Position): Position {
        return Position(row - other.row, column - other.column)
    }

    fun rotate180Degrees(): Position {
        return Position(row * -1, column * -1)
    }

    fun rotate90Degrees(): Position {
        val turnedDirection = getDirection().turnRight()
        return Position(turnedDirection.xAxis * abs(column), turnedDirection.yAxis * abs(row))
    }

    fun getDirection(): CompassDirection {
        return CompassDirection.entries.find { it.xAxis == row.sign && it.yAxis == column.sign }!!
    }

    override fun toString(): String {
        return "$row,$column"
    }

    private fun isSame(num1: Int, num2: Int): Boolean {
        return num1 == num2
    }

    private fun isNeighbour(num1: Int, num2: Int, distance: Int): Boolean {
        return abs(num1 - num2) == distance
    }

    companion object {
        fun getFromString(string: String, rowIndex: Int = 0): Position =
            string.split(",").let { Position(it[rowIndex].toInt(), it[1 - rowIndex].toInt()) }
    }
}
