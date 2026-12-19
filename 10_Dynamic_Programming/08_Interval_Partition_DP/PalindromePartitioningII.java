// Problem: Palindrome Partitioning II (LeetCode 132)
// Link: https://leetcode.com/problems/palindrome-partitioning-ii/
// Idea: dp[i] = min cuts for s[:i]. Precompute isPal[i][j];
// dp[i] = min over j<i where s[j..i-1] is palindrome of dp[j]+1.
// O(n^2).

public class PalindromePartitioningII {

    public static int minCut(String s) {
        int n = s.length();
        boolean[][] isPal = new boolean[n][n];
        for (int i = 0; i < n; i++) {
            isPal[i][i] = true;
            if (i + 1 < n) isPal[i][i + 1] = s.charAt(i) == s.charAt(i + 1);
        }
        for (int len = 3; len <= n; len++) {
            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1;
                isPal[i][j] = s.charAt(i) == s.charAt(j) && isPal[i + 1][j - 1];
            }
        }
        int[] dp = new int[n + 1];
        java.util.Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                if (isPal[j][i - 1]) {
                    dp[i] = Math.min(dp[i], dp[j] + 1);
                }
            }
        }
        return dp[n] - 1; // cuts = partitions - 1
    }

    public static void main(String[] args) {
        System.out.println(minCut("aab"));      // 1
        System.out.println(minCut("a"));        // 0
        System.out.println(minCut("abcb"));     // 2? "a|bcb"? no "abcb" -> "a","bcb" =1 cut... verify
    }
}
