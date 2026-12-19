// Problem: Find Minimum in Rotated Sorted Array (LeetCode 153)
// Link: https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/
// Idea: The minimum is the only element smaller than its predecessor.
// Binary search: if nums[mid] > nums[hi], minimum is right; else left.
// O(log n).

public class FindMinimumInRotatedSortedArray {

    public static int findMin(int[] nums) {
        int lo = 0, hi = nums.length - 1;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] > nums[hi]) lo = mid + 1;
            else hi = mid;
        }
        return nums[lo];
    }

    public static void main(String[] args) {
        System.out.println(findMin(new int[]{3, 4, 5, 1, 2}));   // 1
        System.out.println(findMin(new int[]{4, 5, 6, 7, 0, 1, 2})); // 0
    }
}
