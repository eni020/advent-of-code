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
                expectedPartOne = 142L,
                expectedPartTwo = 281L,
                solve = ::day1,
                sharedSample = false,
            ),
            DayTestCase(
                day = 2,
                expectedPartOne = 8L,
                expectedPartTwo = 2286L,
                solve = ::day2
            ),
            DayTestCase(
                day = 3,
                expectedPartOne = 4361L,
                expectedPartTwo = 467835L,
                solve = ::day3
            ),
            DayTestCase(
                day = 4,
                expectedPartOne = 13L,
                expectedPartTwo = 30L,
                solve = ::day4
            ),
            DayTestCase(
                day = 5,
                expectedPartOne = 35L,
                expectedPartTwo = 46L,
                solve = ::day5
            ),
            DayTestCase(
                day = 6,
                expectedPartOne = 288L,
                expectedPartTwo = 71503L,
                solve = ::day6
            ),
            DayTestCase(
                day = 7,
                expectedPartOne = 6440L,
                expectedPartTwo = 5905L,
                solve = ::day7
            ),
            DayTestCase(
                day = 8,
                expectedPartOne = 2L,
                expectedPartTwo = 6L,
                solve = ::day8,
                sharedSample = false,
            ),
            DayTestCase(
                day = 9,
                expectedPartOne = 114L,
                expectedPartTwo = 2L,
                solve = ::day9
            ),
            DayTestCase(
                day = 10,
                expectedPartOne = 8L,
                expectedPartTwo = 10L,
                solve = ::day10,
                sharedSample = false,
            ),
            DayTestCase(
                day = 11,
                expectedPartOne = 374L,
                expectedPartTwo = 8410L,
                solve = ::day11
            ),
        )
    }
}