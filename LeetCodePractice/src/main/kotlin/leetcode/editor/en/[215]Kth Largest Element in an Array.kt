package leetcode.editor.en

import leetcode.editor.common.*
import java.util.PriorityQueue

class KthLargestElementInAnArray {

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        fun findKthLargest(nums: IntArray, k: Int): Int {
            val minHeap = PriorityQueue<Int>()
            for (n in nums) {
                if (minHeap.size < k) {
                    minHeap.add(n)
                } else if (n > minHeap.peek()) {
                    minHeap.poll()
                    minHeap.add(n)
                }
            }
            return minHeap.peek()
        }
    }
    //leetcode submit region end(Prohibit modification and deletion)

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val solution = Solution()
            // put your test code here
            solution.findKthLargest(
                intArrayOf(3, 2, 1, 5, 6, 4), 2
            ).print(5)
            solution.findKthLargest(
                intArrayOf(3, 2, 3, 1, 2, 4, 5, 5, 6), 4
            ).print(4)
        }
    }
}