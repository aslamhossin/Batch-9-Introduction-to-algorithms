package leetcode

fun insert(intervals: Array<IntArray>, newInterval: IntArray): Array<IntArray> {
    val result = mutableListOf<IntArray>()
    var i = 0
    val n = intervals.size
    var newStart = newInterval[0]
    var newEnd = newInterval[1]

    // Phase 1: strictly before newInterval (b_i < newStart)
    while (i < n && intervals[i][1] < newStart) {
        result.add(intervals[i++])
    }

    // Phase 2: overlapping (a_i <= newEnd) -> convex hull union
    while (i < n && intervals[i][0] <= newEnd) {
        newStart = minOf(newStart, intervals[i][0])
        newEnd = maxOf(newEnd, intervals[i][1])
        i++
    }
    result.add(intArrayOf(newStart, newEnd))

    // Phase 3: strictly after newInterval
    while (i < n) {
        result.add(intervals[i++])
    }

    return result.toTypedArray()
}

fun main() {
    val ans1 = insert(arrayOf(intArrayOf(1, 3), intArrayOf(6, 9)), intArrayOf(2, 5))
    println(ans1.joinToString(", ") { it.contentToString() }) // Expected: [1, 5], [6, 9]

    val ans2 = insert(
        arrayOf(intArrayOf(1, 2), intArrayOf(3, 5), intArrayOf(6, 7), intArrayOf(8, 10), intArrayOf(12, 16)),
        intArrayOf(4, 8)
    )
    println(ans2.joinToString(", ") { it.contentToString() }) // Expected: [1, 2], [3, 10], [12, 16]
}
