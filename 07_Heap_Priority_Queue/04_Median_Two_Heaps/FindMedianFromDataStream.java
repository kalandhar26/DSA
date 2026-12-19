// Problem: Find Median from Data Stream (LeetCode 295)
// Link: https://leetcode.com/problems/find-median-from-data-stream/
// Idea: Two heaps — max-heap for lower half, min-heap for upper half,
// balanced so sizes differ by <=1. Median = top(s). O(log n) per op.

import java.util.*;

public class FindMedianFromDataStream {

    private final PriorityQueue<Integer> lo; // max-heap
    private final PriorityQueue<Integer> hi; // min-heap

    public FindMedianFromDataStream() {
        lo = new PriorityQueue<>(Collections.reverseOrder());
        hi = new PriorityQueue<>();
    }

    public void addNum(int num) {
        lo.offer(num);
        hi.offer(lo.poll());       // move max of lo to hi
        if (lo.size() < hi.size()) // rebalance: lo should be >= hi size
            lo.offer(hi.poll());
    }

    public double findMedian() {
        if (lo.size() > hi.size()) return lo.peek();
        return (lo.peek() + hi.peek()) / 2.0;
    }

    public static void main(String[] args) {
        FindMedianFromDataStream m = new FindMedianFromDataStream();
        m.addNum(1); m.addNum(2);
        System.out.println(m.findMedian()); // 1.5
        m.addNum(3);
        System.out.println(m.findMedian()); // 2.0
    }
}
