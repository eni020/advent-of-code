package year2024

import DayTestCase
import aoc.AocTestRunner
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream

class Year2024Test {

    val year = 2024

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
                expectedPartOne = "11",
                expectedPartTwo = "31",
                solve = ::day1
            ),
            DayTestCase(
                day = 2,
                expectedPartOne = "2",
                expectedPartTwo = "4",
                solve = ::day2
            ),
            DayTestCase(
                day = 3,
                expectedPartOne = "161",
                expectedPartTwo = "48",
                solve = ::day3
            ),
            DayTestCase(
                day = 4,
                expectedPartOne = "18",
                expectedPartTwo = "9",
                solve = ::day4
            ),
            DayTestCase(
                day = 5,
                expectedPartOne = "143",
                expectedPartTwo = "123",
                solve = ::day5
            ),
            DayTestCase(
                day = 6,
                expectedPartOne = "41",
                expectedPartTwo = "6",
                solve = ::day6
            ),
            DayTestCase(
                day = 7,
                expectedPartOne = "3749",
                expectedPartTwo = "11387",
                solve = ::day7
            ),
        )
    }
}