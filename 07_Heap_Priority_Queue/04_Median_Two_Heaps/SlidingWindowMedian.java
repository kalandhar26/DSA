// Problem: Sliding Window Median (LeetCode 480)
// Link: https://leetcode.com/problems/sliding-window-median/
// Idea: Two multisets (lo max-heap, hi min-heap) + two hashmaps tracking
// lazy-deleted elements. On slide-out, mark element deleted; before reading
// median, prune deleted tops. Balance heaps each step. O(n log k).

import java.util.*;

public class SlidingWindowMedian {

    private final PriorityQueue<Integer> lo = new PriorityQueue<>(Collections.reverseOrder());
    private final PriorityQueue<Integer> hi = new PriorityQueue<>();
    private final Map<Integer, Integer> delayed = new HashMap<>();
    private int k;

    public double[] medianSlidingWindow(int[] nums, int k) {
        this.k = k;
        double[] res = new double[nums.length - k + 1];
        for (int i = 0; i < nums.length; i++) {
            insert(nums[i]);
            if (i >= k) remove(nums[i - k]);
            if (i >= k - 1) res[i - k + 1] = getMedian();
        }
        return res;
    }

    private void insert(int num) {
        if (lo.isEmpty() || num <= lo.peek()) lo.offer(num);
        else hi.offer(num);
        rebalance();
    }

    private void remove(int num) {
        // mark as logically deleted; it gets pruned when it reaches a heap top
        delayed.merge(num, 1, Integer::sum);
        rebalance();
    }

    // if num belongs to heap, its top gets pruned lazily anyway;
    // simplest correct approach: mark delayed and prune tops in getMedian
    private void prune(PriorityQueue<Integer> heap) {
        while (!heap.isEmpty() && delayed.getOrDefault(heap.peek(), 0) > 0) {
            delayed.merge(heap.poll(), -1, Integer::sum);
        }
    }

    private void rebalance() {
        prune(lo);
        prune(hi);
        while (lo.size() > hi.size() + 1) {
            hi.offer(lo.poll());
            prune(hi);
        }
        while (hi.size() > lo.size()) {
            lo.offer(hi.poll());
            prune(lo);
        }
        prune(lo);
        prune(hi);
    }

    private double getMedian() {
        prune(lo);
        prune(hi);
        if (lo.size() > hi.size()) return lo.peek();
        return (lo.peek() + hi.peek()) / 2.0;
    }

    public static void main(String[] args) {
        SlidingWindowMedian s = new SlidingWindowMedian();
        double[] res = s.medianSlidingWindow(new int[]{1,3,-1,-3,5,3,6,7}, 3);
        for (double d : res) System.out.print(d + " "); // 1.0 1.0 -1.0 -1.0 3.0 5.0 6.0
        System.out.println();
    }
}
