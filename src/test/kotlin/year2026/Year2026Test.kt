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
                expectedPartOne = 186276L,
                expectedPartTwo = 193050L,
                solve = ::day1
            ),
            DayTestCase(
                day = 2,
                expectedPartOne = 16L,
                expectedPartTwo = 103L,
                solve = ::day2,
                sharedSample = false
            ),
            DayTestCase(
                day = 3,
                expectedPartOne = 1L,
                expectedPartTwo = 5L,
                solve = ::day3
            ),
            DayTestCase(
                day = 4,
                expectedPartOne = 16L,
                expectedPartTwo = 16L,
                solve = ::day4,
                sharedSample = false
            ),
            DayTestCase(
                day = 5,
                expectedPartOne = 4268L,
                expectedPartTwo = 35332647L,
                solve = ::day5
            ),
        )
    }
}