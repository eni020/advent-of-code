package year2023

import aoc.AocResult

fun day8(input: List<String>, additionalInput: List<String>): AocResult {
  val result = AocResult()

  var partOneSteps = 0L

  val map: MutableMap<String, Pair<String, String>> = mutableMapOf()

  val instructions = input[0]

  (input.drop(2)).forEach { line ->
    val lineElements = line.split(' ').map { it.filter { char -> char.isLetter() || char.isDigit() } }.filter { it != "" }
    map[lineElements[0]] = Pair(lineElements[1], lineElements[2])
  }

  var key = "AAA"
  var instrIdx = 0
  while (key != "ZZZ") {
    key = if (instructions[instrIdx] == 'L') map[key]!!.first else map[key]!!.second
    partOneSteps += 1
    instrIdx += 1
    if (instrIdx == instructions.length) {
      instrIdx = 0
    }
  }

  var keys: List<String> = map.keys.filter { it.endsWith('A') }.toMutableList()
  val steps: MutableList<Long> = mutableListOf()
  instrIdx = 0
  var partTwoSteps: Long = 1
  while (keys.isNotEmpty()) {
    val newKeys: MutableList<String> = mutableListOf()
    keys.forEach { k ->
      val newKey = if (instructions[instrIdx] == 'L') map[k]!!.first else map[k]!!.second
      if (newKey.endsWith('Z')) {
        steps.add(partTwoSteps)
      } else {
        newKeys.add(newKey)
      }
    }
    partTwoSteps += 1
    instrIdx += 1
    if (instrIdx == instructions.length) {
      instrIdx = 0
    }
    keys = newKeys
  }

  result.partOne = partOneSteps.toString()
  result.partTwo = findLCMOfListOfNumbers(steps).toString()

  return result
}

fun findLCMOfListOfNumbers(numbers: List<Long>): Long {
  var result = numbers[0]
  numbers.indices.forEach { i ->
    result = findLCM(result, numbers[i])
  }
  return result
}

fun findLCM(n1: Long, n2: Long): Long {
  var gcd = 1
  var i = 1
  while (i <= n1 && i <= n2) {
    if (n1 % i == 0L && n2 % i == 0L) {
      gcd = i
    }
    ++i
  }

  return n1 * n2 / gcd
}