package leetcode.editor.en

class SortAnArray {

    //leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        fun sortArrayQSort(nums: IntArray): IntArray {
            // quick sort
            fun qSort(start: Int, end: Int) {
                if (start >= end) return
                var left = start
                var right = end
                val pivot = nums[start]
                while (left < right) {
                    while (left < right && nums[right] >= pivot) {
                        right--
                    }
                    while (left < right && nums[left] <= pivot) {
                        left++
                    }
                    val temp = nums[left]
                    nums[left] = nums[right]
                    nums[right] = temp
                }
                nums[start] = nums[left]
                nums[left] = pivot

                qSort(start, left - 1)
                qSort(left + 1, end)
            }
            qSort(0, nums.size - 1)
            return nums
        }

        fun sortArray(nums: IntArray): IntArray {
            //merge sort

            fun mergeSort(start: Int, end: Int) {
                if(start>=end) return

                val mid = (start + end) / 2
                mergeSort(start, mid)
                mergeSort(mid + 1, end)
                // left and right parts are ordered
                val temp = IntArray(end - start + 1)
                var i = start
                var j = mid + 1
                var k = 0
                while (i <= mid && j <= end) {
                    if (nums[i] < nums[j]) {
                        temp[k++] = nums[i]
                        i++
                    } else {
                        temp[k++] = nums[j]
                        j++
                    }
                }
                while (i <= mid) {
                    temp[k++] = nums[i++]
                }
                while (j <= end) {
                    temp[k++] = nums[j++]
                }

                for (idx in temp.indices) {
                    nums[start + idx] = temp[idx]
                }
            }

            mergeSort(0, nums.size - 1)
            return nums
        }

    }
    //leetcode submit region end(Prohibit modification and deletion)

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val solution = Solution()
            // put your test code here
            solution.sortArray(
                intArrayOf(5, 1, 1, 2, 0, 0)
            )
        }
    }
}