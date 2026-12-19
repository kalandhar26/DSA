// Problem: Subarray Product Less Than K — Kadane-style variant
// (LeetCode 713; canonical sliding-window version lives in
// 02_Sliding_Window/Variable_Size/SubarrayProductLessThanK.java)
// Link: https://leetcode.com/problems/subarray-product-less-than-k/
// Idea: Alternative view — expand right while product < k and count every
// valid ending window. Included here as the "running product" formulation.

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
        System.out.println(numSubarrayProductLessThanK(new int[]{1, 1, 1}, 1));       // 0
    }
}
