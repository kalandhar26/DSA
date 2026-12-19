// Problem: Substring with Concatenation of All Words (LeetCode 30)
// Link: https://leetcode.com/problems/substring-with-concatenation-of-all-words/
// Idea: All words have length L. For each start offset mod L, slide a
// window word-by-word tracking how many words match `need` exactly.
// When matched == wordCount, the window start is an answer. O(n * L).

import java.util.*;

public class SubstringWithConcatenationOfAllWords {

    public static List<Integer> findSubstring(String s, String[] words) {
        List<Integer> res = new ArrayList<>();
        if (words.length == 0) return res;
        int L = words[0].length(), wc = words.length, n = s.length();
        if (n < L * wc) return res;
        Map<String, Integer> need = new HashMap<>();
        for (String w : words) need.merge(w, 1, Integer::sum);
        for (int start = 0; start < L; start++) {
            Map<String, Integer> have = new HashMap<>();
            int left = start, matched = 0;
            for (int i = start; i + L <= n; i += L) {
                String w = s.substring(i, i + L);
                if (need.containsKey(w)) {
                    have.merge(w, 1, Integer::sum);
                    if (have.get(w) <= need.get(w)) matched++;
                }
                while ((i - left) / L >= wc) { // window too big -> evict oldest
                    String out = s.substring(left, left + L);
                    if (need.containsKey(out)) {
                        have.merge(out, -1, Integer::sum);
                        if (have.get(out) < need.get(out)) matched--;
                    }
                    left += L;
                }
                if (matched == wc) res.add(left);
            }
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(findSubstring("barfoothefoobarman",
            new String[]{"foo", "bar"})); // [0, 9]
        System.out.println(findSubstring("wordgoodgoodgoodbest", "word wordgood good best wordgoodgoodgood word".split(" ")));
        // [8, 10] depending on word multiset
    }
}
