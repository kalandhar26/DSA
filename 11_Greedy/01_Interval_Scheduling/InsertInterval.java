// Problem: Insert Interval (LeetCode 57)
// Link: https://leetcode.com/problems/insert-interval/
// Idea: Merge `newInterval` into sorted non-overlapping list. Find first
// interval with end >= newStart (merge region begins); merge all intervals
// overlapping newInterval; insert merged result. O(n).

import java.util.*;

public class InsertInterval {

    public static int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> res = new ArrayList<>();
        int ns = newInterval[0], ne = newInterval[1];
        int i = 0, n = intervals.length;
        // add all intervals ending before newInterval starts
        while (i < n && intervals[i][1] < ns) res.add(intervals[i++]);
        // merge all overlapping
        while (i < n && intervals[i][0] <= ne) {
            ns = Math.min(ns, intervals[i][0]);
            ne = Math.max(ne, intervals[i][1]);
            i++;
        }
        res.add(new int[]{ns, ne});
        // add remaining
        while (i < n) res.add(intervals[i++]);
        return res.toArray(new int[0][]);
    }

    public static void main(String[] args) {
        int[][] iv = {{1,3},{6,9}};
        for (int[] p : insert(iv, new int[]{2,5}))
            System.out.println(Arrays.toString(p)); // [1,5] [6,9]
        int[][] iv2 = {{1,2},{3,5},{6,7},{8,10},{12,16}};
        for (int[] p : insert(iv2, new int[]{4,8}))
            System.out.println(Arrays.toString(p)); // [1,2][3,10][12,16]
    }
}
