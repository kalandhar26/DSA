// Problem: Minimum Window Substring (LeetCode 76)
// Link: https://leetcode.com/problems/minimum-window-substring/
// Idea: Identical sliding-window coverage as SmallestWindowContainingSubstring
// (same problem, LeetCode numbering). Expand right, shrink left while the
// window still covers all chars of t. O(n).

import java.util.*;

public class MinimumWindowSubstring {

    public static String minWindow(String s, String t) {
        if (s.length() < t.length()) return "";
        Map<Character, Integer> need = new HashMap<>();
        for (char c : t.toCharArray()) need.merge(c, 1, Integer::sum);
        int required = need.size();
        Map<Character, Integer> have = new HashMap<>();
        int formed = 0, left = 0, bestLen = Integer.MAX_VALUE, start = -1;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            if (need.containsKey(c)) {
                have.merge(c, 1, Integer::sum);
                if (have.get(c).equals(need.get(c))) formed++;
            }
            while (formed == required) {
                if (right - left + 1 < bestLen) {
                    bestLen = right - left + 1;
                    start = left;
                }
                char out = s.charAt(left++);
                if (need.containsKey(out)) {
                    have.merge(out, -1, Integer::sum);
                    if (have.get(out) < need.get(out)) formed--;
                }
            }
        }
        return start == -1 ? "" : s.substring(start, start + bestLen);
    }

    public static void main(String[] args) {
        System.out.println(minWindow("ADOBECODEBANC", "ABC")); // BANC
        System.out.println(minWindow("a", "a"));               // a
        System.out.println(minWindow("a", "aa"));              // ""
    }
}
