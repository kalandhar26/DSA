// Problem: Task Scheduler (LeetCode 621)
// Link: https://leetcode.com/problems/task-scheduler/
// Idea: Always run the MOST frequent remaining task; if the top task is in
// cooldown, fill the slot with the next-best task (or idle). Two heaps:
// available tasks by freq, cooldown tasks by available-time. O(n log n).

import java.util.*;

public class TaskScheduler {

    static class Task {
        int freq, time;
        Task(int f, int t) { freq = f; time = t; }
    }

    public static int leastInterval(char[] tasks, int n) {
        Map<Character, Integer> count = new HashMap<>();
        for (char t : tasks) count.merge(t, 1, Integer::sum);

        // max-heap by frequency for available tasks
        PriorityQueue<int[]> avail = new PriorityQueue<>((a, b) -> b[0] - a[0]);
        for (int f : count.values()) avail.offer(new int[]{f});

        int time = 0;
        // cooldown queue: [freq, availableTime]
        PriorityQueue<int[]> cooldown = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));

        while (!avail.isEmpty() || !cooldown.isEmpty()) {
            // move tasks whose cooldown expired back to avail
            while (!cooldown.isEmpty() && cooldown.peek()[1] <= time) {
                avail.offer(new int[]{cooldown.poll()[0]});
            }
            if (avail.isEmpty()) {
                time = cooldown.peek()[1]; // jump to next available time
                continue;
            }
            int[] top = avail.poll();
            top[0]--;
            time++;
            if (top[0] > 0) {
                cooldown.offer(new int[]{top[0], time + n});
            }
        }
        return time;
    }

    public static void main(String[] args) {
        System.out.println(leastInterval(new char[]{'A','A','A','B','B','B'}, 2)); // 8
        System.out.println(leastInterval(new char[]{'A','A','A','A','B','B','B'}, 3)); // 12
    }
}
