// Problem: Jump Game VI (LeetCode 1696)
// Link: https://leetcode.com/problems/jump-game-vi/
// Idea: dp[i] = nums[i] + max(dp[j]) for j in [i-k, i-1]. Sliding window
// maximum over dp values using a monotonic deque. O(n).

import java.util.*;

public class JumpGameVI {

    public static int maxResult(int[] nums, int k) {
        int n = nums.length;
        int[] dp = new int[n];
        Deque<Integer> dq = new ArrayDeque<>(); // indices with decreasing dp
        for (int i = 0; i < n; i++) {
            while (!dq.isEmpty() && dq.peekFirst() < i - k) dq.pollFirst();
            dp[i] = nums[i] + (dq.isEmpty() ? 0 : dp[dq.peekFirst()]);
            while (!dq.isEmpty() && dp[dq.peekLast()] <= dp[i]) dq.pollLast();
            dq.addLast(i);
        }
        return dp[n - 1];
    }

    public static void main(String[] args) {
        System.out.println(maxResult(new int[]{1, -1, -3, 4, -1, 3, 3, -2}, 3)); // 7
    }
}
