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
    @Suppress("DuplicatedCode")
    class Solution {
        fun sortListHeap(head: ListNode?): ListNode? {
            // heap sorting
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

        fun sortList(head: ListNode?): ListNode? {

            fun findMid(head: ListNode?): Pair<ListNode?, ListNode?> {
                var slow = head
                var fast = head?.next
                while (fast != null && fast.next != null) {
                    slow = slow?.next
                    fast = fast.next?.next
                }
                val next = slow?.next
                slow?.next = null
                return head to next
            }

            fun mergeSort(head: ListNode?): ListNode? {
                if (head == null || head.next == null) return head
                val mid = findMid(head)
                var left = mergeSort(mid.first)
                var right = mergeSort(mid.second)

                val dummy = ListNode(-1)
                var cur: ListNode? = dummy
                while (left != null && right != null) {
                    if (left.`val` < right.`val`) {
                        cur?.next = left
                        left = left.next
                    } else {
                        cur?.next = right
                        right = right.next
                    }
                    cur = cur?.next
                }
                cur?.next = left ?: right
                return dummy.next
            }
            return mergeSort(head)
        }
    }
    //leetcode submit region end(Prohibit modification and deletion)

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val solution = Solution()
            // put your test code here
            val node = solution.sortList(
                ListNode.create(intArrayOf(-1, 5, 3, 4, 0))
            )
            node
        }
    }
}