// Problem: Subarray Product Less Than K (LeetCode 713)
// Link: https://leetcode.com/problems/subarray-product-less-than-k/
// Idea: All numbers >= 1. Grow right multiplying product; when product >= k,
// shrink left dividing it out. Every window state is a valid subarray —
// count them as (right - left + 1). O(n).

public class SubarrayProductLessThanK {

    public static int numSubarrayProductLessThanK(int[] nums, int k) {
        if (k <= 1) return 0;
        int left = 0, count = 0;
        long product = 1;
        for (int right = 0; right < nums.length; right++) {
            product *= nums[right];
            while (product >= k) product /= nums[left++];
            count += right - left + 1;
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(numSubarrayProductLessThanK(new int[]{10, 5, 2, 6}, 100)); // 8
    }
}
