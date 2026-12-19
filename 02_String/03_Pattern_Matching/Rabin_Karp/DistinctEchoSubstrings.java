// Problem: Distinct Echo Substrings (LeetCode 1316)
// Link: https://leetcode.com/problems/distinct-echo-substrings/
// Idea: Count distinct substrings t where t = w + w (two identical halves).
// For each half-length L, slide a window of length 2L and compare the two
// halves via rolling hash; collect distinct full substrings in a set.
// O(n^2) hash recompute kept simple for clarity.

import java.util.*;

public class DistinctEchoSubstrings {

    public static int distinctEchoSubstrings(String text) {
        int n = text.length();
        Set<String> res = new HashSet<>();
        for (int L = 1; L <= n / 2; L++) {
            for (int i = 0; i + 2 * L <= n; i++) {
                if (text.substring(i, i + L).equals(text.substring(i + L, i + 2 * L))) {
                    res.add(text.substring(i, i + 2 * L));
                }
            }
        }
        return res.size();
    }

    public static void main(String[] args) {
        System.out.println(distinctEchoSubstrings("abcabcabc")); // 3
        System.out.println(distinctEchoSubstrings("abcdef"));    // 0
    }
}
