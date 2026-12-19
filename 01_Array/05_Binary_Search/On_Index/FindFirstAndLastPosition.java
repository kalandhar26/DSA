// Problem: Find First and Last Position of Element in Sorted Array
// (LeetCode 34)
// Link: https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/
// Idea: Two binary searches — one for the leftmost (lower bound), one for
// the rightmost (upper bound). O(log n).

import java.util.Arrays;

public class FindFirstAndLastPosition {

    public static int[] searchRange(int[] nums, int target) {
        int left = lowerBound(nums, target);
        if (left == nums.length || nums[left] != target)
            return new int[]{-1, -1};
        int right = upperBound(nums, target) - 1;
        return new int[]{left, right};
    }

    static int lowerBound(int[] nums, int target) { // first >= target
        int lo = 0, hi = nums.length;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] < target) lo = mid + 1; else hi = mid;
        }
        return lo;
    }

    static int upperBound(int[] nums, int target) { // first > target
        int lo = 0, hi = nums.length;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] <= target) lo = mid + 1; else hi = mid;
        }
        return lo;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(searchRange(new int[]{5, 7, 7, 8, 8, 10}, 8))); // [3,4]
        System.out.println(Arrays.toString(searchRange(new int[]{5, 7, 7, 8, 8, 10}, 6))); // [-1,-1]
    }
}
