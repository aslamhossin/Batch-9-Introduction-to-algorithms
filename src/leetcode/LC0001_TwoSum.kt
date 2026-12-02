package leetcode

// LC #1: Two Sum (HashMap value -> index, O(n) Time, O(n) Space)
fun twoSum(nums: IntArray, target: Int): IntArray {
    val map = mutableMapOf<Int, Int>()
    for (i in 0..<nums.size) {
        val complement = target - nums[i]
        val prevIndex = map[complement]
        if (prevIndex != null) {
            return intArrayOf(prevIndex, i)
        }
        map[nums[i]] = i
    }
    return intArrayOf()
}

fun main() {
    println(twoSum(intArrayOf(2, 7, 11, 15), 9).contentToString()) // Expected: [0, 1]
    println(twoSum(intArrayOf(3, 2, 4), 6).contentToString())      // Expected: [1, 2]
    println(twoSum(intArrayOf(3, 3), 6).contentToString())         // Expected: [0, 1]
}
