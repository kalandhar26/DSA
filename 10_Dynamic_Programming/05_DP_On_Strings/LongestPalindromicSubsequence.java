// Problem: Longest Palindromic Subsequence (LeetCode 516)
// Link: https://leetcode.com/problems/longest-palindromic-subsequence/
// Idea: dp[i][j] = LPS of s[i..j]. Match ends -> dp[i+1][j-1]+2;
// else max(dp[i+1][j], dp[i][j-1]). Fill by increasing length. O(n^2).

public class LongestPalindromicSubsequence {

    public static int longestPalindromeSubseq(String s) {
        int n = s.length();
        int[][] dp = new int[n][n];
        for (int i = 0; i < n; i++) dp[i][i] = 1;
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1;
                if (s.charAt(i) == s.charAt(j)) {
                    dp[i][j] = dp[i + 1][j - 1] + 2;
                } else {
                    dp[i][j] = Math.max(dp[i + 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[0][n - 1];
    }

    public static void main(String[] args) {
        System.out.println(longestPalindromeSubseq("bbbab")); // 4 ("bbab")
        System.out.println(longestPalindromeSubseq("cbbd"));  // 2 ("bb")
    }
}
