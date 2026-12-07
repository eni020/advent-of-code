package year2026

import aoc.AocResult
import common.Position

fun day3(input: List<String>, additionalInput: List<String>): AocResult {
    val result = AocResult()

    var partOneSum = 0L
    var partTwoSum = 0L

    val trees = mutableListOf<Position>()
    input.forEachIndexed { row, line ->
        line.forEachIndexed { col, value ->
            if (value == '#') {
                trees.add(Position(row, col))
            }
        }
    }

    trees.forEachIndexed { tree1Index, tree1 ->
        if (tree1Index >= trees.size - 3) {
            return@forEachIndexed
        }

        trees.forEachIndexed { tree2Index, tree2 ->
            if (tree1Index >= tree2Index || tree2Index >= trees.size - 2) {
                return@forEachIndexed
            }
            val rotated = tree2.getRelativePosition(tree1).rotate90Degrees()
            val tree3 = Position(tree1.row + rotated.row, tree1.column + rotated.column)
            val tree4 = Position(tree2.row + rotated.row, tree2.column + rotated.column)

            if (tree3 in trees && tree4 in trees.subList(tree2Index + 1, trees.size)) {
                partTwoSum++
                if (tree1.row == tree2.row) {
                    partOneSum++
                }
            }
        }
    }

    result.partOne = partOneSum.toString()
    result.partTwo = partTwoSum.toString()

    return result
}
