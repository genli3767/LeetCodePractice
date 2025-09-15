package leetcode.editor.en

import leetcode.editor.common.*

class MinimumSizeSubarraySum {

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        fun minSubArrayLen(target: Int, nums: IntArray): Int {
            var start = 0
            var end = 0
            var sum = nums[start]
            var min = if (sum >= target) 1 else Int.MAX_VALUE
            while (start <= end) {
                if (sum < target && end < nums.size - 1) {
                    end++
                    sum += nums[end]
                } else {
                    sum -= nums[start]
                    start++
                }
                val length = end - start + 1
                if (length < min && sum >= target) {
                    min = length
                }
            }
            return if (min == Int.MAX_VALUE) 0 else min
        }
    }
    //leetcode submit region end(Prohibit modification and deletion)

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val solution = Solution()
            // put your test code here
            println(solution.minSubArrayLen(7, intArrayOf(2,3,1,2,4,3)))  // 2
            println(solution.minSubArrayLen(4, intArrayOf(1,4,4)))        // 1
            println(solution.minSubArrayLen(11, intArrayOf(1,1,1,1,1,1,1,1))) // 0
            println(solution.minSubArrayLen(15, intArrayOf(1,2,3,4,5)))   // 5
        }
    }
}