// Problem: Maximum AND Sum of Array (LC 2172 variant)
// Link: https://leetcode.com/problems/maximum-and-sum-of-array/ (similar)
// Idea: Bitmask DP — partition array into groups; cost of group = AND of all
// elements; maximize sum of group ANDs. dp[mask] = max over submask.
// O(3^n). Demo on small n.

import java.util.*;

public class MaximumANDSumOfArray {

    private int n;
    private int[] nums;
    private int[] andVal; // andVal[mask] = AND of elements in mask
    private int[] dp;

    public int maxANDSum(int[] nums) {
        this.nums = nums;
        n = nums.length;
        int size = 1 << n;
        andVal = new int[size];
        dp = new int[size];
        Arrays.fill(andVal, -1);
        Arrays.fill(dp, -1);
        // precompute AND per mask
        for (int mask = 1; mask < size; mask++) {
            int lsb = mask & (-mask);
            int bit = Integer.numberOfTrailingZeros(lsb);
            andVal[mask] = (mask == lsb) ? nums[bit] : (andVal[mask ^ lsb] & nums[bit]);
        }
        return solve(size - 1);
    }

    // dp[mask] = max sum partitioning `mask` into groups (each group's AND counted once)
    private int solve(int mask) {
        if (mask == 0) return 0;
        if (dp[mask] != -1) return dp[mask];
        // iterate non-empty submasks of mask
        int best = 0;
        for (int sub = mask; sub > 0; sub = (sub - 1) & mask) {
            best = Math.max(best, andVal[sub] + solve(mask ^ sub));
        }
        dp[mask] = best;
        return best;
    }

    public static void main(String[] args) {
        MaximumANDSumOfArray m = new MaximumANDSumOfArray();
        System.out.println(m.maxANDSum(new int[]{1,2,3})); // verify
    }
}
