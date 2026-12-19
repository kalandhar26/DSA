// Problem: Course Schedule III (LeetCode 1137)
// Link: https://leetcode.com/problems/course-schedule-iii/
// Idea: Greedy by deadline. Sort courses by endTime; take a course if it
// fits (currentTime + duration <= endTime). If not, try swapping out the
// LONGEST course already taken if that helps. Max-heap of durations.
// O(n log n).

import java.util.*;

public class CourseScheduleIII {

    public static int scheduleCourse(int[][] courses) {
        Arrays.sort(courses, Comparator.comparingInt(a -> a[1])); // by deadline
        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder()); // max-heap durations
        int time = 0;
        for (int[] c : courses) {
            int dur = c[0], end = c[1];
            if (time + dur <= end) {
                time += dur;
                heap.offer(dur);
            } else if (!heap.isEmpty() && heap.peek() > dur) {
                // drop the longest taken course, take this shorter one
                time += dur - heap.poll();
                heap.offer(dur);
            }
        }
        return heap.size();
    }

    public static void main(String[] args) {
        int[][] courses = {{1,2},{2,4},{2,4},{3,5},{4,6},{6,7}};
        System.out.println(scheduleCourse(courses)); // 4
    }
}
