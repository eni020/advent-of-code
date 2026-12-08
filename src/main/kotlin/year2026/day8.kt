package year2026

import aoc.AocResult
import kotlin.math.ceil
import kotlin.math.sqrt

fun day8(input: List<String>, additionalInput: List<String>): AocResult {
    val result = AocResult()

    val seed = input[0].replace("Seed: ", "")
    val passwordStart = input[1].replace("Password start: ", "").toLong()
    val passwordLength = input[2].replace("Password length: ", "").toLong()

    result.partOne = findPassword(passwordStart, passwordLength, seed)
    result.partTwo = findPassword(passwordStart + 100000000000000, passwordLength, seed)

    return result
}

private fun findPassword(
    passwordStart: Long,
    passwordLength: Long,
    seed: String
): String {
    val seedLength = seed.length.toLong()
    return ((passwordStart - 1) until (passwordStart - 1 + passwordLength))
        .map { seed[findSeedCharacter(it, seedLength).toInt()] }
        .joinToString("")
}

fun findSeedCharacter(index: Long, seedLength: Long): Long {
    if (seedLength > index) return index

    //step^2 + step - 2 * (index + 1) + 2 * seedLength = 0
    val c = (index + 1) * -2 + seedLength * 2
    val sqrtD = sqrt(1 - 4 * c.toDouble())
    val step = ceil(-0.5 + sqrtD / 2).toLong()
    val indexWithinStep = seedLength + ((step * (step + 1)) / 2) - index - 1
    return findSeedCharacter(step - 1 + indexWithinStep, seedLength)
}