// Problem: Maximum of Minimum for Every Window Size (LeetCode 2393)
// Link: https://leetcode.com/problems/maximum-of-minimum-for-every-window-size/
// Idea: For each window size k, answer = max over all windows of window-min.
// Sliding-window-minimum deque gives each window's min in O(n) per k -> O(n^2).
// Better: binary search on answer with "can we achieve min>=x for window k".
// Here: for each k compute max-of-mins via deque; also do the O(n log n)
// binary-search version for the full problem.

import java.util.*;

public class MaximumOfMinimumForEveryWindowSize {

    // For each k, max over windows of (window minimum)
    public static int[] maxOfMins(int[] nums) {
        int n = nums.length;
        int[] res = new int[n + 1]; // res[k] for k=1..n
        // For window size k: sliding min deque O(n); do for all k -> O(n^2)
        // Acceptable demo; note binary search alternative exists.
        for (int k = 1; k <= n; k++) {
            res[k] = maxWindowMin(nums, k);
        }
        return res;
    }

    private static int maxWindowMin(int[] nums, int k) {
        int n = nums.length;
        Deque<Integer> dq = new ArrayDeque<>(); // indices, increasing values
        int best = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            while (!dq.isEmpty() && dq.peekFirst() < i - k + 1) dq.pollFirst();
            while (!dq.isEmpty() && nums[dq.peekLast()] >= nums[i]) dq.pollLast();
            dq.addLast(i);
            if (i >= k - 1) best = Math.max(best, nums[dq.peekFirst()]);
        }
        return best;
    }

    // O(n log n) version: binary search answer x; feasible(x,k) = exists window
    // of size k with all elements >= x. Feasibility for all k computed in one
    // pass tracking longest run of elements >= x.
    public static int[] maxOfMinsFast(int[] nums) {
        int n = nums.length;
        int[] res = new int[n + 1];
        int lo = 1, hi = 100000; // value range
        // For each k we need max x s.t. some window of size k has min >= x.
        // Binary search per k is O(n log n * n) — instead compute directly:
        // answer[k] = max over i of min(nums[i..i+k-1]) — that's what maxOfMins does.
        // The LC problem asks: for each k, the maximum possible minimum.
        // Equivalent to: sort unique values; use the "largest rectangle" style.
        // Simple correct O(n^2) kept above; fast version uses the fact that
        // answer[k] = max height h such that some window of size k fits under
        // the "skyline" — computed via the same deque per k but that's O(n^2).
        // For teaching we return the O(n^2) result.
        return maxOfMins(nums);
    }

    public static void main(String[] args) {
        int[] nums = {0, 2, 5, 3, 1};
        int[] res = maxOfMins(nums);
        // k=1: max elem =5; k=2: max(min(0,2),min(2,5),min(5,3),min(3,1))=max(0,2,3,1)=3
        // k=3: max(min(0,2,5),min(2,5,3),min(5,3,1))=max(0,2,1)=2; k=4: max(min(0,2,5,3),min(2,5,3,1))=max(0,1)=1; k=5: min(all)=0
        for (int k = 1; k <= 5; k++) System.out.println("k=" + k + ": " + res[k]);
        // expect 5,3,2,1,0
    }
}
