package leetcode

// Issue #32 — LC #304: Range Sum Query 2D - Immutable (0-indexed m x n Prefix Sum)
class NumMatrix(matrix: Array<IntArray>) {
    private val prefix: Array<IntArray>

    init {
        val m = matrix.size
        val n = if (m == 0) 0 else matrix[0].size
        prefix = Array(m) { IntArray(n) }

        if (m > 0 && n > 0) {
            prefix[0][0] = matrix[0][0]
            for (c in 1..<n) {
                prefix[0][c] = prefix[0][c - 1] + matrix[0][c]
            }
            for (r in 1..<m) {
                prefix[r][0] = prefix[r - 1][0] + matrix[r][0]
            }
            for (r in 1..<m) {
                for (c in 1..<n) {
                    prefix[r][c] = matrix[r][c] +
                        prefix[r - 1][c] +
                        prefix[r][c - 1] -
                        prefix[r - 1][c - 1]
                }
            }
        }
    }

    fun sumRegion(row1: Int, col1: Int, row2: Int, col2: Int): Int {
        val total = prefix[row2][col2]
        val top = if (row1 > 0) prefix[row1 - 1][col2] else 0
        val left = if (col1 > 0) prefix[row2][col1 - 1] else 0
        val topLeft = if (row1 > 0 && col1 > 0) prefix[row1 - 1][col1 - 1] else 0
        return total - top - left + topLeft
    }
}

fun main() {
    val matrix = arrayOf(
        intArrayOf(3, 0, 1, 4, 2),
        intArrayOf(5, 6, 3, 2, 1),
        intArrayOf(1, 2, 0, 1, 5),
        intArrayOf(4, 1, 0, 1, 7),
        intArrayOf(1, 0, 3, 0, 5)
    )
    val nm = NumMatrix(matrix)
    println(nm.sumRegion(2, 1, 4, 3)) // Expected: 8
    println(nm.sumRegion(1, 1, 2, 2)) // Expected: 11
    println(nm.sumRegion(1, 2, 2, 4)) // Expected: 12
    println(nm.sumRegion(0, 0, 1, 1)) // Expected: 14

    val single = NumMatrix(arrayOf(intArrayOf(-1)))
    println(single.sumRegion(0, 0, 0, 0)) // Expected: -1
}
