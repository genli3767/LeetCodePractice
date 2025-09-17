package leetcode.editor.en

import leetcode.editor.common.*
import java.util.PriorityQueue
import kotlin.comparisons.compareBy

class FindKPairsWithSmallestSums {

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        fun kSmallestPairs1(nums1: IntArray, nums2: IntArray, k: Int): List<List<Int>> {
            // TLE
            val maxHeap = PriorityQueue<Pair<Int, Int>>() { p1, p2 ->
                p2.first + p2.second - p1.first - p1.second
            }
            var count = 0
            for (n1 in nums1) {
                for (n2 in nums2) {
                    if (maxHeap.size < k) {
                        maxHeap.add(n1 to n2)
                    } else if (n1 + n2 < (maxHeap.peek().first + maxHeap.peek().second)) {
                        maxHeap.poll()
                        maxHeap.add(n1 to n2)
                    }
                    count++
                }
            }
            return maxHeap.map { it.toList() }.sortedBy { it[0] + it[1] }
        }

        fun kSmallestPairs(nums1: IntArray, nums2: IntArray, k: Int): List<List<Int>> {
            val minHeap = PriorityQueue<Triple<Int, Int, Int>> { t1, t2 ->
                t1.third - t2.third
            }
            for (i in nums1.indices) {
                minHeap.offer(Triple(i, 0, nums1[i] + nums2[0]))
            }

            val result = mutableListOf<List<Int>>()

            while (result.size < k && minHeap.isNotEmpty()) {
                val current = minHeap.poll()
                val i = current.first
                val j = current.second
                result.add(listOf(nums1[i], nums2[j]))
                if (j + 1 < nums2.size) {
                    minHeap.offer(Triple(i, j + 1, nums1[i] + nums2[j + 1]))
                }
            }

            return result
        }
    }
    //leetcode submit region end(Prohibit modification and deletion)

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val solution = Solution()
            // put your test code here
            println(
                solution.kSmallestPairs(
                    intArrayOf(1, 7, 11),
                    intArrayOf(2, 4, 6),
                    3
                )
            )
            println(
                solution.kSmallestPairs(
                    intArrayOf(1, 1, 2),
                    intArrayOf(1, 2, 3),
                    2
                )
            )
        }
    }
}