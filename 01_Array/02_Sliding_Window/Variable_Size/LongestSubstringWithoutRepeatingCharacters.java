// Problem: Longest Substring Without Repeating Characters (LeetCode 3)
// Link: https://leetcode.com/problems/longest-substring-without-repeating-characters/
// Idea: Variable-size window [left, right]. Store last seen index of each
// char; when a repeat appears, jump left just past its previous occurrence.
// O(n) time, O(alphabet) space.

import java.util.*;

public class LongestSubstringWithoutRepeatingCharacters {

    public static int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> last = new HashMap<>();
        int left = 0, best = 0;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            if (last.containsKey(c) && last.get(c) >= left) {
                left = last.get(c) + 1; // repeat inside window -> shrink
            }
            last.put(c, right);
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstring("abcabcbb"));   // 3
        System.out.println(lengthOfLongestSubstring("bbbbb"));      // 1
        System.out.println(lengthOfLongestSubstring("pwwkew"));     // 3
    }
}
