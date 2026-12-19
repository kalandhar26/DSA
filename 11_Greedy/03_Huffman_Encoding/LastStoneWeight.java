// Problem: Last Stone Weight (Huffman/greedy heap version)
// Link: https://leetcode.com/problems/last-stone-weight/
// Idea: Max-heap repeatedly: take two heaviest, if differ push difference.
// O(n log n). Same as heap version — greedy "always heaviest".

import java.util.*;

public class LastStoneWeight {

    public static int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int s : stones) pq.offer(s);
        while (pq.size() > 1) {
            int a = pq.poll(), b = pq.poll();
            if (a != b) pq.offer(a - b);
        }
        return pq.isEmpty() ? 0 : pq.peek();
    }

    public static void main(String[] args) {
        System.out.println(lastStoneWeight(new int[]{2,7,4,1,8,1})); // 1
    }
}
