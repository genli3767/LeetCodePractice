package leetcode.editor.en

import leetcode.editor.common.*
import kotlin.math.max
import kotlin.math.min

class MaximumSumCircularSubarray {

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        fun maxSubarraySumCircular(nums: IntArray): Int {
            var curMax = 0
            var curMin = 0
            var maxSum = Int.MIN_VALUE
            var minSum = Int.MAX_VALUE
            var total = 0
            for (num in nums) {
                curMax = max(curMax + num, num)
                maxSum = max(maxSum, curMax)

                curMin = min(curMin + num, num)
                minSum = min(minSum, curMin)

                total += num
            }

            return if (maxSum < 0) maxSum else max(maxSum, total - minSum)
        }
    }
    //leetcode submit region end(Prohibit modification and deletion)

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val solution = Solution()
            // put your test code here
            solution.maxSubarraySumCircular(
                intArrayOf(1, -2, 3, -2)
            ).print(3)
            solution.maxSubarraySumCircular(
                intArrayOf(5, -3, 5)
            ).print(10)
            solution.maxSubarraySumCircular(
                intArrayOf(-3, -2, -3)
            ).print(-2)
            solution.maxSubarraySumCircular(
                intArrayOf(1, -100, 3)
            ).print(4)
            solution.maxSubarraySumCircular(
                intArrayOf(3, -1, 2, -1)
            ).print(4)
            solution.maxSubarraySumCircular(
                intArrayOf(-5, 3, 5)
            ).print(8)
        }
    }
}