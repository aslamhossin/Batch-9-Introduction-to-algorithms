package leetcode

// Issue #36 — LC #76: Minimum Window Substring (Unicode-safe HashMap + have/required Sliding Window)
fun minWindow(s: String, t: String): String {
    if (t.isEmpty() || s.length < t.length) return ""

    val need = HashMap<Char, Int>()
    for (ch in t) {
        need[ch] = need.getOrDefault(ch, 0) + 1
    }

    val window = HashMap<Char, Int>()
    var have = 0
    val required = need.size
    var l = 0
    var bestStart = 0
    var bestLen = Int.MAX_VALUE

    for (r in s.indices) {
        val ch = s[r]
        window[ch] = window.getOrDefault(ch, 0) + 1
        if (ch in need && window[ch] == need[ch]) {
            have++
        }

        while (have == required) {
            val len = r - l + 1
            if (len < bestLen) {
                bestLen = len
                bestStart = l
            }

            val leftChar = s[l]
            window[leftChar] = window[leftChar]!! - 1
            if (leftChar in need && window[leftChar]!! < need[leftChar]!!) {
                have--
            }
            l++
        }
    }

    return if (bestLen == Int.MAX_VALUE) "" else s.substring(bestStart, bestStart + bestLen)
}

fun main() {
    println(minWindow("ADOBECODEBANC", "ABC")) // Expected: BANC
    println(minWindow("a", "a"))               // Expected: a
    println(minWindow("a", "aa"))              // Expected: (empty string)
    println(minWindow("কখআবগআবক", "আবক"))      // Unicode test — Expected: আবক
}
