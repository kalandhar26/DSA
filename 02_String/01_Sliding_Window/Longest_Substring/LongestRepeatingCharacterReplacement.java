// Problem: Longest Repeating Character Replacement (LeetCode 424)
// Link: https://leetcode.com/problems/longest-repeating-character-replacement/
// Idea: A window is fixable if (length - maxCharFreq) <= k. Expand right
// tracking frequencies; shrink left while the window needs > k changes.
// O(n).

import java.util.*;

public class LongestRepeatingCharacterReplacement {

    public static int characterReplacement(String s, int k) {
        Map<Character, Integer> freq = new HashMap<>();
        int left = 0, maxFreq = 0, best = 0;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            freq.put(c, freq.getOrDefault(c, 0) + 1);
            maxFreq = Math.max(maxFreq, freq.get(c));
            while (right - left + 1 - maxFreq > k) {
                char out = s.charAt(left++);
                freq.put(out, freq.get(out) - 1);
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(characterReplacement("ABAB", 2));   // 4
        System.out.println(characterReplacement("AABABBA", 1)); // 4
    }
}
