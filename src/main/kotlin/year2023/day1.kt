package year2023

import aoc.AocResult

fun day1(input: List<String>, additionalInput: List<String>): AocResult {
  val result = AocResult()

  var partOneSum = 0L
  var partTwoSum = 0L
  val letterDigitMap: Map<String, Int> = mapOf(
    "one" to 1,
    "two" to 2,
    "three" to 3,
    "four" to 4,
    "five" to 5,
    "six" to 6,
    "seven" to 7,
    "eight" to 8,
    "nine" to 9
  )

  input.forEach { line ->
    val firstDigits = getFirstDigits(line, letterDigitMap)
    val partOneFirstDigit: Int = firstDigits.first
    val partTwoFirstDigit: Int = firstDigits.second
    val lastDigits = getFirstDigits(line.reversed(), letterDigitMap.mapKeys { it.key.reversed() })
    val partOneLastDigit: Int = lastDigits.first
    val partTwoLastDigit: Int = lastDigits.second

    partOneSum += partOneFirstDigit * 10 + partOneLastDigit
    partTwoSum += partTwoFirstDigit * 10 + partTwoLastDigit
  }

  result.partOne = partOneSum.toString()
  result.partTwo = partTwoSum.toString()

  return result
}

private fun getFirstDigits(line: String, letterDigitMap: Map<String, Int>): Pair<Int, Int> {
  var partOneFirstDigit = 0
  var partTwoFirstDigit = 0
  var endIdx = 1
  var startIdx = 0
  while (startIdx < line.length && partOneFirstDigit == 0) {
    while (endIdx <= line.length && partOneFirstDigit == 0) {
      val substring = line.substring(startIdx, endIdx)
      if (letterDigitMap.containsKey(substring) && partTwoFirstDigit == 0) {
        partTwoFirstDigit = letterDigitMap[substring]!!
        startIdx = endIdx
      } else if (substring.length == 1 && substring[0].isDigit()) {
        partOneFirstDigit = substring.toInt()
        if (partTwoFirstDigit == 0) {
          partTwoFirstDigit = substring.toInt()
        }
        startIdx = endIdx
      }
      endIdx += 1
    }
    startIdx += 1
    endIdx = startIdx + 1
  }
  return Pair(partOneFirstDigit, partTwoFirstDigit)
}