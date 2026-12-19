// Problem: Exclusive Time Of Functions (LeetCode 636)
// Link: https://leetcode.com/problems/exclusive-time-of-functions/
// Idea: Parse "id:status,timestamp" events. On start, push (id, time);
// on end, pop and attribute (now - startTime - childTime) to that id,
// adding childTime to the parent's accumulated children. O(events).

import java.util.*;

public class ExclusiveTimeOfFunctions {

    public static int[] exclusiveTime(int n, List<String> logs) {
        int[] res = new int[n];
        Deque<int[]> stack = new ArrayDeque<>(); // [id, startTime, childTime]
        for (String log : logs) {
            String[] parts = log.split(":");
            int id = Integer.parseInt(parts[0]);
            String status = parts[1];
            int time = Integer.parseInt(parts[2]);
            if (status.equals("start")) {
                stack.push(new int[]{id, time, 0});
            } else {
                int[] top = stack.pop();
                int duration = time - top[1] - top[2];
                res[top[0]] += duration;
                if (!stack.isEmpty()) {
                    stack.peek()[2] += time - top[1]; // parent's child time
                }
            }
        }
        return res;
    }

    public static void main(String[] args) {
        List<String> logs = Arrays.asList(
            "0:start:0", "1:start:2", "1:end:5", "0:end:6");
        int[] res = exclusiveTime(2, logs);
        for (int x : res) System.out.print(x + " ");
        System.out.println(); // 3 3
    }
}
