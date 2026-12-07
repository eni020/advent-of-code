package year2023

import aoc.AocResult
import kotlin.math.pow

fun day4(input: List<String>, additionalInput: List<String>): AocResult {
  val result = AocResult()

  var sumOfPoints = 0L

  val winningCountByScratchcards: MutableMap<Int, Int> = mutableMapOf()
  val instancesByScratchcards: MutableMap<Int, Int> = mutableMapOf()
  input.forEach { line ->
    val lineParts = line.split(':')
    val id = lineParts[0].filter { it.isDigit() }.toInt()
    val numbers = lineParts[1].split('|').map { nums -> nums.split(' ').filter { it != "" }.map { it.toInt() } }
    val winnerNumbers: List<Int> = numbers[0]
    val numbersYouHave: List<Int> = numbers[1]
    val winningCount = numbersYouHave.count { winnerNumbers.contains(it) }
    sumOfPoints += 2.0.pow(winningCount - 1).toInt()
    if(winningCount > 0) {
      winningCountByScratchcards[id] = winningCount
    }
    instancesByScratchcards[id] = 1
  }
  winningCountByScratchcards.forEach {(id, winningCount) ->
    for (cardOffset in 1..winningCount) {
      val key = id + cardOffset
      if (instancesByScratchcards.containsKey(key)) {
        instancesByScratchcards[key] = instancesByScratchcards[key]!! + instancesByScratchcards[id]!!
      }
    }
  }

  result.partOne = sumOfPoints.toString()
  result.partTwo = instancesByScratchcards.values.sumOf { it }.toString()

  return result
}