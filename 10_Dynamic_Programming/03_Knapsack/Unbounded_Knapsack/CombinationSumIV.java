// Problem: Combination Sum IV (LeetCode 377)
// Link: https://leetcode.com/problems/combination-sum-iv/
// Idea: Count ORDERED combinations (permutations) summing to target.
// dp[target] += dp[target - num] for each num, iterating amounts outer so
// order matters. O(target * nums).

public class CombinationSumIV {

    public static int combinationSum4(int[] nums, int target) {
        int[] dp = new int[target + 1];
        dp[0] = 1;
        for (int amt = 1; amt <= target; amt++) {
            for (int num : nums) {
                if (num <= amt) dp[amt] += dp[amt - num];
            }
        }
        return dp[target];
    }

    public static void main(String[] args) {
        System.out.println(combinationSum4(new int[]{1,2,3}, 4)); // 7
        // order matters: [1,1,1,1],[1,1,2],[1,2,1],[2,1,1],[1,3],[3,1],[2,2]
    }
}
