package leetcode.editor.en

import leetcode.editor.common.*

class FindPeakElement {

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        fun findPeakElement(nums: IntArray): Int {
            var start = 0
            var end = nums.size - 1
            while (start < end) {
                val mid = (start + end) / 2
                if (nums[mid] < nums[mid + 1]) {
                    start = mid + 1
                } else {
                    end = mid
                }
            }
            return start
        }
    }
    //leetcode submit region end(Prohibit modification and deletion)

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val solution = Solution()
            // put your test code here
//            solution.findPeakElement(
//                intArrayOf(1, 2, 1, 3, 5, 6, 4)
//            ).print(5)
//            solution.findPeakElement(
//                intArrayOf(1, 2, 3, 1)
//            ).print(2)
            solution.findPeakElement(
                intArrayOf(3, 5, 7, 2, 6, 7)
            ).print(2)
        }
    }
}