// Problem: Non-overlapping Intervals (LeetCode 435)
// Link: https://leetcode.com/problems/non-overlapping-intervals/
// Idea: Greedy — sort by END time; keep interval if its start >= last kept
// end. Minimum removals = n - kept. O(n log n).

import java.util.*;

public class NonOverlappingIntervals {

    public static int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[1])); // by end
        int kept = 0, lastEnd = Integer.MIN_VALUE;
        for (int[] iv : intervals) {
            if (iv[0] >= lastEnd) {
                kept++;
                lastEnd = iv[1];
            }
        }
        return intervals.length - kept;
    }

    public static void main(String[] args) {
        int[][] iv = {{1,2},{2,3},{3,4},{1,3}};
        System.out.println(eraseOverlapIntervals(iv)); // 1
        int[][] iv2 = {{1,2},{1,2},{1,2}};
        System.out.println(eraseOverlapIntervals(iv2)); // 2
    }
}
