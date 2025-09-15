package leetcode.editor.common

import java.util.LinkedList
import java.util.Queue

class TreeNode {
    var `val`: Int = 0
    var left: TreeNode? = null
    var right: TreeNode? = null

    constructor()

    constructor(x: Int) {
        `val` = x
    }

    constructor(x: Int, left: TreeNode?, right: TreeNode?) {
        `val` = x
        this.left = left
        this.right = right
    }


    companion object {
        // 按照力扣的序列化规则输入生成二叉树，返回根节点
        fun createRoot(nums: Array<Int?>): TreeNode? {
            if (nums.size == 0) {
                return null
            }
            val root = TreeNode(nums[0]!!)
            val tree = arrayOfNulls<TreeNode>(nums.size)
            tree[0] = root
            for (i in 1 until nums.size) {
                if (nums[i] != null) {
                    tree[i] = TreeNode(nums[i]!!)
                }
            }
            for (i in nums.indices) {
                if (tree[i] != null) {
                    if (2 * i + 1 < nums.size) {
                        tree[i]!!.left = tree[2 * i + 1]
                    }
                    if (2 * i + 2 < nums.size) {
                        tree[i]!!.right = tree[2 * i + 2]
                    }
                }
            }
            return root
        }

        fun createRoot2(nums: Array<Int?>): TreeNode? {
            if (nums.isEmpty() || nums[0] == null) return null

            val root = TreeNode(nums[0]!!)
            val queue: Queue<TreeNode> = LinkedList()
            queue.offer(root)

            var index = 1
            while (index < nums.size && queue.isNotEmpty()) {
                val current = queue.poll()

                // 左子节点
                if (index < nums.size) {
                    if (nums[index] != null) {
                        current.left = TreeNode(nums[index]!!)
                        queue.offer(current.left)
                    }
                    index++
                }

                // 右子节点
                if (index < nums.size) {
                    if (nums[index] != null) {
                        current.right = TreeNode(nums[index]!!)
                        queue.offer(current.right)
                    }
                    index++
                }
            }

            return root
        }
    }
}