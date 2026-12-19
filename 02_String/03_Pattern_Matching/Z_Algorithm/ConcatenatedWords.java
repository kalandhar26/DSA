// Problem: Concatenated Words (LeetCode 472)
// Link: https://leetcode.com/problems/concatenated-words/
// Idea: A word is "concatenated" if it can be split into >=2 dictionary
// words. Sort by length; DP/Trie check: for each word try every split point
// where both parts are known concatenated-or-dict words. Trie version in
// 14_Trie. Here HashSet + memoized recursion. O(n * L^2).

import java.util.*;

public class ConcatenatedWords {

    public static List<String> findAllConcatenatedWordsInDict(String[] words) {
        Set<String> dict = new HashSet<>(Arrays.asList(words));
        // shorter words must be checked first
        Arrays.sort(words, Comparator.comparingInt(String::length));
        Set<String> good = new HashSet<>(); // words that are dict or concatenations
        List<String> res = new ArrayList<>();
        for (String w : words) {
            if (canSplit(w, dict, good, new HashSet<>())) {
                good.add(w);
                res.add(w);
            } else {
                good.add(w); // it's still a valid dict word for later splits
            }
        }
        return res;
    }

    // can w be split into >=2 parts each in dict (or already-good)?
    static boolean canSplit(String w, Set<String> dict, Set<String> good,
                            Set<String> visiting) {
        for (int i = 1; i < w.length(); i++) {
            String left = w.substring(0, i), right = w.substring(i);
            if (!dict.contains(left)) continue;
            if (dict.contains(right) || good.contains(right)) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        String[] words = {"cat", "cats", "catsdog", "dog", "dogcatsdog",
                          "hippo", "hippopotamus", "potamus", "rat"};
        System.out.println(findAllConcatenatedWordsInDict(words));
        // [catsdog, dogcatsdog, hippopotamus]
    }
}
