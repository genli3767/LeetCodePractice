package leetcode.editor.en

import leetcode.editor.common.*

class ConvertSortedArrayToBinarySearchTree {

    //leetcode submit region begin(Prohibit modification and deletion)
    /**
     * Example:
     * var ti = TreeNode(5)
     * var v = ti.`val`
     * Definition for a binary tree node.
     * class TreeNode(var `val`: Int) {
     *     var left: TreeNode? = null
     *     var right: TreeNode? = null
     * }
     */
    class Solution {
        fun sortedArrayToBST(nums: IntArray): TreeNode? {
            fun buildTree(start: Int, end: Int): TreeNode? {
                if (start < 0 || end >= nums.size || start > end) return null
                val mid = (start + end) / 2
                val node = TreeNode(nums[mid])
                val subTree1 = buildTree(start, mid - 1)
                val subTree2 = buildTree(mid + 1, end)
                node.left = subTree1
                node.right = subTree2
                return node
            }
            return buildTree(0, nums.size - 1)
        }
    }
    //leetcode submit region end(Prohibit modification and deletion)

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val solution = Solution()
            // put your test code here
            val node = solution.sortedArrayToBST(
                intArrayOf(-10, -3, 0, 5, 9)
            )
            node
        }
    }
}