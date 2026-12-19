// Problem: Constrained Subsequence Sum (LeetCode 1425)
// Link: https://leetcode.com/problems/constrained-subsequence-sum/
// Idea: dp[i] = nums[i] + max(dp[j]) for j in [i-k, i-1], or nums[i] alone.
// Sliding window maximum over dp via monotonic deque (store indices with
// decreasing dp). Also allow "reset" by treating dp candidate as max(0,...)
// only if beneficial — actually dp[i] = nums[i] + max(0, bestPrev).
// O(n).

import java.util.*;

public class ConstrainedSubsequenceSum {

    public static int constrainedSubsetSum(int[] nums, int k) {
        int n = nums.length;
        int[] dp = new int[n];
        Deque<Integer> dq = new ArrayDeque<>(); // indices, decreasing dp
        for (int i = 0; i < n; i++) {
            while (!dq.isEmpty() && dq.peekFirst() < i - k) dq.pollFirst();
            int bestPrev = dq.isEmpty() ? 0 : Math.max(0, dp[dq.peekFirst()]);
            dp[i] = nums[i] + bestPrev;
            while (!dq.isEmpty() && dp[dq.peekLast()] <= dp[i]) dq.pollLast();
            dq.addLast(i);
        }
        int res = Integer.MIN_VALUE;
        for (int x : dp) res = Math.max(res, x);
        return res;
    }

    public static void main(String[] args) {
        System.out.println(constrainedSubsetSum(new int[]{10, -2, -10, -9, 2, 3}, 1)); // 16
        System.out.println(constrainedSubsetSum(new int[]{1, -5, -20, 4, -1, 3, -10, -8, 6}, 2)); // 8
    }
}
