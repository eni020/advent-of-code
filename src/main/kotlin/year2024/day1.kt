package year2024

import aoc.AocResult
import kotlin.math.abs

fun day1(input: List<String>, additionalInput: List<String>): AocResult {
  val result = AocResult()

  var resultPartOne = 0L
  var resultPartTwo = 0L

  var left: MutableList<Int> = mutableListOf()
  var right: MutableList<Int> = mutableListOf()

  input.forEach { line ->
    val l = line.split("   ")
    left.add(l[0].toInt())
    right.add(l[1].toInt())
  }

  left = left.sorted().toMutableList()
  right = right.sorted().toMutableList()

  val map: MutableMap<Int, Int> = mutableMapOf()
  for ((i, element) in left.withIndex()) {
    resultPartOne += abs(element -right[i])
    if (!map.containsKey(element)) {
      map[element] = right.filter { it == element }.size
    }
    resultPartTwo += element * map[element]!!
  }

  result.partOne = resultPartOne.toString()
  result.partTwo = resultPartTwo.toString()

  return result
}