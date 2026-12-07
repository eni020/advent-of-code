package year2024

import aoc.AocResult
import kotlin.math.ceil

fun day5(input: List<String>, additionalInput: List<String>): AocResult {
    val result = AocResult()

    var resultPartOne = 0L
    var resultPartTwo = 0L

    var rule = true
    val rules: MutableList<Pair<Int, Int>> = mutableListOf()

    input.forEach { line ->
        if (rule) {
            rule = line.isNotEmpty()
            if (rule) rules.add(readRule(line))
        } else {
            val pagesToProduce = line.split(",").map { it.toInt() }
            val relevantRules = rules.filter { pagesToProduce.containsAll(it.toList()) }
            val correct = relevantRules.all { r -> pagesToProduce.indexOf(r.first) < pagesToProduce.indexOf(r.second) }
            if (correct) {
                resultPartOne += getMiddleElement(pagesToProduce)
            } else {
                resultPartTwo += calculatePartTwo(pagesToProduce, relevantRules)
            }
        }
    }

    result.partOne = resultPartOne.toString()
    result.partTwo = resultPartTwo.toString()

    return result
}

private fun readRule(line: String): Pair<Int, Int> {
    val (first, second) = line.split("|").map { it.toInt() }
    return Pair(first, second)
}

private fun calculatePartTwo(pagesToProduce: List<Int>, relevantRules: List<Pair<Int, Int>>): Int {
    val pagesToSort = pagesToProduce.toMutableList()
    var i = 0
    while (i < pagesToSort.size) {
        val page = pagesToSort[i]
        if (relevantRules.any { it.second == page && pagesToSort.indexOf(it.first) >= i }) {
            pagesToSort.remove(page)
            pagesToSort.add(page)
        } else {
            i++
        }
    }
    return getMiddleElement(pagesToSort)
}

private fun getMiddleElement(pagesToProduce: List<Int>) =
    pagesToProduce[ceil((pagesToProduce.size / 2).toDouble()).toInt()]
