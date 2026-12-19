// Problem: Last Stone Weight (LeetCode 1046)
// Link: https://leetcode.com/problems/last-stone-weight/
// Idea: Max-heap. Repeatedly extract two heaviest; if equal both vanish,
// else push back the difference. O(n log n).

import java.util.*;

public class LastStoneWeight {

    public static int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int s : stones) maxHeap.offer(s);
        while (maxHeap.size() > 1) {
            int a = maxHeap.poll();
            int b = maxHeap.poll();
            if (a != b) maxHeap.offer(a - b);
        }
        return maxHeap.isEmpty() ? 0 : maxHeap.peek();
    }

    public static void main(String[] args) {
        System.out.println(lastStoneWeight(new int[]{2, 7, 4, 1, 8, 1})); // 1
        System.out.println(lastStoneWeight(new int[]{1}));               // 1
    }
}
