// Problem: Find Missing Number (Array version — numbers 0..n, one missing)
// Link: https://leetcode.com/problems/missing-number/
// Idea: Sum formula: missing = n(n+1)/2 - sum(nums). Also shown: index
// mapping — place each value v at index v, the leftover index is missing.
// O(n), O(1).

public class FindMissingNumber {

    public static int missingNumber(int[] nums) {
        int n = nums.length;
        int sum = 0;
        for (int x : nums) sum += x;
        return n * (n + 1) / 2 - sum;
    }

    // Index-mapping variant: nums[i] should equal i after swaps.
    public static int missingNumberSwap(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            while (nums[i] != i && nums[i] < n) {
                int j = nums[i];
                int tmp = nums[i];
                nums[i] = nums[j];
                nums[j] = tmp;
            }
        }
        for (int i = 0; i < n; i++) {
            if (nums[i] != i) return i;
        }
        return n;
    }

    public static void main(String[] args) {
        System.out.println(missingNumber(new int[]{3, 0, 1}));   // 2
        System.out.println(missingNumber(new int[]{0, 1}));     // 2
        System.out.println(missingNumberSwap(new int[]{9, 6, 4, 2, 3, 5, 7, 8, 1, 0})); // 10
    }
}
