package leetcode

import kotlin.math.max
import kotlin.math.min

// Issue #37 — LC #42: Trapping Rain Water (Prefix/Suffix Max Arrays, O(n) Time, O(n) Space)
fun trap(height: IntArray): Int {
    val n = height.size
    val leftMax = IntArray(n)
    leftMax[0] = height[0]
    val rightMax = IntArray(n)
    rightMax[n - 1] = height[n - 1]
    
    for (i in 1..<n){
        leftMax[i] = max(leftMax[i-1],height[i])
    }
    
    for (i in (n-2) downTo 0){
        rightMax[i] = max(rightMax[i+1],height[i])
    }
    
    var water =0
    for (i in 0..<n){
        water+= min(leftMax[i],rightMax[i]) - height[i]
    }

    return water
}

fun main() {
    println(trap(intArrayOf(0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1))) // Expected: 6
    println(trap(intArrayOf(4, 2, 0, 3, 2, 5)))                   // Expected: 9
    println(trap(intArrayOf(3, 0, 2, 0, 4)))                      // Expected: 7
}
