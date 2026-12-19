// Problem: Remove Covered Intervals (LeetCode 1288)
// Link: https://leetcode.com/problems/remove-covered-intervals/
// Idea: Interval j is covered if some other interval fully contains it.
// Sort by start asc, end desc; scan keeping the interval with the largest
// end seen — anything ending <= that max end is covered. O(n log n).

import java.util.*;

public class RemoveCoveredIntervals {

    public static int removeCoveredIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[0] != b[0]
            ? Integer.compare(a[0], b[0]) : Integer.compare(b[1], a[1]));
        int count = 0, maxEnd = -1;
        for (int[] iv : intervals) {
            if (iv[1] > maxEnd) {
                count++;
                maxEnd = iv[1];
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[][] iv = {{1, 4}, {3, 6}, {2, 8}};
        System.out.println(removeCoveredIntervals(iv)); // 2 ([3,6] is covered by [2,8])
    }
}
