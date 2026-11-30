package leetcode

// Issue #32 — LC #304: Range Sum Query 2D - Immutable (0-indexed single-loop m x n Prefix Sum)
class NumMatrix(matrix: Array<IntArray>) {
    private var prefix: Array<IntArray> = emptyArray()

    init {
        if (matrix.isNotEmpty() && matrix[0].isNotEmpty()) {
            val m = matrix.size
            val n = matrix[0].size
            prefix = Array(m) { IntArray(n) }

            for (i in 0..<m) {
                for (j in 0..<n) {
                    val top = if (i > 0) prefix[i - 1][j] else 0
                    val left = if (j > 0) prefix[i][j - 1] else 0
                    val topLeft = if (i > 0 && j > 0) prefix[i - 1][j - 1] else 0

                    prefix[i][j] = matrix[i][j] + top + left - topLeft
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
