// Problem: Word Break II (LeetCode 140)
// Link: https://leetcode.com/problems/word-break-ii/
// Idea: Memoized DFS — at each position, try every word in dict that is a
// prefix; recurse on remainder; memoize dead ends. Returns ALL segmentations.
// O(2^n) worst.

import java.util.*;

public class WordBreakII {

    private Map<Integer, List<String>> memo = new HashMap<>();

    public List<String> wordBreak(String s, List<String> wordDict) {
        memo.clear();
        return dfs(s, wordDict, 0);
    }

    private List<String> dfs(String s, List<String> dict, int start) {
        if (start == s.length()) return Collections.singletonList("");
        if (memo.containsKey(start)) return memo.get(start);
        List<String> res = new ArrayList<>();
        for (String w : dict) {
            if (s.startsWith(w, start)) {
                List<String> rest = dfs(s, dict, start + w.length());
                for (String r : rest) {
                    res.add(w + (r.isEmpty() ? "" : " " + r));
                }
            }
        }
        memo.put(start, res);
        return res;
    }

    public static void main(String[] args) {
        WordBreakII w = new WordBreakII();
        List<String> dict = Arrays.asList("cat","cats","and","sand","dog");
        System.out.println(w.wordBreak("catsanddog", dict));
        // [cats and dog, cat sand dog]
    }
}
