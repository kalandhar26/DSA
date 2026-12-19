// Problem: Connect N Ropes With Minimum Cost (GFG variant)
// Link: https://www.geeksforgeeks.org/connect-n-ropes-minimum-cost/
// Idea: Identical to MinimumCostOfRopes — Huffman-style merge of smallest
// pair. Included as the GFG-named variant.
// O(n log n).

import java.util.*;

public class ConnectNRopesWithMinimumCost {

    public static long minCost(long[] ropes) {
        PriorityQueue<Long> pq = new PriorityQueue<>();
        for (long r : ropes) pq.offer(r);
        long cost = 0;
        while (pq.size() > 1) {
            long sum = pq.poll() + pq.poll();
            cost += sum;
            pq.offer(sum);
        }
        return cost;
    }

    public static void main(String[] args) {
        System.out.println(minCost(new long[]{4, 3, 2, 6})); // 29
    }
}
