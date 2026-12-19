// Problem: Shortest Subarray with Sum at Least K (LeetCode 862)
// Link: https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/
// Idea: Works with negatives — prefix sums + monotonic deque. For each new
// prefix, pop front while prefix[i] - prefix[front] >= k (candidate
// subarray); also pop back while prefix[back] >= prefix[i] (dominated).
// O(n).

import java.util.*;

public class ShortestSubarrayWithSumAtLeastK {

    public static int shortestSubarray(int[] nums, int k) {
        int n = nums.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) prefix[i + 1] = prefix[i] + nums[i];
        Deque<Integer> dq = new ArrayDeque<>(); // increasing prefix indices
        int best = Integer.MAX_VALUE;
        for (int i = 0; i <= n; i++) {
            while (!dq.isEmpty() && prefix[i] - prefix[dq.peekFirst()] >= k) {
                best = Math.min(best, i - dq.pollFirst());
            }
            while (!dq.isEmpty() && prefix[dq.peekLast()] >= prefix[i]) dq.pollLast();
            dq.addLast(i);
        }
        return best == Integer.MAX_VALUE ? -1 : best;
    }

    public static void main(String[] args) {
        System.out.println(shortestSubarray(new int[]{1, 2, -1, 2}, 3));  // 3
        System.out.println(shortestSubarray(new int[]{1, -1, 1, 1}, 3));  // 4? -> -1 check
    }
}
