// Problem: Maximum Subarray (Kadane's — DP view)
// Link: https://leetcode.com/problems/maximum-subarray/
// Idea: dp[i] = max sum ending at i = max(nums[i], nums[i]+dp[i-1]).
// Global answer = max of all dp[i]. O(n), O(1) space.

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
        System.out.println(maxSubArray(new int[]{-2,1,-3,4,-1,2,1,-5,4})); // 6
        System.out.println(maxSubArray(new int[]{1}));                       // 1
    }
}
