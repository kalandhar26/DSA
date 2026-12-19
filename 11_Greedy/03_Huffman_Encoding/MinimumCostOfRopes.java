// Problem: Minimum Cost of Ropes (GFG — Huffman variant)
// Link: https://www.geeksforgeeks.org/minimum-cost-of-connecting-n-ropes/
// Idea: Merge two smallest ropes repeatedly (like Huffman). Min-heap;
// each merge cost = sum, push back. O(n log n).

import java.util.*;

public class MinimumCostOfRopes {

    public static long minCost(int[] ropes) {
        PriorityQueue<Long> pq = new PriorityQueue<>();
        for (int r : ropes) pq.offer((long) r);
        long cost = 0;
        while (pq.size() > 1) {
            long a = pq.poll(), b = pq.poll();
            cost += a + b;
            pq.offer(a + b);
        }
        return cost;
    }

    public static void main(String[] args) {
        System.out.println(minCost(new int[]{4,3,2,6}));   // 29
        System.out.println(minCost(new int[]{1,2,5,4,6})); // 29? verify
    }
}
