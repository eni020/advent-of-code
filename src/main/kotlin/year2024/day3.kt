package year2024

import aoc.AocResult

private const val REGEX = "mul\\((\\d+),(\\d+)\\)"

fun day3(input: List<String>, additionalInput: List<String>): AocResult {
  val result = AocResult()

  var resultPartOne = 0L
  var resultPartTwo = 0L

  val regex = Regex(REGEX)

  var enabled = true
  input.forEach { line ->
    resultPartOne += matchMul(line, regex)
    line.split("do()").forEachIndexed { index, splitLine ->
      if (index > 0) {
        enabled = true
      }
      if (enabled) {
        val (enabledLine, _) = splitLine.split("don't()", limit = 2)
        resultPartTwo += matchMul(enabledLine, regex)
        if (splitLine.contains("don't()")) {
          enabled = false
        }
      }
    }
  }
  result.partOne = resultPartOne.toString()
  result.partTwo = resultPartTwo.toString()

  return result
}


fun matchMul (line: String, regex: Regex): Int {
  var res = 0
  val matchResult = regex.findAll(line)
  matchResult.forEach {
    val (a, b) = it.destructured
    res += a.toInt() * b.toInt()
  }
  return res
}
