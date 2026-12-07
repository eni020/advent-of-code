package year2023

import aoc.AocResult

fun day6(input: List<String>, additionalInput: List<String>): AocResult {
  val result = AocResult()

  val partOneNumbers = input.map { line -> line.split(' ').filter { e -> e.toIntOrNull() != null }.map { it.toLong() } }
  var partOneWaysToWin = 1L
  for (idx in partOneNumbers[0].indices) {
    partOneWaysToWin *= getWaysToWin(partOneNumbers[0][idx], partOneNumbers[1][idx])
  }

  val partTwoNumbers = input.map { line -> line.filter { it.isDigit() }.toLong() }
  val partTwoWaysToWin = getWaysToWin(partTwoNumbers[0], partTwoNumbers[1])

  result.partOne = partOneWaysToWin.toString()
  result.partTwo = partTwoWaysToWin.toString()

  return result
}


private fun getWaysToWin(
  time: Long,
  distance: Long
): Long {
  var res = 0L
  var hold = time/2

  while (hold <= time && hold * (time - hold) > distance) {
    res += 1
    hold += 1
  }

  hold = time/2 - 1
  while (hold >= 0 && hold * (time - hold) > distance) {
    res += 1
    hold -= 1
  }
  return res
}
