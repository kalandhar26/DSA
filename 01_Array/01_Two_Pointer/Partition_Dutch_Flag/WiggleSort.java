// Problem: Wiggle Sort (LeetCode 280)
// Link: https://leetcode.com/problems/wiggle-sort/
// Idea: Want nums[0] <= nums[1] >= nums[2] <= nums[3] ... For each odd index
// ensure nums[i] >= nums[i-1], for each even index (i>0) ensure
// nums[i] <= nums[i-1]. Single pass, O(n), O(1).

public class WiggleSort {

    public static void wiggleSort(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            if (i % 2 == 1) {
                if (nums[i] < nums[i - 1]) swap(nums, i, i - 1);
            } else {
                if (nums[i] > nums[i - 1]) swap(nums, i, i - 1);
            }
        }
    }

    static void swap(int[] a, int i, int j) {
        int tmp = a[i]; a[i] = a[j]; a[j] = tmp;
    }

    public static void main(String[] args) {
        int[] nums = {1, 5, 1, 1, 6, 4};
        wiggleSort(nums);
        for (int x : nums) System.out.print(x + " ");
        System.out.println(); // e.g. 1 5 1 6 1 4 (wiggle order)
    }
}
