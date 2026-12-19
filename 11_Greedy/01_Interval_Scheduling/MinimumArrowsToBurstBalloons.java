// Problem: Minimum Number of Arrows to Burst Balloons (LeetCode 452)
// Link: https://leetcode.com/problems/minimum-number-of-arrows-to-burst-balloons/
// Idea: Same as Non-overlapping Intervals — sort by END; an arrow at the
// earliest end bursts all balloons containing that point. Greedy count.
// O(n log n).

import java.util.*;

public class MinimumArrowsToBurstBalloons {

    public static int findMinArrowShots(int[][] points) {
        Arrays.sort(points, Comparator.comparingInt(a -> a[1])); // by end
        int arrows = 0, lastEnd = Integer.MIN_VALUE;
        for (int[] p : points) {
            if (p[0] > lastEnd) { // balloon starts after last arrow -> new arrow
                arrows++;
                lastEnd = p[1];
            }
        }
        return arrows;
    }

    public static void main(String[] args) {
        int[][] pts = {{10,16},{2,8},{1,6},{7,12}};
        System.out.println(findMinArrowShots(pts)); // 2
        int[][] p2 = {{1,2},{3,4},{5,6},{7,8}};
        System.out.println(findMinArrowShots(p2)); // 4
    }
}
