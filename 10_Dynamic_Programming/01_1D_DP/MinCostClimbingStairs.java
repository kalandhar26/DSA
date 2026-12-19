// Problem: Min Cost Climbing Stairs (LeetCode 746)
// Link: https://leetcode.com/problems/min-cost-climbing-stairs/
// Idea: dp[i] = min cost to reach step i = cost[i] + min(dp[i-1], dp[i-2]).
// Answer = min(dp[n-1], dp[n-2]) since you can jump from either last step.
// O(n) time, O(1) space.

public class MinCostClimbingStairs {

    public static int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        if (n == 1) return cost[0];
        int prev2 = cost[0], prev1 = cost[1];
        for (int i = 2; i < n; i++) {
            int cur = cost[i] + Math.min(prev1, prev2);
            prev2 = prev1;
            prev1 = cur;
        }
        return Math.min(prev1, prev2);
    }

    public static void main(String[] args) {
        System.out.println(minCostClimbingStairs(new int[]{10,15,20})); // 15
        System.out.println(minCostClimbingStairs(new int[]{1,100,1,1,1,100,1,1,100,1})); // 6
    }
}
