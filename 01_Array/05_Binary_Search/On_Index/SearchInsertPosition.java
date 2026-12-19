// Problem: Search Insert Position (LeetCode 35)
// Link: https://leetcode.com/problems/search-insert-position/
// Idea: Lower-bound binary search: find first index where nums[i] >= target.
// If found return it, else the insertion point is `lo`. O(log n).

public class SearchInsertPosition {

    public static int searchInsert(int[] nums, int target) {
        int lo = 0, hi = nums.length;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] < target) lo = mid + 1;
            else hi = mid;
        }
        return lo;
    }

    public static void main(String[] args) {
        System.out.println(searchInsert(new int[]{1, 3, 5, 6}, 5)); // 2
        System.out.println(searchInsert(new int[]{1, 3, 5, 6}, 2)); // 1
        System.out.println(searchInsert(new int[]{1, 3, 5, 6}, 7)); // 4
    }
}
