// Problem: Find All Anagrams in a String (LeetCode 438)
// Link: https://leetcode.com/problems/find-all-anagrams-in-a-string/
// Idea: Slide a fixed window of size p.length over s comparing character
// counts. O(n * 26) or O(n) incremental — here simple count-array compare.

import java.util.*;

public class FindAllAnagramsInString {

    public static List<Integer> findAnagrams(String s, String p) {
        List<Integer> res = new ArrayList<>();
        int n = s.length(), m = p.length();
        if (m > n) return res;
        int[] need = new int[26], have = new int[26];
        for (int i = 0; i < m; i++) {
            need[p.charAt(i) - 'a']++;
            have[s.charAt(i) - 'a']++;
        }
        if (Arrays.equals(need, have)) res.add(0);
        for (int i = m; i < n; i++) {
            have[s.charAt(i) - 'a']++;
            have[s.charAt(i - m) - 'a']--;
            if (Arrays.equals(need, have)) res.add(i - m + 1);
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(findAnagrams("cbaebabacd", "abc")); // [0, 6]
        System.out.println(findAnagrams("af", "be"));         // []
    }
}
