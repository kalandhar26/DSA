// Problem: Anagram Substring Search (GeeksforGeeks — pattern search)
// Link: https://www.geeksforgeeks.org/problems/search-pattern0205/1
// Idea: Find all start indices where a substring of text is an anagram of
// pattern. Fixed-size window + frequency compare, like Find All Anagrams.
// O(n + m*alphabet).

import java.util.*;

public class AnagramSubstringSearch {

    public static List<Integer> search(String text, String pat) {
        List<Integer> res = new ArrayList<>();
        int n = text.length(), m = pat.length();
        if (m > n) return res;
        int[] need = new int[26], have = new int[26];
        for (int i = 0; i < m; i++) {
            need[pat.charAt(i) - 'a']++;
            have[text.charAt(i) - 'a']++;
        }
        if (Arrays.equals(need, have)) res.add(0);
        for (int i = m; i < n; i++) {
            have[text.charAt(i) - 'a']++;
            have[text.charAt(i - m) - 'a']--;
            if (Arrays.equals(need, have)) res.add(i - m + 1);
        }
        return res;
    }

    public static void main(String[] args) {
        // GFG example: text="xbananabay", pat="ban" -> indices of anagrams
        System.out.println(search("xbananabay", "ban")); // [1, 5]  ("ban", "nab")
    }
}
