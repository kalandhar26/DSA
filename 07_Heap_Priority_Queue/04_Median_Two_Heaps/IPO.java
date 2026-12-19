// Problem: IPO (LeetCode 502)
// Link: https://leetcode.com/problems/ipo/
// Idea: Each project needs capital >= cost and returns profit. Greedy: at
// each step pick the AVAILABLE project (cost <= capital) with max profit —
// min-heap by cost for locked projects, max-heap by profit for available.
// Repeat k times. O(n log n).

import java.util.*;

public class IPO {

    public static int findMaximizedCapital(int k, int w,
                                           int[] profits, int[] capital) {
        int n = profits.length;
        // min-heap by capital for projects not yet affordable
        PriorityQueue<int[]> locked = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        for (int i = 0; i < n; i++) locked.offer(new int[]{capital[i], profits[i]});
        // max-heap by profit for affordable projects
        PriorityQueue<Integer> avail = new PriorityQueue<>(Collections.reverseOrder());

        for (int i = 0; i < k; i++) {
            while (!locked.isEmpty() && locked.peek()[0] <= w) {
                avail.offer(locked.poll()[1]);
            }
            if (avail.isEmpty()) break;
            w += avail.poll();
        }
        return w;
    }

    public static void main(String[] args) {
        int[] profits = {1, 10, 2, 0, 0, 3};
        int[] capital = {0, 2, 3, 3, 6, 1};
        System.out.println(findMaximizedCapital(3, 0, profits, capital)); // 9
    }
}
