// Problem: Distinct Subsequences (LeetCode 115)
// Link: https://leetcode.com/problems/distinct-subsequences/
// Idea: dp[i][j] = ways s[:i] forms t[:j]. Match s[i-1]==t[j-1]:
// dp[i][j] = dp[i-1][j] (skip s char) + dp[i-1][j-1] (use it).
// Else dp[i][j] = dp[i-1][j]. 1D DP with care for t index. O(mn).

public class DistinctSubsequences {

    public static int numDistinct(String s, String t) {
        int m = s.length(), n = t.length();
        int[] dp = new int[n + 1];
        dp[0] = 1; // empty t is subsequence of anything
        for (int i = 1; i <= m; i++) {
            for (int j = Math.min(i, n); j >= 1; j--) { // backwards keeps prev row
                if (s.charAt(i - 1) == t.charAt(j - 1)) {
                    dp[j] += dp[j - 1];
                }
            }
        }
        return dp[n];
    }

    public static void main(String[] args) {
        System.out.println(numDistinct("rabbbit", "rabbit")); // 3
        System.out.println(numDistinct("babgbag", "bag"));    // 5
    }
}
