package year2026

import DayTestCase
import aoc.AocTestRunner
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream

class Year2026Test {

    val year = 2026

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
                expectedPartOne = "186276",
                expectedPartTwo = "193050",
                solve = ::day1
            ),
            DayTestCase(
                day = 2,
                expectedPartOne = "16",
                expectedPartTwo = "103",
                solve = ::day2,
                sharedSample = false
            ),
            DayTestCase(
                day = 3,
                expectedPartOne = "1",
                expectedPartTwo = "5",
                solve = ::day3
            ),
            DayTestCase(
                day = 4,
                expectedPartOne = "16",
                expectedPartTwo = "16",
                solve = ::day4,
                sharedSample = false
            ),
            DayTestCase(
                day = 5,
                expectedPartOne = "4268",
                expectedPartTwo = "35332647",
                solve = ::day5
            ),
            DayTestCase(
                day = 6,
                expectedPartOne = "6",
                expectedPartTwo = "12,22",
                solve = ::day6,
                hasAdditionalInput = true
            ),
            DayTestCase(
                day = 7,
                expectedPartOne = "10185,13797",
                expectedPartTwo = null,
                solve = ::day7
            ),
            DayTestCase(
                day = 8,
                expectedPartOne = "dceacbed",
                expectedPartTwo = "edebcaac",
                solve = ::day8
            ),
            DayTestCase(
                day = 9,
                expectedPartOne = "1853455",
                expectedPartTwo = "2663193",
                solve = ::day9
            ),
        )
    }
}