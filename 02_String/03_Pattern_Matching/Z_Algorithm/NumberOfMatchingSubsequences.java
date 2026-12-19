// Problem: Number of Matching Subsequences (LeetCode 792)
// Link: https://leetcode.com/problems/number-of-matching-subsequences/
// Idea: For each word, greedily match it against s using per-character
// position lists + pointer per word. Advance each word's pointer through
// the sorted positions of the needed char. O(s.length + total word length).

import java.util.*;

public class NumberOfMatchingSubsequences {

    public static int numMatchingSubseq(String s, String[] words) {
        // positions[c] = sorted list of indices where c occurs in s
        List<Integer>[] pos = new List[26];
        for (int i = 0; i < 26; i++) pos[i] = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) pos[s.charAt(i) - 'a'].add(i);
        int count = 0;
        for (String w : words) {
            int idx = 0; // current position pointer in s
            boolean ok = true;
            for (char c : w.toCharArray()) {
                List<Integer> list = pos[c - 'a'];
                // binary search first position >= idx
                int p = Collections.binarySearch(list, idx);
                if (p < 0) p = -p - 1;
                if (p == list.size()) { ok = false; break; }
                idx = list.get(p) + 1;
            }
            if (ok) count++;
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(numMatchingSubseq("abcde", new String[]{"a", "bb", "bd", "abe", "abc"}));
        // a, abe, abc -> 3
    }
}
