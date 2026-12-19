// Problem: Longest Common Subsequence (LeetCode 1143)
// Link: https://leetcode.com/problems/longest-common-subsequence/
// Idea: Classic 2D DP: dp[i][j] = LCS of s1[:i], s2[:j].
// Match -> dp[i-1][j-1]+1; else max(dp[i-1][j], dp[i][j-1]).
// Space-optimized to 1D row. O(mn).

public class LongestCommonSubsequence {

    public static int longestCommonSubsequence(String text1, String text2) {
        int m = text1.length(), n = text2.length();
        int[] dp = new int[n + 1];
        for (int i = 1; i <= m; i++) {
            int prevDiag = 0;
            for (int j = 1; j <= n; j++) {
                int temp = dp[j];
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    dp[j] = prevDiag + 1;
                } else {
                    dp[j] = Math.max(dp[j], dp[j - 1]);
                }
                prevDiag = temp;
            }
        }
        return dp[n];
    }

    public static void main(String[] args) {
        System.out.println(longestCommonSubsequence("abcde", "ace")); // 3
        System.out.println(longestCommonSubsequence("abc", "abc"));   // 3
        System.out.println(longestCommonSubsequence("abc", "def"));   // 0
    }
}
