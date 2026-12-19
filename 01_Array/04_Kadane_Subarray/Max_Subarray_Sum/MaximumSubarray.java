// Problem: Maximum Subarray (LeetCode 53 — Kadane's Algorithm)
// Link: https://leetcode.com/problems/maximum-subarray/
// Idea: Kadane: at each index decide whether to extend the running sum or
// restart from nums[i]. Track best seen. O(n), O(1).

public class MaximumSubarray {

    public static int maxSubArray(int[] nums) {
        int cur = nums[0], best = nums[0];
        for (int i = 1; i < nums.length; i++) {
            cur = Math.max(nums[i], cur + nums[i]);
            best = Math.max(best, cur);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4})); // 6
        System.out.println(maxSubArray(new int[]{1}));                              // 1
    }
}
