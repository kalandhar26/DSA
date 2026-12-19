// Problem: Regular Expression Matching (LeetCode 10)
// Link: https://leetcode.com/problems/regular-expression-matching/
// Idea: dp[i][j] = s[:i] matches p[:j]. '*' applies to preceding element:
// if p[j-1]=='*', dp[i][j] = dp[i][j-2] (zero reps) OR (p[j-2] matches
// s[i-1] AND dp[i-1][j]). O(mn).

public class RegularExpressionMatching {

    public static boolean isMatch(String s, String p) {
        int m = s.length(), n = p.length();
        boolean[][] dp = new boolean[m + 1][n + 1];
        dp[0][0] = true;
        for (int j = 1; j <= n; j++)
            if (p.charAt(j - 1) == '*') dp[0][j] = dp[0][j - 2];
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                char pc = p.charAt(j - 1);
                if (pc == '*') {
                    // zero occurrences of p[j-2]
                    dp[i][j] = dp[i][j - 2];
                    // one+ occurrences: p[j-2] matches s[i-1]
                    char prev = p.charAt(j - 2);
                    if (prev == '.' || prev == s.charAt(i - 1)) {
                        dp[i][j] |= dp[i - 1][j];
                    }
                } else if (pc == '.' || pc == s.charAt(i - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                }
            }
        }
        return dp[m][n];
    }

    public static void main(String[] args) {
        System.out.println(isMatch("aa", "a"));        // false
        System.out.println(isMatch("aa", "a*"));       // true
        System.out.println(isMatch("ab", ".*"));       // true
        System.out.println(isMatch("aab", "c*a*b"));   // true
        System.out.println(isMatch("mississippi", "mis*is*p*.")); // false
    }
}
