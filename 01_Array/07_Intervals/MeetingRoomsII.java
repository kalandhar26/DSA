// Problem: Meeting Rooms II (LintCode 127 / LeetCode 253)
// Link: https://www.lintcode.com/problem/meeting-rooms-ii/description
// Idea: Minimum rooms = maximum simultaneous meetings. Sweep events:
// +1 at each start, -1 at each end (end processed before start at same time).
// Track running count, answer = its max. O(n log n).

import java.util.*;

public class MeetingRoomsII {

    public static int minMeetingRooms(int[][] intervals) {
        // encode events: time*2 + type (end=0 processed first, start=1)
        List<int[]> events = new ArrayList<>();
        for (int[] iv : intervals) {
            events.add(new int[]{iv[0], 1});
            events.add(new int[]{iv[1], -1});
        }
        events.sort((a, b) -> a[0] != b[0]
            ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));
        int rooms = 0, maxRooms = 0;
        for (int[] e : events) {
            rooms += e[1];
            maxRooms = Math.max(maxRooms, rooms);
        }
        return maxRooms;
    }

    public static void main(String[] args) {
        System.out.println(minMeetingRooms(new int[][]{{0, 30}, {5, 10}, {15, 20}})); // 2
        System.out.println(minMeetingRooms(new int[][]{{7, 10}, {2, 4}}));            // 1
    }
}
