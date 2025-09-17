package leetcode.editor.en

import leetcode.editor.common.*

class ReverseBits {

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        fun reverseBits(n: Int): Int {
            val sb = StringBuilder()
            var cur = n
            var sum = 0
            while (cur > 0) {
                val bit = cur % 2
                sb.append(bit)
                cur /= 2
                sum = (sum shl 1) + bit
            }
            return sum shl (32 - sb.length)
        }
    }
    //leetcode submit region end(Prohibit modification and deletion)

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val solution = Solution()
            // put your test code here
            println(solution.reverseBits(43261596))
            println(solution.reverseBits(2147483644))
        }
    }
}