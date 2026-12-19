// Problem: Find Right Interval (LeetCode 436)
// Link: https://leetcode.com/problems/find-right-interval/
// Idea: Sort intervals by start; binary search each interval's end for the
// smallest start >= end. Map back to original indices. O(n log n).

import java.util.*;

public class FindRightInterval {

    public static int[] findRightInterval(int[][] intervals) {
        int n = intervals.length;
        // sort indices by start time
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, Comparator.comparingInt(i -> intervals[i][0]));

        int[] starts = new int[n];
        for (int i = 0; i < n; i++) starts[i] = intervals[idx[i]][0];

        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            int pos = Arrays.binarySearch(starts, intervals[i][1]);
            if (pos < 0) pos = -pos - 1; // insertion point
            res[i] = (pos < n) ? idx[pos] : -1;
        }
        return res;
    }

    public static void main(String[] args) {
        int[][] iv = {{1,2},{2,3},{0,1},{3,4}};
        System.out.println(Arrays.toString(findRightInterval(iv))); // [1,3,-1,3]
    }
}
