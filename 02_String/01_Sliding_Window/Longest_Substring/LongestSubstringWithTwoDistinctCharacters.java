// Problem: Longest Substring with At Most Two Distinct Characters
// (LeetCode 159)
// Link: https://leetcode.com/problems/longest-substring-with-at-most-k-distinct-characters/
// Idea: K=2 sliding window — count char frequencies, shrink left when a
// third distinct char appears. O(n).

import java.util.*;

public class LongestSubstringWithTwoDistinctCharacters {

    public static int lengthOfLongestSubstringTwoDistinct(String s) {
        Map<Character, Integer> freq = new HashMap<>();
        int left = 0, best = 0;
        for (int right = 0; right < s.length(); right++) {
            freq.merge(s.charAt(right), 1, Integer::sum);
            while (freq.size() > 2) {
                char out = s.charAt(left++);
                freq.merge(out, -1, Integer::sum);
                if (freq.get(out) == 0) freq.remove(out);
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstringTwoDistinct("eceba"));   // 3
        System.out.println(lengthOfLongestSubstringTwoDistinct("ccaabbb")); // 5
    }
}
