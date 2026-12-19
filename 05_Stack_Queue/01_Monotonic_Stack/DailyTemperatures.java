// Problem: Daily Temperatures (LeetCode 739)
// Link: https://leetcode.com/problems/daily-temperatures/
// Idea: Monotonic decreasing stack of indices. When a warmer day arrives,
// pop all colder days — their "days until warmer" is now known. O(n).

import java.util.*;

public class DailyTemperatures {

    public static int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] res = new int[n];
        Deque<Integer> stack = new ArrayDeque<>(); // indices, decreasing temps
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                int idx = stack.pop();
                res[idx] = i - idx;
            }
            stack.push(i);
        }
        return res;
    }

    public static void main(String[] args) {
        int[] res = dailyTemperatures(new int[]{73, 74, 75, 71, 69, 72, 76, 73});
        for (int x : res) System.out.print(x + " ");
        System.out.println(); // 1 1 4 2 1 1 0 0
    }
}
