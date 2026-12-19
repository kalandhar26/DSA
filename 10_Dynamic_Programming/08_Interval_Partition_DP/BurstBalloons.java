// Problem: Burst Balloons (LeetCode 312)
// Link: https://leetcode.com/problems/burst-balloons/
// Idea: Interval DP — dp[i][j] = max coins bursting balloons i..j LAST.
// Add virtual balloons 1 at both ends. For each k in (i,j):
// dp[i][j] = max(dp[i][k] + dp[k][j] + nums[i]*nums[k]*nums[j]).
// O(n^3).

public class BurstBalloons {

    public static int maxCoins(int[] nums) {
        int n = nums.length;
        int[] arr = new int[n + 2];
        arr[0] = arr[n + 1] = 1;
        System.arraycopy(nums, 0, arr, 1, n);
        int[][] dp = new int[n + 2][n + 2];
        for (int len = 2; len <= n + 1; len++) {
            for (int i = 0; i + len <= n + 1; i++) {
                int j = i + len - 1;
                for (int k = i + 1; k < j; k++) {
                    dp[i][j] = Math.max(dp[i][j],
                        dp[i][k] + dp[k][j] + arr[i] * arr[k] * arr[j]);
                }
            }
        }
        return dp[0][n + 1];
    }

    public static void main(String[] args) {
        System.out.println(maxCoins(new int[]{3,1,5,8})); // 167
        System.out.println(maxCoins(new int[]{1,2,3}));   // 6
    }
}
