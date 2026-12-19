// Problem: Longest Duplicate Substring (LeetCode 1044)
// Link: https://leetcode.com/problems/longest-duplicate-substring/
// Idea: Rabin-Karp + binary search on length L. Hash every window of length
// L; a repeated hash (verified by direct compare to avoid collisions)
// means a duplicate exists. Find max feasible L, then re-extract it.
// O(n log n * verify).

import java.util.*;

public class LongestDuplicateSubstring {

    public static String longestDupSubstring(String s) {
        int n = s.length();
        int lo = 1, hi = n - 1, ans = 0;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (search(s, mid) != -1) {
                ans = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        if (ans == 0) return "";
        int idx = search(s, ans);
        return s.substring(idx, idx + ans);
    }

    // returns start index of a repeated substring of length len, else -1
    static int search(String s, int len) {
        Map<Long, Integer> map = new HashMap<>();
        long base = 31, mod = (long) 1e9 + 7, pow = 1;
        for (int i = 1; i < len; i++) pow = pow * base % mod;
        long hash = 0;
        for (int i = 0; i < s.length(); i++) {
            hash = (hash * base + s.charAt(i)) % mod;
            if (i >= len) {
                hash = (hash - s.charAt(i - len) * pow % mod + mod) % mod;
            }
            if (i >= len - 1) {
                Integer prev = map.putIfAbsent(hash, i - len + 1);
                if (prev != null
                    && s.substring(prev, prev + len)
                         .equals(s.substring(i - len + 1, i + 1)))
                    return prev;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(longestDupSubstring("banana")); // "ana"
        System.out.println(longestDupSubstring("abcd"));   // ""
    }
}
