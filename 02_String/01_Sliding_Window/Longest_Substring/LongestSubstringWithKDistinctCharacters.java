// Problem: Longest Substring With At Most K Distinct Characters
// (LeetCode 340)
// Link: https://leetcode.com/problems/longest-substring-with-at-most-k-distinct-characters/
// Idea: General K-distinct sliding window — same as the 2-distinct version
// with a parameter K. O(n).

import java.util.*;

public class LongestSubstringWithKDistinctCharacters {

    public static int lengthOfLongestSubstringKDistinct(String s, int k) {
        Map<Character, Integer> freq = new HashMap<>();
        int left = 0, best = 0;
        for (int right = 0; right < s.length(); right++) {
            freq.merge(s.charAt(right), 1, Integer::sum);
            while (freq.size() > k) {
                char out = s.charAt(left++);
                freq.merge(out, -1, Integer::sum);
                if (freq.get(out) == 0) freq.remove(out);
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstringKDistinct("eceba", 3)); // 4
        System.out.println(lengthOfLongestSubstringKDistinct("world", 4));  // 4
    }
}
