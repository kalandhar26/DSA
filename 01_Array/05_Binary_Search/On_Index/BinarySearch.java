// Problem: Binary Search (LeetCode 704)
// Link: https://leetcode.com/problems/binary-search/
// Idea: Sorted array — repeatedly halve the search range. Compare mid;
// go left if target smaller, right if larger. O(log n).

public class BinarySearch {

    public static int search(int[] nums, int target) {
        int lo = 0, hi = nums.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] == target) return mid;
            if (nums[mid] < target) lo = mid + 1;
            else hi = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(search(new int[]{-1, 0, 3, 5, 9, 12}, 9));  // 4
        System.out.println(search(new int[]{-1, 0, 3, 5, 9, 12}, 2));  // -1
    }
}
