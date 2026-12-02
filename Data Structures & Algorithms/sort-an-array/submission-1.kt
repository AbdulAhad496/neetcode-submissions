class Solution {
    fun sortArray(nums: IntArray): IntArray {
        mergeSort(nums)
        return nums
    }
    fun mergeSort(nums: IntArray) {
    if (nums.size <= 1) return

    val mid = nums.size / 2
    val left = nums.copyOfRange(0, mid)
    val right = nums.copyOfRange(mid, nums.size)

    mergeSort(left)
    mergeSort(right)

    merge(nums, left, right)
}

private fun merge(nums: IntArray, left: IntArray, right: IntArray) {
    var i = 0 // left index
    var j = 0 // right index
    var k = 0 // main array index

    while (i < left.size && j < right.size) {
        if (left[i] <= right[j]) {
            nums[k++] = left[i++]
        } else {
            nums[k++] = right[j++]
        }
    }

    while (i < left.size) nums[k++] = left[i++]
    while (j < right.size) nums[k++] = right[j++]
}
}
