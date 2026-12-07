package year2026

import aoc.AocResult
import common.Position
import kotlin.math.sqrt

fun day6(input: List<String>, additionalInput: List<String>): AocResult {
    val result = AocResult()

    val connectionMap = createConnectionMap(input)
    val gridSize = sqrt(connectionMap.size.toDouble()).toInt()
    val centerIdx = (gridSize / 2)
    val coordinateMap = mutableMapOf<Int, Position>()

    var light1: Int? = connectionMap.filterValues { it.size == 2 }.keys.first()
    var row = 0
    while (connectionMap.size != coordinateMap.size) {
        addCoordinates(connectionMap, coordinateMap, light1!!, row, gridSize)
        light1 = connectionMap[light1]!!.find { it !in coordinateMap.keys }
        row++
    }

    val lightToFind = additionalInput[0].toInt()
    val specCoordinates = additionalInput.drop(1).associate { line ->
        val split = line.split(":")
        split[0].toInt() to split[1].split(",").let { Position(it[0].toInt(), it[1].toInt()) }
    }
    val filteredCoordinateMap1 = coordinateMap.filterKeys { it in arrayOf(1, 2, 3, lightToFind) }
    val filteredCoordinateMap2 = filteredCoordinateMap1.mapValues { Position(it.value.column, it.value.row) }
    val filteredMaps = listOf(
        filteredCoordinateMap1,
        filteredCoordinateMap2,
        filteredCoordinateMap1.mapValues { Position(it.value.row, gridSize - 1 - it.value.column) },
        filteredCoordinateMap2.mapValues { Position(it.value.row, gridSize - 1 - it.value.column) },
        filteredCoordinateMap1.mapValues { Position(gridSize - 1 - it.value.row, it.value.column) },
        filteredCoordinateMap2.mapValues { Position(gridSize - 1 - it.value.row, it.value.column) },
        filteredCoordinateMap1.mapValues { Position(gridSize - 1 - it.value.row, gridSize - 1 - it.value.column) },
        filteredCoordinateMap2.mapValues { Position(gridSize - 1 - it.value.row, gridSize - 1 - it.value.column) }
    )

    val resultPartTwo: String
    filteredMaps.find {
        it[1]!!.row - it[2]!!.row == specCoordinates[1]!!.row - specCoordinates[2]!!.row
                && it[1]!!.column - it[2]!!.column == specCoordinates[1]!!.column - specCoordinates[2]!!.column
    }!!.let {
        println(it)
        val row = it[lightToFind]!!.row + specCoordinates[1]!!.row - it[1]!!.row
        val column = it[lightToFind]!!.column + specCoordinates[1]!!.column - it[1]!!.column
        resultPartTwo = "$row,$column"
    }

    result.partOne = coordinateMap.firstNotNullOf { light -> light.takeIf { it.value == Position(centerIdx, centerIdx) } }.key.toString()
    result.partTwo = resultPartTwo
    return result
}

private fun createConnectionMap(input: List<String>): MutableMap<Int, MutableSet<Int>> {
    val connectionMap = mutableMapOf<Int, MutableSet<Int>>()
    input.forEach { line ->
        val splitLine = line.split("-")
        val light = splitLine[0].toInt()
        val otherLights = splitLine[1].split(",").map(String::toInt)
        connectionMap.getOrPut(light) { mutableSetOf() }.addAll(otherLights)
        otherLights.forEach { connectionMap.getOrPut(it) { mutableSetOf() }.add(light) }
    }
    return connectionMap
}

private fun addCoordinates(
    connectionMap: Map<Int, Set<Int>>,
    coordinateMap: MutableMap<Int, Position>,
    light1: Int,
    row: Int,
    gridSize: Int
) {
    var column = 0
    coordinateMap[light1] = Position(row, column++)
    var light = light1
    var nextLight: Int
    val maxConnCount = if (row == 0 || row + 1 == gridSize) 3 else 4

    while (column < gridSize) {
        nextLight = connectionMap[light]!!.find { val connections = connectionMap[it]!!
            it !in coordinateMap.keys
                    && connections.size <= maxConnCount
                    && (row == 0 || connections.any { l -> l != light && l in coordinateMap.keys })
        }!!
        light = nextLight
        coordinateMap[light] = Position(row, column++)
    }
}
