// Problem: Merge Sorted Array (LeetCode 88)
// Link: https://leetcode.com/problems/merge-sorted-array/
// Idea: nums1 has room at the end. Merge BACKWARDS comparing the tails of
// both arrays — always place the larger element last. No extra space.
// O(m+n) time, O(1) space.

public class MergeSortedArray {

    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1, j = n - 1, k = m + n - 1;
        while (j >= 0) {
            if (i >= 0 && nums1[i] > nums2[j]) {
                nums1[k--] = nums1[i--];
            } else {
                nums1[k--] = nums2[j--];
            }
        }
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 2, 3, 0, 0, 0};
        int[] nums2 = {2, 5, 6};
        merge(nums1, 3, nums2, 3);
        for (int x : nums1) System.out.print(x + " ");
        System.out.println(); // 1 2 2 3 5 6
    }
}
