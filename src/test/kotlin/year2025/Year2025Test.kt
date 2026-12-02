package year2025

import DayTestCase
import aoc.AocTestRunner
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream

class Year2025Test {

    val year = 2025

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
        )
    }

    @ParameterizedTest(name = "Day {0}")
    @MethodSource("days")
    fun testDayOnInput(testCase: DayTestCase) {
        AocTestRunner.runOnInput(
            year,
            testCase.day,
            testCase.solve
        )
    }

    companion object {

        @JvmStatic
        fun days(): Stream<DayTestCase> = Stream.of(
            DayTestCase(
                day = 1,
                expectedPartOne = 3L,
                expectedPartTwo = 6L,
                solve = ::day1
            ),
            DayTestCase(
                day = 2,
                expectedPartOne = 1227775554L,
                expectedPartTwo = 4174379265L,
                solve = ::day2
            ),
            DayTestCase(
                day = 3,
                expectedPartOne = 357L,
                expectedPartTwo = 3121910778619L,
                solve = ::day3
            ),
            DayTestCase(
                day = 4,
                expectedPartOne = 13L,
                expectedPartTwo = 43L,
                solve = ::day4
            ),
            DayTestCase(
                day = 5,
                expectedPartOne = 3L,
                expectedPartTwo = 14L,
                solve = ::day5
            ),
            DayTestCase(
                day = 6,
                expectedPartOne = 4277556L,
                expectedPartTwo = 3263827L,
                solve = ::day6
            ),
            DayTestCase(
                day = 7,
                expectedPartOne = 21L,
                expectedPartTwo = 40L,
                solve = ::day7
            ),
            DayTestCase(
                day = 8,
                expectedPartOne = 40L,
                expectedPartTwo = 25272L,
                solve = ::day8
            ),
            DayTestCase(
                day = 9,
                expectedPartOne = 50L,
                expectedPartTwo = 24L,
                solve = ::day9
            ),
            DayTestCase(
                day = 10,
                expectedPartOne = 7L,
                expectedPartTwo = 33L,
                solve = ::day10
            ),
            DayTestCase(
                day = 11,
                expectedPartOne = 5L,
                expectedPartTwo = 2L,
                solve = ::day11,
                sharedSample = false
            ),
            DayTestCase(
                day = 12,
                expectedPartOne = 2L,
                expectedPartTwo = null,
                solve = ::day12
            )
        )
    }
}