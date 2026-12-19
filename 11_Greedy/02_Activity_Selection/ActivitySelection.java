// Problem: Activity Selection Problem (GFG — count variant)
// Link: https://www.geeksforgeeks.org/activity-selection-greedy-algorithms/
// Idea: Same greedy as NMeetings but counts selections using parallel
// start[]/finish[] arrays. Returns max number of activities.
// O(n log n).

import java.util.*;

public class ActivitySelection {

    public static int activitySelection(int[] start, int[] finish) {
        int n = start.length;
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, Comparator.comparingInt(i -> finish[i]));
        int count = 0, lastFinish = Integer.MIN_VALUE;
        for (int i : idx) {
            if (start[i] >= lastFinish) {
                count++;
                lastFinish = finish[i];
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[] start = {1, 3, 0, 5, 8, 5};
        int[] finish = {2, 4, 6, 7, 9, 9};
        System.out.println(activitySelection(start, finish)); // 3
    }
}
