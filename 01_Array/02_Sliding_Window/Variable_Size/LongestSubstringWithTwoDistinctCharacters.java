// Problem: Longest Substring With At Most Two Distinct Characters (LintCode)
// Link: https://www.lintcode.com/problem/longest-substring-with-at-most-two-distinct-characters/description
// Idea: K=2 special case — identical sliding window with a 2-entry map.
// O(n). (Same pattern as Fruit Into Baskets / K-distinct version.)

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
        System.out.println(lengthOfLongestSubstringTwoDistinct("eceba"));  // 3
        System.out.println(lengthOfLongestSubstringTwoDistinct("ccaabbb")); // 5
    }
}
