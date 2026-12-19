// Problem: Partition Equal Subset Sum (LeetCode 416)
// Link: https://leetcode.com/problems/partition-equal-subset-sum/
// Idea: Can we split into two equal-sum subsets = can we reach sum/2?
// 0/1 knapsack DP on achievable sums (bitset-style boolean). O(n*sum).

import java.util.*;

public class PartitionEqualSubsetSum {

    public static boolean canPartition(int[] nums) {
        int sum = 0;
        for (int x : nums) sum += x;
        if (sum % 2 != 0) return false;
        int target = sum / 2;
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;
        for (int num : nums) {
            for (int s = target; s >= num; s--) { // descending = each once
                dp[s] |= dp[s - num];
            }
        }
        return dp[target];
    }

    public static void main(String[] args) {
        System.out.println(canPartition(new int[]{1,5,11,5}));  // true ([1,5,5],[11])
        System.out.println(canPartition(new int[]{1,2,3,5}));  // false
    }
}
