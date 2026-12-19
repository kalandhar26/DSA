// Problem: Strange Printer (LeetCode 664)
// Link: https://leetcode.com/problems/strange-printer/
// Idea: Printer can print same char consecutively. dp[i][j] = min turns to
// print s[i..j]. If s[i]==s[k] for some k in (i,j], we can print s[i..k-1]
// then s[k..j] where s[k]==s[i] merges turns: dp[i][j] = min over k of
// dp[i][k-1] + dp[k][j] with s[k]==s[i] shortcut. O(n^3).

public class StrangePrinter {

    public static int strangePrinter(String s) {
        int n = s.length();
        int[][] dp = new int[n][n];
        for (int i = 0; i < n; i++) dp[i][i] = 1;
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1;
                dp[i][j] = Integer.MAX_VALUE;
                for (int k = i; k < j; k++) {
                    int cost = dp[i][k] + dp[k + 1][j];
                    // if s[i]==s[j] or s[i]==s[k+1], turns merge
                    if (s.charAt(i) == s.charAt(j)) cost--;
                    dp[i][j] = Math.min(dp[i][j], cost);
                }
            }
        }
        return dp[0][n - 1];
    }

    public static void main(String[] args) {
        System.out.println(strangePrinter("aba"));       // 2
        System.out.println(strangePrinter("aaabbb"));    // 2
        System.out.println(strangePrinter("abcabc"));    // 3? verify
    }
}
