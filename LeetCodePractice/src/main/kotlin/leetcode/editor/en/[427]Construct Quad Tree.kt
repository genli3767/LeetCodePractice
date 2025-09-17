package leetcode.editor.en

class ConstructQuadTree {

    class Node(var `val`: Boolean, var isLeaf: Boolean) {
        var topLeft: Node? = null
        var topRight: Node? = null
        var bottomLeft: Node? = null
        var bottomRight: Node? = null
    }

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        fun construct1(grid: Array<IntArray>): Node? {
            fun buildTree(g: Array<IntArray>): Node? {
                if (g.isEmpty()) return null
                val m = g.size
                val n = g[0].size
                val count = m * n
                val sum = g.flatMap { it.map { it } }.sum()
                if (sum == count || sum == 0) {
                    return Node(sum > 0, true)
                }

                val tl = g.filterIndexed { idx, v ->
                    idx < m / 2
                }.map {
                    it.filterIndexed { idx, _ ->
                        idx < n / 2
                    }.toIntArray()
                }.toTypedArray<IntArray>()
                val tr = g.filterIndexed { idx, v ->
                    idx < m / 2
                }.map {
                    it.filterIndexed { idx, _ ->
                        idx >= n / 2
                    }.toIntArray()
                }.toTypedArray<IntArray>()
                val bl = g.filterIndexed { idx, v ->
                    idx >= m / 2
                }.map {
                    it.filterIndexed { idx, _ ->
                        idx < n / 2
                    }.toIntArray()
                }.toTypedArray<IntArray>()
                val br = g.filterIndexed { idx, v ->
                    idx >= m / 2
                }.map {
                    it.filterIndexed { idx, _ ->
                        idx >= n / 2
                    }.toIntArray()
                }.toTypedArray<IntArray>()

                val node = Node(sum > 0, false)
                node.topLeft = buildTree(tl)
                node.topRight = buildTree(tr)
                node.bottomLeft = buildTree(bl)
                node.bottomRight = buildTree(br)
                return node
            }
            return buildTree(grid)
        }

        fun construct(grid: Array<IntArray>): Node? {
            fun buildTree(m: Int, n: Int, size: Int): Node? {
                if (grid.isEmpty()) return null

                var sum = 0
                for (i in m until m + size) {
                    for (j in n until n + size) {
                        sum += grid[i][j]
                    }
                }

                if (sum == size * size || sum == 0) {
                    return Node(sum > 0, true)
                }

                val node = Node(sum > 0, false)
                node.topLeft = buildTree(m, n, size / 2)
                node.topRight = buildTree(m, n + size / 2, size / 2)
                node.bottomLeft = buildTree(m + size / 2, n, size / 2)
                node.bottomRight = buildTree(m + size / 2, n + size / 2, size / 2)
                return node
            }
            return buildTree(0, 0, grid.size)
        }
    }
    //leetcode submit region end(Prohibit modification and deletion)

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val solution = Solution()
            // put your test code here
            val construct = solution.construct(
                arrayOf(
                    intArrayOf(1, 1, 1, 1, 0, 0, 0, 0),
                    intArrayOf(1, 1, 1, 1, 0, 0, 0, 0),
                    intArrayOf(1, 1, 1, 1, 1, 1, 1, 1),
                    intArrayOf(1, 1, 1, 1, 1, 1, 1, 1),
                    intArrayOf(1, 1, 1, 1, 0, 0, 0, 0),
                    intArrayOf(1, 1, 1, 1, 0, 0, 0, 0),
                    intArrayOf(1, 1, 1, 1, 0, 0, 0, 0),
                    intArrayOf(1, 1, 1, 1, 0, 0, 0, 0),
                )
            )
            construct
        }
    }
}