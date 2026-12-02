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
                expectedPartOne = 11L,
                expectedPartTwo = 31L,
                solve = ::day1
            ),
            DayTestCase(
                day = 2,
                expectedPartOne = 2L,
                expectedPartTwo = 4L,
                solve = ::day2
            ),
            DayTestCase(
                day = 3,
                expectedPartOne = 161L,
                expectedPartTwo = 48L,
                solve = ::day3
            ),
            DayTestCase(
                day = 4,
                expectedPartOne = 18L,
                expectedPartTwo = 9L,
                solve = ::day4
            ),
            DayTestCase(
                day = 5,
                expectedPartOne = 143L,
                expectedPartTwo = 123L,
                solve = ::day5
            ),
            DayTestCase(
                day = 6,
                expectedPartOne = 41L,
                expectedPartTwo = 6L,
                solve = ::day6
            ),
            DayTestCase(
                day = 7,
                expectedPartOne = 3749L,
                expectedPartTwo = 11387L,
                solve = ::day7
            ),
        )
    }
}