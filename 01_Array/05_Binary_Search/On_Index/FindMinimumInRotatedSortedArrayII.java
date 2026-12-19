// Problem: Find Minimum in Rotated Sorted Array II (LeetCode 154)
// Link: https://leetcode.com/problems/find-minimum-in-rotated-sorted-array-ii/
// Idea: Like Rotated Sorted Array I, but duplicates mean nums[mid]==nums[hi]
// is ambiguous — then just hi--. Worst O(n), typically O(log n).

public class FindMinimumInRotatedSortedArrayII {

    public static int findMin(int[] nums) {
        int lo = 0, hi = nums.length - 1;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] > nums[hi]) {
                lo = mid + 1;
            } else if (nums[mid] < nums[hi]) {
                hi = mid;
            } else {
                hi--; // can't decide -> shrink
            }
        }
        return nums[lo];
    }

    public static void main(String[] args) {
        System.out.println(findMin(new int[]{3, 4, 5, 1, 1, 2})); // 1
        System.out.println(findMin(new int[]{2, 2, 2, 0, 1}));    // 0
    }
}
