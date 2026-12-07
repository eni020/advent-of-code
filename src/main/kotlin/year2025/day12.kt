package year2025

import aoc.AocResult

fun day12(input: List<String>, additionalInput: List<String>): AocResult {
    val result = AocResult()

    val lastEmptyLine = input.indices.last { input[it].isEmpty() }

    val regions = mutableListOf<Pair<Region, Map<Int, Int>>>()
    for (lineIdx in lastEmptyLine + 1..input.lastIndex) {
        val line = input[lineIdx]
        val splitLine = line.split(": ")
        val width = splitLine[0].substringBefore('x').toInt()
        val length = splitLine[0].substringAfter('x').toInt()
        val presentMap = splitLine[1].split(' ').withIndex().associate { it.index to it.value.toInt() }
        regions.add(Pair(Region(width, length), presentMap))
    }

    result.partOne = regions.count { (region, presentMap) -> region.getArea() >= 9 * presentMap.values.sum() }.toString()

    return result
}

data class Region(
    val width: Int,
    val length: Int
) {
    fun getArea(): Int {
        return width * length
    }
}