package year2026

import aoc.AocResult
import common.Direction
import common.Position
import common.Tile

val traceMap = Tile.getMap()

val tileMap = traceMap + mapOf(
    '#' to Direction(up = false, down = false, left = false, right = false),
    '.' to Direction(up = true, down = true, left = true, right = true)
)

val costMap = mapOf(
    '|' to 2,
    '-' to 3,
    'F' to 5,
    '7' to 7,
    'L' to 11,
    'J' to 13,
)

fun day9(input: List<String>, additionalInput: List<String>): AocResult {
    val result = AocResult()

    val mainBoard = input.map { line -> line.map { char -> char }.toMutableList() }

    var changed = true
    val maxLoopLength = mainBoard.sumOf { row -> row.count { it != '#' } }
    while (changed) {
        changed = false
        mainBoard.forEachDamagedTile { row, column ->
            val deductedTiles = getDeductedTiles(mainBoard, row, column, maxLoopLength)
            if (deductedTiles.size == 1) {
                mainBoard[row][column] = deductedTiles[0]
                changed = true
            }
        }
    }

    val partOneCost = calculateCost(mainBoard)

    val pt2 = deductTiles(mainBoard, maxLoopLength)!!

    result.partOne = partOneCost.toString()
    result.partTwo = calculateCost(pt2).toString()

    return result
}

private fun deductTiles(mainBoard: List<MutableList<Char>>, maxLoopLength: Int): List<MutableList<Char>>? {
    val actMainBoard = mainBoard.toList()
    while (actMainBoard.any { row -> row.any { it == '.' } }) {
        actMainBoard.forEachDamagedTile { row, column ->
            val deductedTiles = getDeductedTiles(actMainBoard, row, column, maxLoopLength)
            when (deductedTiles.size) {
                0 -> return null
                1 -> actMainBoard[row][column] = deductedTiles[0]
                else -> {
                    deductedTiles.forEach { tile ->
                        val newMainBoard = actMainBoard.map { it.toMutableList() }.apply {
                            this[row][column] = tile
                        }
                        deductTiles(newMainBoard, maxLoopLength)?.let {
                            return it
                        }
                    }
                    return null
                }
            }
        }
    }
    val loopLength = getLoopLength(actMainBoard, Position(0, 0), mutableSetOf())!!
    return if (loopLength == maxLoopLength) actMainBoard else null
}

private fun getDeductedTiles(
    mainBoard: List<MutableList<Char>>, row: Int, column: Int, maxLoopLength: Int
): List<Char> {
    val maxRow = mainBoard.lastIndex
    val maxColumn = mainBoard[0].lastIndex
    val connectUp = if (row > 0) getConnection(mainBoard[row - 1][column]) { it.down } else false
    val connectDown = if (row < maxRow) getConnection(mainBoard[row + 1][column]) { it.up } else false
    val connectLeft = if (column > 0) getConnection(mainBoard[row][column - 1]) { it.right } else false
    val connectRight = if (column < maxColumn) getConnection(mainBoard[row][column + 1]) { it.left } else false

    val deductedTiles = traceMap.filterValues { direction ->
        connectUp?.let { it == direction.up } ?: true
                && connectDown?.let { it == direction.down } ?: true
                && connectLeft?.let { it == direction.left } ?: true
                && connectRight?.let { it == direction.right } ?: true
    }.map { it.key }.filter { tile ->
        val newMainBoard = mainBoard.map { it.toMutableList() }.apply {
            this[row][column] = tile
        }
        val loopLength = getLoopLength(newMainBoard, Position(row, column), mutableSetOf())
        loopLength?.let { it == maxLoopLength } ?: true
    }
    return deductedTiles
}

private fun getConnection(tile: Char, direction: (Direction) -> Boolean): Boolean? {
    return tile.takeIf { it != '.' }?.let { direction(tileMap[it]!!) }
}

private fun getLoopLength(
    mainBoard: List<MutableList<Char>>,
    position: Position,
    visited: MutableSet<Position>,
): Int? {
    var current = position
    var previous: Position? = null

    while (visited.add(current)) {
        val (row, column) = current
        val tile = mainBoard[row][column]

        if (tile == '.') return null

        val direction = tileMap[tile]!!
        val nextPosition = buildList {
            if (direction.up) add(Position(row - 1, column))
            if (direction.down) add(Position(row + 1, column))
            if (direction.left) add(Position(row, column - 1))
            if (direction.right) add(Position(row, column + 1))
        }.first { it != previous }

        previous = current
        current = nextPosition
    }

    return visited.size
}

private fun calculateCost(mainBoard: List<MutableList<Char>>): Long {
    var cost = 0L
    mainBoard.forEachTile { row, column ->
        val tile = mainBoard[row][column]
        if (costMap.containsKey(tile)) {
            cost += (costMap[tile] ?: 0) * (1 + row + 1000 * column)
        }
    }
    return cost
}

private inline fun List<MutableList<Char>>.forEachTile(
    action: (row: Int, column: Int) -> Unit
) {
    indices.forEach { row ->
        this[row].indices.forEach { column ->
            action(row, column)
        }
    }
}

private inline fun List<MutableList<Char>>.forEachDamagedTile(
    action: (row: Int, column: Int) -> Unit
) {
    this.forEachTile { row, column ->
        if (this[row][column] == '.') {
            action(row, column)
        }
    }
}