// Problem: Word Break (LeetCode 139)
// Link: https://leetcode.com/problems/word-break/
// Idea: dp[i] = can s[:i] be segmented? dp[i] = true if any word w in dict
// matches s[i-len(w)..i] AND dp[i-len(w)] is true. O(n * maxWordLen).

import java.util.*;

public class WordBreak {

    public static boolean wordBreak(String s, List<String> wordDict) {
        Set<String> dict = new HashSet<>(wordDict);
        int maxLen = 0;
        for (String w : dict) maxLen = Math.max(maxLen, w.length());
        boolean[] dp = new boolean[s.length() + 1];
        dp[0] = true;
        for (int i = 1; i <= s.length(); i++) {
            for (int len = 1; len <= maxLen && len <= i; len++) {
                if (dp[i - len] && dict.contains(s.substring(i - len, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[s.length()];
    }

    public static void main(String[] args) {
        List<String> dict = Arrays.asList("leet","code");
        System.out.println(wordBreak("leetcode", dict));       // true
        System.out.println(wordBreak("applepenapple", Arrays.asList("apple","pen"))); // true
        System.out.println(wordBreak("catsandog", dict));      // false
    }
}
