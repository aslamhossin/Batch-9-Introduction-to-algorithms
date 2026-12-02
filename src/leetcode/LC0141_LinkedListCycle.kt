package leetcode

// Issue #41 — LC #141: Linked List Cycle (Floyd's Fast/Slow Pointers, O(n) Time, O(1) Space)
class ListNode(var `val`: Int) {
    var next: ListNode? = null
}

fun hasCycle(head: ListNode?): Boolean {
    var slowPtr = head
    var fastPtr = head
    while (slowPtr != null && fastPtr != null && fastPtr.next != null) {
        slowPtr = slowPtr.next
        fastPtr = fastPtr.next?.next
        if (slowPtr == fastPtr) return true
    }
    return false
}

fun main() {
    // Test 1: [3, 2, 0, -4] with tail -> index 1 (cycle)
    val n1 = ListNode(3)
    val n2 = ListNode(2)
    val n3 = ListNode(0)
    val n4 = ListNode(-4)
    n1.next = n2; n2.next = n3; n3.next = n4; n4.next = n2
    println(hasCycle(n1)) // Expected: true

    // Test 2: [1, 2] with tail -> index 0 (cycle)
    val a1 = ListNode(1)
    val a2 = ListNode(2)
    a1.next = a2; a2.next = a1
    println(hasCycle(a1)) // Expected: true

    // Test 3: [1, 2, 3] no cycle
    val b1 = ListNode(1); val b2 = ListNode(2); val b3 = ListNode(3)
    b1.next = b2; b2.next = b3
    println(hasCycle(b1)) // Expected: false

    // Test 4: empty list
    println(hasCycle(null)) // Expected: false
}
