// Problem: Minimum Size Subarray Sum (LeetCode 209)
// Link: https://leetcode.com/problems/minimum-size-subarray-sum/
// Idea: All numbers positive -> expand right until sum >= target, then shrink
// from the left while still >= target, recording the smallest window.
// O(n) time, O(1) space.

public class MinimumSizeSubarraySum {

    public static int minSubArrayLen(int target, int[] nums) {
        int left = 0, sum = 0, best = Integer.MAX_VALUE;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum >= target) {
                best = Math.min(best, right - left + 1);
                sum -= nums[left++];
            }
        }
        return best == Integer.MAX_VALUE ? 0 : best;
    }

    public static void main(String[] args) {
        System.out.println(minSubArrayLen(7, new int[]{2, 3, 1, 2, 4, 3})); // 2
        System.out.println(minSubArrayLen(4, new int[]{1, 4, 4}));           // 1
    }
}
