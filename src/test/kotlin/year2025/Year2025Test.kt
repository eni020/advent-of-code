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
                expectedPartOne = "3",
                expectedPartTwo = "6",
                solve = ::day1
            ),
            DayTestCase(
                day = 2,
                expectedPartOne = "1227775554",
                expectedPartTwo = "4174379265",
                solve = ::day2
            ),
            DayTestCase(
                day = 3,
                expectedPartOne = "357",
                expectedPartTwo = "3121910778619",
                solve = ::day3
            ),
            DayTestCase(
                day = 4,
                expectedPartOne = "13",
                expectedPartTwo = "43",
                solve = ::day4
            ),
            DayTestCase(
                day = 5,
                expectedPartOne = "3",
                expectedPartTwo = "14",
                solve = ::day5
            ),
            DayTestCase(
                day = 6,
                expectedPartOne = "4277556",
                expectedPartTwo = "3263827",
                solve = ::day6
            ),
            DayTestCase(
                day = 7,
                expectedPartOne = "21",
                expectedPartTwo = "40",
                solve = ::day7
            ),
            DayTestCase(
                day = 8,
                expectedPartOne = "40",
                expectedPartTwo = "25272",
                solve = ::day8
            ),
            DayTestCase(
                day = 9,
                expectedPartOne = "50",
                expectedPartTwo = "24",
                solve = ::day9
            ),
            DayTestCase(
                day = 10,
                expectedPartOne = "7",
                expectedPartTwo = "33",
                solve = ::day10
            ),
            DayTestCase(
                day = 11,
                expectedPartOne = "5",
                expectedPartTwo = "2",
                solve = ::day11,
                sharedSample = false
            ),
            DayTestCase(
                day = 12,
                expectedPartOne = "2",
                expectedPartTwo = null,
                solve = ::day12
            )
        )
    }
}