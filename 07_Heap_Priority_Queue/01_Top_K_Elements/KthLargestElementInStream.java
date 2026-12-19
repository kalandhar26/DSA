// Problem: Kth Largest Element in a Stream (LeetCode 703)
// Link: https://leetcode.com/problems/kth-largest-element-in-a-stream/
// Idea: Keep a min-heap of size k — the heap top is always the k-th largest
// seen so far. Add: if size<k push; else if val>peek, poll+push. O(log k).

import java.util.*;

public class KthLargestElementInStream {

    private final int k;
    private final PriorityQueue<Integer> heap; // min-heap

    public KthLargestElementInStream(int k, int[] nums) {
        this.k = k;
        heap = new PriorityQueue<>();
        for (int num : nums) add(num);
    }

    public int add(int val) {
        if (heap.size() < k) {
            heap.offer(val);
        } else if (val > heap.peek()) {
            heap.poll();
            heap.offer(val);
        }
        return heap.peek();
    }

    public static void main(String[] args) {
        KthLargestElementInStream s = new KthLargestElementInStream(3, new int[]{4, 5, 8, 2});
        System.out.println(s.add(3));   // 4
        System.out.println(s.add(5));   // 5
        System.out.println(s.add(10));  // 5
        System.out.println(s.add(9));   // 8
        System.out.println(s.add(4));   // 8
    }
}
