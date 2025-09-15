package leetcode.editor.en

import leetcode.editor.common.*
import leetcode.editor.common.TreeNode.Companion.createRoot
import leetcode.editor.common.TreeNode.Companion.createRoot2
import kotlin.math.abs

class MinimumAbsoluteDifferenceInBst {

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
        fun getMinimumDifference1(root: TreeNode?): Int {
            if (root == null) return 0
            val path = mutableListOf<Int>()

            fun dfs(node: TreeNode?) {
                if (node == null) return

                dfs(node.left)
                path.add(node.`val`)
                dfs(node.right)
            }

            dfs(root)

            var min = Int.MAX_VALUE
            for (i in 1 until path.size) {
                val i1 = abs(path[i] - path[i - 1])
                if (i1 < min) {
                    min = i1
                }
            }

            return min
        }

        fun getMinimumDifference(root: TreeNode?): Int {
            if (root == null) return 0

            var prev: Int? = null
            var min = Int.MAX_VALUE
            fun dfs(node: TreeNode?) {
                if (node == null) return

                dfs(node.left)
                if (prev != null && abs(node.`val` - prev!!) < min) {
                    min = abs(node.`val` - prev!!)
                }
                prev = node.`val`
                dfs(node.right)
            }

            dfs(root)


            return min
        }
    }
    //leetcode submit region end(Prohibit modification and deletion)

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val solution = Solution()
            // put your test code here
//            solution.getMinimumDifference(
//                createRoot(arrayOf(4, 2, 6, 1, 3))
//            ).print(1)
    //            solution.getMinimumDifference(
    //                createRoot(arrayOf(236, 104, 701, null, 227, null, 911))
    //            ).print(9)
            solution.getMinimumDifference(
                createRoot2(arrayOf(1, null, 3, 2))
            ).print(1)
        }
    }
}