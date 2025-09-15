package leetcode.editor.en

import leetcode.editor.common.*
import java.util.PriorityQueue

class SortList {

    //leetcode submit region begin(Prohibit modification and deletion)
    /**
     * Example:
     * var li = ListNode(5)
     * var v = li.`val`
     * Definition for singly-linked list.
     * class ListNode(var `val`: Int) {
     *     var next: ListNode? = null
     * }
     */
    class Solution {
        fun sortList(head: ListNode?): ListNode? {
            val minHeap = PriorityQueue<ListNode>() { n1, n2 ->
                n1.`val` - n2.`val`
            }
            var cur = head
            while (cur != null) {
                val next = cur.next
                cur.next = null
                minHeap.add(cur)
                cur = next
            }
            val dummy = ListNode(-1)
            cur = dummy
            while (minHeap.isNotEmpty()) {
                cur?.next = minHeap.poll()
                cur = cur?.next
            }
            return dummy.next
        }
    }
    //leetcode submit region end(Prohibit modification and deletion)

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val solution = Solution()
            // put your test code here
            solution.sortList(
                ListNode.create(intArrayOf(4, 2, 1, 3))
            )
        }
    }
}