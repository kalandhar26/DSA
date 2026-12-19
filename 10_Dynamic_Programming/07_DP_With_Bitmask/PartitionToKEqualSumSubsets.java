// Problem: Partition to K Equal Sum Subsets (LeetCode 698)
// Link: https://leetcode.com/problems/partition-to-k-equal-sum-subsets/
// Idea: Backtracking + pruning — target = sum/k; place each number into a
// bucket with remaining capacity. Skip duplicate remaining capacities at
// same level. Memoize failed states via visited set on sorted buckets.
// O(k^n) worst.

import java.util.*;

public class PartitionToKEqualSumSubsets {

    public static boolean canPartitionKSubsets(int[] nums, int k) {
        int sum = 0;
        for (int x : nums) sum += x;
        if (sum % k != 0) return false;
        int target = sum / k;
        Arrays.sort(nums);
        // reverse so largest first -> better pruning
        for (int i = 0, j = nums.length - 1; i < j; i++, j--) {
            int t = nums[i]; nums[i] = nums[j]; nums[j] = t;
        }
        int[] buckets = new int[k];
        return backtrack(nums, 0, target, buckets);
    }

    private static boolean backtrack(int[] nums, int idx, int target, int[] buckets) {
        if (idx == nums.length) return true;
        Set<Integer> seen = new HashSet<>(); // skip duplicate bucket states
        for (int i = 0; i < buckets.length; i++) {
            if (buckets[i] + nums[idx] > target) continue;
            if (seen.contains(buckets[i])) continue;
            seen.add(buckets[i]);
            buckets[i] += nums[idx];
            if (backtrack(nums, idx + 1, target, buckets)) return true;
            buckets[i] -= nums[idx];
            if (buckets[i] == 0) break; // empty bucket symmetric -> prune
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(canPartitionKSubsets(new int[]{4,3,2,3,5,2,1}, 4)); // true
        System.out.println(canPartitionKSubsets(new int[]{3,3,3,4,2}, 4));      // false
    }
}
