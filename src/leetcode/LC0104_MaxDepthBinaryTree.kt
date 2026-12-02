package leetcode

import kotlin.math.max

// Issue #44 — LC #104: Maximum Depth of Binary Tree (Tree DFS, O(n) Time, O(h) Space)
class TreeNode(var `val`: Int) {
    var left: TreeNode? = null
    var right: TreeNode? = null
}

fun maxDepth(root: TreeNode?): Int {
    if (root == null) return 0
    return 1 + max(maxDepth(root.left), maxDepth(root.right))
}

fun main() {
    // Test 1: [3, 9, 20, null, null, 15, 7] -> Expected: 3
    val root1 = TreeNode(3).apply {
        left = TreeNode(9)
        right = TreeNode(20).apply {
            left = TreeNode(15)
            right = TreeNode(7)
        }
    }
    println(maxDepth(root1))

    // Test 2: [1, null, 2] -> Expected: 2
    val root2 = TreeNode(1).apply { right = TreeNode(2) }
    println(maxDepth(root2))

    // Test 3: empty tree -> Expected: 0
    println(maxDepth(null))
}
