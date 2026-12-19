// Problem: Minimum Falling Path Sum (LeetCode 931)
// Link: https://leetcode.com/problems/minimum-falling-path-sum/
// Idea: DP row by row: dp[j] = mat[i][j] + min(dp[j-1], dp[j], dp[j+1])
// from previous row. O(mn) time, O(n) space.

import java.util.Arrays;

public class MinimumFallingPathSum {

    public static int minFallingPathSum(int[][] mat) {
        int n = mat[0].length;
        int[] dp = mat[0].clone();
        for (int i = 1; i < mat.length; i++) {
            int[] next = new int[n];
            for (int j = 0; j < n; j++) {
                int best = dp[j];
                if (j > 0) best = Math.min(best, dp[j - 1]);
                if (j < n - 1) best = Math.min(best, dp[j + 1]);
                next[j] = mat[i][j] + best;
            }
            dp = next;
        }
        int res = Integer.MAX_VALUE;
        for (int x : dp) res = Math.min(res, x);
        return res;
    }

    public static void main(String[] args) {
        int[][] mat = {{2, 1, 3}, {6, 5, 4}, {7, 8, 9}};
        System.out.println(minFallingPathSum(mat)); // 13
    }
}
