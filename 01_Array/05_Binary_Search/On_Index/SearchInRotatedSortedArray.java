// Problem: Search in Rotated Sorted Array (LeetCode 33)
// Link: https://leetcode.com/problems/search-in-rotated-sorted-array/
// Idea: Rotated sorted array has one "break". At each mid, one half is
// always sorted — check if target lies in that sorted half's range; if so
// search there, else search the other half. O(log n).

public class SearchInRotatedSortedArray {

    public static int search(int[] nums, int target) {
        int lo = 0, hi = nums.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] == target) return mid;
            if (nums[lo] <= nums[mid]) { // left half sorted
                if (nums[lo] <= target && target < nums[mid]) hi = mid - 1;
                else lo = mid + 1;
            } else { // right half sorted
                if (nums[mid] < target && target <= nums[hi]) lo = mid + 1;
                else hi = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(search(new int[]{4, 5, 6, 7, 0, 1, 2}, 0)); // 4
        System.out.println(search(new int[]{4, 5, 6, 7, 0, 1, 2}, 3)); // -1
    }
}
