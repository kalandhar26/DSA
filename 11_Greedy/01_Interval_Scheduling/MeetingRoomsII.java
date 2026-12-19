// Problem: Meeting Rooms II (greedy/heap version — end-time heap)
// Link: https://leetcode.com/problems/meeting-rooms-ii/
// Idea: Same as heap version — min-heap of end times; reuse freed rooms.
// Kept here under Greedy since the strategy is "earliest finishing room".
// O(n log n).

import java.util.*;

public class MeetingRoomsII {

    public static int minMeetingRooms(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        PriorityQueue<Integer> ends = new PriorityQueue<>();
        for (int[] iv : intervals) {
            if (!ends.isEmpty() && ends.peek() <= iv[0]) ends.poll();
            ends.offer(iv[1]);
        }
        return ends.size();
    }

    public static void main(String[] args) {
        int[][] m = {{0,30},{5,10},{15,20}};
        System.out.println(minMeetingRooms(m)); // 2
    }
}
