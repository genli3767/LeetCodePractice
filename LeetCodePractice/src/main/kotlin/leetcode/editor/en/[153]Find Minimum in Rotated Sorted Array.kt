package leetcode.editor.en

import leetcode.editor.common.*

class FindMinimumInRotatedSortedArray {

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        fun findMin(nums: IntArray): Int {
            var start = 0
            var end = nums.size - 1
            while (start < end) {
                val mid = (start + end) / 2
                if (nums[mid] > nums[end]) {
                    start = mid + 1
                } else {
                    end = mid
                }
            }
            return nums[start]
        }
    }
    //leetcode submit region end(Prohibit modification and deletion)

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val solution = Solution()
            // put your test code here
            solution.findMin(
                intArrayOf(2, 3, 4, 5, 1)
            ).print(1)
            solution.findMin(
                intArrayOf(5, 1, 2, 3, 4)
            ).print(1)
            solution.findMin(
                intArrayOf(3, 4, 5, 1, 2)
            ).print(1)
            solution.findMin(
                intArrayOf(4, 5, 6, 7, 0, 1, 2)
            ).print(0)
            solution.findMin(
                intArrayOf(11, 13, 15, 17)
            ).print(11)
        }
    }
}