package leetcode.editor.en

import leetcode.editor.common.*

class CountCompleteTreeNodes {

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
        fun countNodes(root: TreeNode?): Int {
            if (root == null) return 0

            val rightDepth = getRightDepth(root)
            if (rightDepth == getLeftDepth(root)) {
                return (2 shl rightDepth - 1) - 1
            }

            return 1 + countNodes(root.left) + countNodes(root.right)
        }

        fun getLeftDepth(node: TreeNode?): Int {
            var cur = node
            var depth = 0
            while (cur != null) {
                cur = cur.left
                depth++
            }
            return depth
        }

        fun getRightDepth(node: TreeNode?): Int {
            var cur: TreeNode? = node
            var depth = 0
            while (cur != null) {
                cur = cur.right
                depth++
            }
            return depth
        }
    }
    //leetcode submit region end(Prohibit modification and deletion)

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val solution = Solution()
            // put your test code here
            solution.countNodes(
                TreeNode.createRoot(
                    arrayOf(1, 2, 3, 4, 5, 6)
                )
            ).print(6)
        }
    }
}