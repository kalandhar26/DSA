// Problem: Meeting Rooms II (LeetCode 253)
// Link: https://leetcode.com/problems/meeting-rooms-ii/
// Idea: Min-heap of meeting END times. For each meeting (sorted by start),
// if earliest-ending room is free (end <= start), reuse it; else need a new
// room. Heap size = rooms needed. O(n log n).

import java.util.*;

public class MeetingRoomsII {

    public static int minMeetingRooms(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        PriorityQueue<Integer> endTimes = new PriorityQueue<>();
        for (int[] iv : intervals) {
            if (!endTimes.isEmpty() && endTimes.peek() <= iv[0]) {
                endTimes.poll(); // room freed
            }
            endTimes.offer(iv[1]);
        }
        return endTimes.size();
    }

    public static void main(String[] args) {
        int[][] m1 = {{0,30},{5,10},{15,20}};
        int[][] m2 = {{7,10},{2,4}};
        System.out.println(minMeetingRooms(m1)); // 2
        System.out.println(minMeetingRooms(m2)); // 1
    }
}
