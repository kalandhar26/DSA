// Problem: Kth Largest Element in an Array (LeetCode 215)
// Link: https://leetcode.com/problems/kth-largest-element-in-an-array/
// Idea: Min-heap of size k — same trick as stream version. Top of heap is
// the k-th largest. O(n log k).

import java.util.*;

public class KthLargestElementInArray {

    public static int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> heap = new PriorityQueue<>(); // min-heap
        for (int num : nums) {
            if (heap.size() < k) {
                heap.offer(num);
            } else if (num > heap.peek()) {
                heap.poll();
                heap.offer(num);
            }
        }
        return heap.peek();
    }

    public static void main(String[] args) {
        System.out.println(findKthLargest(new int[]{3,2,1,5,6,4}, 2)); // 5
        System.out.println(findKthLargest(new int[]{3,2,3,1,2,4,5,5,6}, 4)); // 4
    }
}
