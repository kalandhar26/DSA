// Problem: Next Permutation (LeetCode 31)
// Link: https://leetcode.com/problems/next-permutation/
// Idea: Find the first index `i` from the right where arr[i] < arr[i+1]
// (the "ascent"). Swap arr[i] with the smallest larger element to its right,
// then reverse everything after i. If none, reverse the whole array.
// O(n) time, O(1) space.

public class NextPermutation {

    public static void nextPermutation(int[] nums) {
        int n = nums.length, i = n - 2;
        while (i >= 0 && nums[i] >= nums[i + 1]) i--;
        if (i >= 0) {
            int j = n - 1;
            while (nums[j] <= nums[i]) j--;
            swap(nums, i, j);
        }
        reverse(nums, i + 1, n - 1);
    }

    static void swap(int[] a, int i, int j) {
        int tmp = a[i]; a[i] = a[j]; a[j] = tmp;
    }

    static void reverse(int[] a, int lo, int hi) {
        while (lo < hi) { swap(a, lo++, hi--); }
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3};
        nextPermutation(nums);
        for (int x : nums) System.out.print(x + " ");
        System.out.println(); // 1 3 2
    }
}
