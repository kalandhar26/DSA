// Problem: Perfect Squares (LeetCode 279)
// Link: https://leetcode.com/problems/perfect-squares/
// Idea: dp[i] = 1 + min(dp[i - k*k]) for k*k <= i. Unbounded knapsack with
// squares as items. O(n * sqrt(n)).

public class PerfectSquares {

    public static int numSquares(int n) {
        int[] dp = new int[n + 1];
        java.util.Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
        for (int i = 1; i <= n; i++) {
            for (int k = 1; k * k <= i; k++) {
                dp[i] = Math.min(dp[i], dp[i - k * k] + 1);
            }
        }
        return dp[n];
    }

    public static void main(String[] args) {
        System.out.println(numSquares(12)); // 3 (4+4+4)
        System.out.println(numSquares(13)); // 2 (4+9)
    }
}
