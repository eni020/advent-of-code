package year2023

import aoc.AocResult

fun day2(input: List<String>, additionalInput: List<String>): AocResult {
  val result = AocResult()

  var sumOfPossibleIdValues = 0L
  var sumOfMinCubes = 0L

  input.forEach { line ->
    val lineParts = line.split(':')
    val id = lineParts[0].filter { it.isDigit() }.toInt()
    val rawSets = lineParts[1].split(';')
    val sets = rawSets.map { rawSet ->
      SetOfCubes(rawSet)
    }
    val minRed = sets.maxOf { set -> set.red }
    val minGreen = sets.maxOf { set -> set.green }
    val minBlue = sets.maxOf { set -> set.blue }
    if (minRed <= 12 && minGreen <= 13 && minBlue <= 14) {
      sumOfPossibleIdValues += id
    }
    sumOfMinCubes += minRed * minGreen * minBlue

  }

  result.partOne = sumOfPossibleIdValues.toString()
  result.partTwo = sumOfMinCubes.toString()

  return result
}

private class SetOfCubes(set: String) {
  val red: Int
  val green: Int
  val blue: Int

  init {
    val setElements = set.split(',')
    val map: MutableMap<String, Int> = mutableMapOf()
    setElements.forEach { element ->
      map[element.filter { it.isLetter() }] = element.filter { it.isDigit() }.toInt()
    }
    red = if (map.containsKey("red")) map["red"]!! else 0
    green = if (map.containsKey("green")) map["green"]!! else 0
    blue = if (map.containsKey("blue")) map["blue"]!! else 0
  }
}