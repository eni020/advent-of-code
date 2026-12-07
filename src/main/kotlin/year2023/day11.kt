package year2023

import aoc.AocResult

fun day11(input: List<String>, additionalInput: List<String>): AocResult {
  val result = AocResult()

  var partOneSum = 0L
  var partTwoSum = 0L

  val galaxies: MutableList<Pair<Int, Int>> = mutableListOf()

  var row = 0
  var maxColumn = 0
  input.forEach { line ->
    if (maxColumn == 0) {
      maxColumn = line.length - 1
    }
    for (i in line.indices) {
      if (line[i] == '#') {
        galaxies.add(Pair(row, i))
      }
    }
    ++row
  }

  val rowsWithGalaxies = galaxies.map { it.first }
  val columnsWithGalaxies = galaxies.map { it.second }.distinct()
  val emptyRows = (0 until row).filter { !rowsWithGalaxies.contains(it) }
  val emptyColumns = (0 until row).filter { !columnsWithGalaxies.contains(it) }

  for (i in galaxies.indices) {
    for (j in i+1  until galaxies.size) {
      val verticalSteps = getPathLength(galaxies[i].first, galaxies[j].first, emptyRows)
      val horizontalSteps = getPathLength(galaxies[i].second, galaxies[j].second, emptyColumns)
      partOneSum += verticalSteps.first + horizontalSteps.first
      partTwoSum += verticalSteps.second + horizontalSteps.second
    }
  }

  result.partOne = partOneSum.toString()
  result.partTwo = partTwoSum.toString()

  return result
}

fun getPathLength(position1: Int, position2: Int, empties: List<Int>): Pair<Long, Long> {
  val smaller = if (position1 < position2) position1 else position2
  val bigger = if (position1 > position2) position1 else position2
  val rawPath = bigger - smaller
  val partOneSpace = empties.count { it in (smaller + 1)..<bigger }.toLong()
  val partTwoSpace = partOneSpace * (1000000 - 1)
  return Pair(rawPath + partOneSpace, rawPath + partTwoSpace)
}