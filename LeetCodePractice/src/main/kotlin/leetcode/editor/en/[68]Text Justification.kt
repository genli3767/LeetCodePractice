package leetcode.editor.en

import leetcode.editor.common.print

class TextJustification {

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        fun fullJustify(words: Array<String>, maxWidth: Int): List<String> {
            val lines = mutableListOf<List<String>>()
            var i = 0
            var sum = 0
            var line = mutableListOf<String>()
            while (i < words.size) {
                val curSize = words[i].length
                if (sum + curSize <= maxWidth) {
                    line.add(words[i])
                    sum += words[i].length + 1
                    i++
                } else {
                    sum = 0
                    lines.add(line)
                    line = mutableListOf<String>()
                }
            }
            if (line.isNotEmpty()) {
                lines.add(line)
            }

            val result = mutableListOf<String>()
            for (i in lines.indices) {
                val curLine = lines[i]
                val sum = curLine.sumOf { it.length }
                var totalSpaceCount = maxWidth - sum
                val lineSb = StringBuilder()
                if (i == lines.lastIndex || curLine.size == 1) {
                    // handle last line
                    for (j in curLine.indices) {
                        lineSb.append(curLine[j])
                        if (j != curLine.lastIndex) {
                            lineSb.append(" ")
                            totalSpaceCount--
                        }
                    }
                    lineSb.append(" ".repeat(maxOf(totalSpaceCount, 0)))
                    result.add(lineSb.toString())
                    lineSb.clear()
                } else {
                    // handle other line
                    val lotNum = curLine.size - 1
                    val spacePerLot = totalSpaceCount / lotNum
                    var extraSpaces = totalSpaceCount - lotNum * spacePerLot
                    for (j in curLine.indices) {
                        lineSb.append(curLine[j])
                        if (j != curLine.lastIndex) {
                            lineSb.append(" ".repeat(spacePerLot))
                        }
                        if (extraSpaces > 0) {
                            lineSb.append(" ")
                            extraSpaces--
                        }
                    }
                    result.add(lineSb.toString())
                    lineSb.clear()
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
            val words = arrayOf(
                "Science",
                "is",
                "what",
                "we",
                "understand",
                "well",
                "enough",
                "to",
                "explain",
                "to",
                "a",
                "computer.",
                "Art",
                "is",
                "everything",
                "else",
                "we",
                "do"
            )
            val words2 = arrayOf(
                "What", "must", "be", "acknowledgment", "shall", "be"
            )
            val words3 = arrayOf(
                "ask",
                "not",
                "what",
                "your",
                "country",
                "can",
                "do",
                "for",
                "you",
                "ask",
                "what",
                "you",
                "can",
                "do",
                "for",
                "your",
                "country"
            )
            val words4 = arrayOf("so", "fine", "That", "all", "the", "world", "will", "be", "in", "love", "with")
            val words5 = arrayOf(
                "This",
                "is",
                "an",
                "example",
                "of",
                "text",
                "justification.",
                "This",
                "is",
                "an",
                "example",
                "of",
                "text",
                "justification."
            )

//            println(
//                solution.fullJustify(
//                    words, 20
//                )
//            )
//            solution.fullJustify(
//                words2, 16
//            )
//            solution.fullJustify(
//                words3, 16
//            )
//            solution.fullJustify(
//                words4, 25
//            )
//            solution.fullJustify(
//                words5, 16
//            )
            solution.fullJustify(
                arrayOf("shall", "be"), 16
            ).print()
        }
    }
}