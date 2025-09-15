package leetcode.editor.en

import leetcode.editor.common.*

class multiply_strings {

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        fun multiply1(num1: String, num2: String): String {
            // wrong way, cannot handle big number
            val arr2 = num2.toCharArray()
            var sum = 0
            var factor = 1
            fun singleMul(single: Int, num1: String): Int {
                // 6 * 123
                var sum = 0
                var factor = 1
                for (i in num1.length - 1 downTo 0) {
                    val nValue = num1[i] - '0'
                    sum += nValue * single * factor
                    factor *= 10
                }
                return sum
            }

            for (j in num2.length - 1 downTo 0) {
                // inpput 123 * 456
                // 3*456+50*456+100*456
                val n2 = arr2[j] - '0'
                sum += singleMul(n2, num1) * factor
                factor *= 10
            }
            return sum.toString()
        }

        fun multiply(num1: String, num2: String): String {
            if (num1 == "0" || num2 == "0") return "0"
            val result = IntArray(num1.length + num2.length)

            for (i in num1.length - 1 downTo 0) {
                for (j in num2.length - 1 downTo 0) {
                    // high bit
                    val high = i + j
                    // low bit
                    val low = i + j + 1
                    val product = (num1[i] - '0') * (num2[j] - '0')
                    val temp = product + result[low]
                    result[high] += temp / 10
                    result[low] = temp % 10
                }
            }
            return result.filterIndexed { index, i -> !(i == 0 && index == 0) }.joinToString("")
        }
    }
    //leetcode submit region end(Prohibit modification and deletion)

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val solution = Solution()
            // put your test code here
            solution.multiply("5", "55").print("56088")
//            solution.multiply("19", "19").print()
        }
    }
}