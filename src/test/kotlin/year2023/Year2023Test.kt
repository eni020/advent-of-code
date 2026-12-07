package year2023

import DayTestCase
import aoc.AocTestRunner
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream

class Year2023Test {

    val year = 2023

    @ParameterizedTest(name = "Day {0}")
    @MethodSource("days")
    fun testDayOnSample(testCase: DayTestCase) {
        AocTestRunner.runOnSample(
            year,
            testCase.day,
            testCase.solve,
            testCase.expectedPartOne,
            testCase.expectedPartTwo,
            testCase.sharedSample,
            testCase.hasAdditionalInput
        )
    }

    @ParameterizedTest(name = "Day {0}")
    @MethodSource("days")
    fun testDayOnInput(testCase: DayTestCase) {
        AocTestRunner.runOnInput(
            year,
            testCase.day,
            testCase.solve,
            testCase.hasAdditionalInput
        )
    }

    companion object {

        @JvmStatic
        fun days(): Stream<DayTestCase> = Stream.of(
            DayTestCase(
                day = 1,
                expectedPartOne = "142",
                expectedPartTwo = "281",
                solve = ::day1,
                sharedSample = false,
            ),
            DayTestCase(
                day = 2,
                expectedPartOne = "8",
                expectedPartTwo = "2286",
                solve = ::day2
            ),
            DayTestCase(
                day = 3,
                expectedPartOne = "4361",
                expectedPartTwo = "467835",
                solve = ::day3
            ),
            DayTestCase(
                day = 4,
                expectedPartOne = "13",
                expectedPartTwo = "30",
                solve = ::day4
            ),
            DayTestCase(
                day = 5,
                expectedPartOne = "35",
                expectedPartTwo = "46",
                solve = ::day5
            ),
            DayTestCase(
                day = 6,
                expectedPartOne = "288",
                expectedPartTwo = "71503",
                solve = ::day6
            ),
            DayTestCase(
                day = 7,
                expectedPartOne = "6440",
                expectedPartTwo = "5905",
                solve = ::day7
            ),
            DayTestCase(
                day = 8,
                expectedPartOne = "2",
                expectedPartTwo = "6",
                solve = ::day8,
                sharedSample = false,
            ),
            DayTestCase(
                day = 9,
                expectedPartOne = "114",
                expectedPartTwo = "2",
                solve = ::day9
            ),
            DayTestCase(
                day = 10,
                expectedPartOne = "8",
                expectedPartTwo = "10",
                solve = ::day10,
                sharedSample = false,
            ),
            DayTestCase(
                day = 11,
                expectedPartOne = "374",
                expectedPartTwo = "8410",
                solve = ::day11
            ),
        )
    }
}