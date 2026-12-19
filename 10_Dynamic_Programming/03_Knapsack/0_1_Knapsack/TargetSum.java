// Problem: Target Sum (LeetCode 494)
// Link: https://leetcode.com/problems/target-sum/
// Idea: Assign +/- to each number. Let P = sum of positive, N = negative:
// P - N = target, P + N = total -> P = (total+target)/2. Count subsets
// summing to P (0/1 knapsack count). O(n*sum).

public class TargetSum {

    public static int findTargetSumWays(int[] nums, int target) {
        int total = 0;
        for (int x : nums) total += Math.abs(x);
        if ((total + target) % 2 != 0 || Math.abs(target) > total) return 0;
        int p = (total + target) / 2;
        int[] dp = new int[p + 1];
        dp[0] = 1;
        for (int num : nums) {
            for (int s = p; s >= num; s--) {
                dp[s] += dp[s - num];
            }
        }
        return dp[p];
    }

    public static void main(String[] args) {
        System.out.println(findTargetSumWays(new int[]{1,1,1,1,1}, 3)); // 5
        System.out.println(findTargetSumWays(new int[]{1,2,3,4,5}, 3)); // 6
    }
}
