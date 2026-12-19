// Problem: Find All Anagrams in a String — Rabin-Karp view (LeetCode 438)
// Link: https://leetcode.com/problems/find-all-anagrams-in-a-string/
// Idea: Treat each window's char counts as a polynomial hash; slide and
// compare hashes + verify. Here implemented with the frequency-array
// formulation (equivalent rolling comparison). O(n).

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
    }
}
