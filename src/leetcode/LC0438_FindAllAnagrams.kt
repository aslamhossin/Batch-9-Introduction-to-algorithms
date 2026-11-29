package leetcode

fun findAnagrams(s: String, p: String): List<Int> {
    if (s.length < p.length) return emptyList()

    val result = mutableListOf<Int>()
    val matcher = IntArray(26)
    val window = IntArray(26)

    for (ch in p) {
        matcher[ch - 'a']++
    }
    val k = p.length
    for (r in s.indices) {
        window[s[r] - 'a']++
        if (r >= k) {
            window[s[r - k] - 'a']--
        }
        if (r >= k - 1 && window.contentEquals(matcher)) {
            result.add(r - k + 1)
        }

    }

    return result
}

fun main() {
    println(findAnagrams("cbaebabacd", "abc")) // Expected: [0, 6]
    println(findAnagrams("abab", "ab"))        // Expected: [0, 1, 2]
}
