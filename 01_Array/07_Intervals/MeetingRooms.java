// Problem: Meeting Rooms (LintCode 92)
// Link: https://www.lintcode.com/problem/meeting-rooms/description
// Idea: Can one person attend all meetings? Sort by start time; a meeting is
// attendable only if its start >= previous meeting's end. O(n log n).

import java.util.*;

public class MeetingRooms {

    public static boolean canAttendMeetings(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] < intervals[i - 1][1]) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(canAttendMeetings(new int[][]{{0, 30}, {5, 10}, {15, 20}})); // false
        System.out.println(canAttendMeetings(new int[][]{{7, 10}, {2, 4}}));            // true
    }
}
