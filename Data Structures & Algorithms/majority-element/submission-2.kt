class Solution {
    fun majorityElement(nums: IntArray): Int {
         var k = 1
    for (i in nums.indices) {
        for (j in i + 1 until nums.size) {
            if (nums[j] == nums[i]) {
                k++
            }
        }
        if (k > nums.size / 2 ) return nums[i]
    }
    return 0
    }
}
