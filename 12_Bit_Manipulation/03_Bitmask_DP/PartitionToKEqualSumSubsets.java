// Problem: Partition to K Equal Sum Subsets (bitmask DP version)
// Link: https://leetcode.com/problems/partition-to-k-equal-sum-subsets/
// Idea: Enumerate all subsets summing to target via bitmask DP; then exact-
// cover DFS: pick unused subset disjoint from used mask. O(3^n) worst.

import java.util.*;

public class PartitionToKEqualSumSubsets {

    public static boolean canPartitionKSubsets(int[] nums, int k) {
        int sum = 0;
        for (int x : nums) sum += x;
        if (sum % k != 0) return false;
        int target = sum / k, n = nums.length;
        // all subsets with sum == target: map mask -> list
        List<Integer> valid = new ArrayList<>();
        for (int mask = 0; mask < (1 << n); mask++) {
            int s = 0;
            for (int i = 0; i < n; i++)
                if ((mask & (1 << i)) != 0) s += nums[i];
            if (s == target) valid.add(mask);
        }
        // DFS: cover all n bits with k disjoint valid masks
        return dfs(valid, 0, k, (1 << n) - 1, new boolean[n]);
    }

    private static boolean dfs(List<Integer> masks, int start, int k,
                               int full, boolean[] used) {
        if (k == 0) {
            // check all used
            for (boolean u : used) if (!u) return false;
            return true;
        }
        // find first unused element
        int first = -1;
        for (int i = 0; i < used.length; i++)
            if (!used[i]) { first = i; break; }
        if (first == -1) return k == 0;
        for (int mask : masks) {
            if ((mask & (1 << first)) == 0) continue; // must cover first
            // check disjoint with used
            boolean ok = true;
            for (int i = 0; i < used.length; i++)
                if (used[i] && (mask & (1 << i)) != 0) { ok = false; break; }
            if (!ok) continue;
            for (int i = 0; i < used.length; i++)
                if ((mask & (1 << i)) != 0) used[i] = true;
            if (dfs(masks, start, k - 1, full, used)) return true;
            for (int i = 0; i < used.length; i++)
                if ((mask & (1 << i)) != 0) used[i] = false;
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(canPartitionKSubsets(new int[]{4,3,2,3,5,2,1}, 4)); // true
    }
}
