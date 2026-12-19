// Problem: N Meetings In One Room (GFG activity selection)
// Link: https://www.geeksforgeeks.org/activity-selection-greedy-algorithms/
// Idea: Classic greedy — sort activities by finish time; select each if its
// start >= last selected finish. Max count of non-overlapping activities.
// O(n log n).

import java.util.*;

public class NMeetingsInOneRoom {

    static class Activity {
        int start, finish, index;
        Activity(int s, int f, int i) { start = s; finish = f; index = i; }
    }

    public static List<Integer> maxActivities(Activity[] acts) {
        Arrays.sort(acts, Comparator.comparingInt(a -> a.finish));
        List<Integer> selected = new ArrayList<>();
        int lastFinish = Integer.MIN_VALUE;
        for (Activity a : acts) {
            if (a.start >= lastFinish) {
                selected.add(a.index);
                lastFinish = a.finish;
            }
        }
        return selected;
    }

    public static void main(String[] args) {
        Activity[] acts = {
            new Activity(1, 2, 0), new Activity(3, 4, 1),
            new Activity(0, 6, 2), new Activity(5, 7, 3),
            new Activity(8, 9, 4), new Activity(5, 9, 5)
        };
        System.out.println(maxActivities(acts)); // [0, 1, 4] (activities 1,2,5)
    }
}
