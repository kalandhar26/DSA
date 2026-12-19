// Problem: Maximum Product Subarray (LeetCode 152)
// Link: https://leetcode.com/problems/maximum-product-subarray/
// Idea: Kadane for products — a negative flips everything, so track BOTH
// max and min ending here. Answer is best max seen. O(n), O(1).

public class MaximumProductSubarray {

    public static int maxProduct(int[] nums) {
        int best = nums[0], curMax = nums[0], curMin = nums[0];
        for (int i = 1; i < nums.length; i++) {
            int x = nums[i];
            int tmpMax = Math.max(x, Math.max(curMax * x, curMin * x));
            curMin = Math.min(x, Math.min(curMax * x, curMin * x));
            curMax = tmpMax;
            best = Math.max(best, curMax);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(maxProduct(new int[]{2, 3, -2, 4}));   // 6
        System.out.println(maxProduct(new int[]{-2, 0, -1}));     // 0
        System.out.println(maxProduct(new int[]{-4, -3, -2}));    // 12
    }
}
