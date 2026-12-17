class Solution {
    fun getConcatenation(nums: IntArray): IntArray {
        val ans = mutableListOf<Int>()
        for(i in nums){
                ans += i
        }
        for(i in nums){
                ans += i
        }
        return ans.toIntArray()
}
}
