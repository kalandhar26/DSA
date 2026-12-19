// Problem: Merge Intervals (LeetCode 56)
// Link: https://leetcode.com/problems/merge-intervals/
// Idea: Sort by start; merge overlapping/adjacent intervals into the last
// result interval. O(n log n).

import java.util.*;

public class MergeIntervals {

    public static int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        List<int[]> res = new ArrayList<>();
        for (int[] iv : intervals) {
            if (res.isEmpty() || iv[0] > res.get(res.size() - 1)[1]) {
                res.add(iv);
            } else {
                res.get(res.size() - 1)[1] = Math.max(
                    res.get(res.size() - 1)[1], iv[1]);
            }
        }
        return res.toArray(new int[0][]);
    }

    public static void main(String[] args) {
        int[][] iv = {{1,3},{2,6},{8,10},{15,18}};
        for (int[] p : merge(iv)) System.out.println(Arrays.toString(p));
        // [1,6] [8,10] [15,18]
    }
}
