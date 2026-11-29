package leetcode

// User's LeetCode Accepted solution (for positive 32-bit n: 1 <= n <= 2^31 - 1)
fun hammingWeight(n: Int): Int {
    var result = 0
    var current = n
    while (current > 0) {
        result += current % 2
        current = current shr 1
    }
    return result
}

// Interview follow-up: handles negative/unsigned 32-bit ints & skips 0-bits (Brian Kernighan)
fun hammingWeightKernighan(n: Int): Int {
    var current = n
    var result = 0
    while (current != 0) {
        current = current and (current - 1)
        result++
    }
    return result
}

fun main() {
    println(hammingWeight(11))                   // Expected: 3
    println(hammingWeight(128))                  // Expected: 1
    println(hammingWeight(2147483645))           // Expected: 30
    println(hammingWeightKernighan(-3))          // Expected: 31
}
