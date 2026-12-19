// Problem: Wiggle Sort II (LeetCode 324)
// Link: https://leetcode.com/problems/wiggle-sort-ii/
// Idea: Need strict wiggle nums[0] < nums[1] > nums[2] < ... Sort a copy,
// then place elements in "sorted order by rank": even positions get the
// smaller half in ascending order, odd positions get the larger half in
// descending order. O(n log n), O(n) space.

import java.util.Arrays;

public class WiggleSortII {

    public static void wiggleSort(int[] nums) {
        int n = nums.length;
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        // virtual index mapping: position i in result takes from sorted[]
        // even slots (0,2,4..) <- smaller half ascending
        // odd  slots (1,3,5..) <- larger half descending
        int[] res = new int[n];
        int lo = 0, hi = n - 1;
        for (int i = 0; i < n; i += 2) res[i] = sorted[lo++];
        for (int i = 1; i < n; i += 2) res[i] = sorted[hi--];
        System.arraycopy(res, 0, nums, 0, n);
    }

    public static void main(String[] args) {
        int[] nums = {1, 5, 1, 1, 6, 4};
        wiggleSort(nums);
        for (int x : nums) System.out.print(x + " ");
        System.out.println(); // 1 6 1 5 1 4
    }
}
