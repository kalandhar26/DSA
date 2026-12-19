// Problem: Search in Rotated Sorted Array II (LeetCode 81)
// Link: https://leetcode.com/problems/search-in-rotated-sorted-array-ii/
// Idea: Same as Rotated Sorted Array I but duplicates allowed. When
// nums[lo]==nums[mid]==nums[hi] we can't tell which half is sorted —
// shrink lo/hi by one. Worst O(n), average O(log n).

public class SearchInRotatedSortedArrayII {

    public static boolean search(int[] nums, int target) {
        int lo = 0, hi = nums.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] == target) return true;
            if (nums[lo] == nums[mid] && nums[mid] == nums[hi]) {
                lo++; hi--; continue;
            }
            if (nums[lo] <= nums[mid]) {
                if (nums[lo] <= target && target < nums[mid]) hi = mid - 1;
                else lo = mid + 1;
            } else {
                if (nums[mid] < target && target <= nums[hi]) lo = mid + 1;
                else hi = mid - 1;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(search(new int[]{2, 5, 6, 0, 0, 1, 2}, 0)); // true
        System.out.println(search(new int[]{2, 5, 6, 0, 0, 1, 2}, 3)); // false
    }
}
