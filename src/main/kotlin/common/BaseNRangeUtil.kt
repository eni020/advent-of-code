package common

import kotlin.math.pow

class BaseNRangeUtil {
    companion object {
        fun getBaseNRange(base: Int, maxLength: Int, start: Int = 0): List<String> {
            if (base > 10) {
                return listOf()
            }

            return (start..<base.toDouble().pow(maxLength).toInt())
                .map { it.toString(base).padStart(maxLength, '0') }
                .sortedBy { baseN -> baseN.filter { it =='1' }.length }
        }
    }
}
