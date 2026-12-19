// Problem: Product of Array Except Self (LeetCode 238)
// Link: https://leetcode.com/problems/product-of-array-except-self/
// Idea: Two passes — prefix products left-to-right, then multiply by suffix
// products walking right-to-left. O(n) time, O(1) extra (output excluded).

public class ProductOfArrayExceptSelf {

    public static int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        res[0] = 1;
        for (int i = 1; i < n; i++) res[i] = res[i - 1] * nums[i - 1];
        int suffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            res[i] *= suffix;
            suffix *= nums[i];
        }
        return res;
    }

    public static void main(String[] args) {
        int[] res = productExceptSelf(new int[]{1, 2, 3, 4});
        for (int x : res) System.out.print(x + " ");
        System.out.println(); // 24 12 8 6
    }
}
