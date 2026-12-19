// Problem: Unique Paths (LeetCode 62)
// Link: https://leetcode.com/problems/unique-paths/
// Idea: Only move right/down. dp[i][j] = dp[i-1][j] + dp[i][j-1].
// Space-optimized 1D: dp[j] += dp[j-1]. O(mn).

public class UniquePaths {

    public static int uniquePaths(int m, int n) {
        int[] dp = new int[n];
        java.util.Arrays.fill(dp, 1);
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[j] += dp[j - 1];
            }
        }
        return dp[n - 1];
    }

    public static void main(String[] args) {
        System.out.println(uniquePaths(3, 7)); // 28
        System.out.println(uniquePaths(3, 2)); // 3
    }
}
