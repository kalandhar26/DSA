// Problem: Sliding Window Maximum (LeetCode 239)
// Link: https://leetcode.com/problems/sliding-window-maximum/
// Idea: Monotonic deque of indices with decreasing values — front is always
// the window max. Expire old indices, pop smaller values. O(n).

import java.util.*;

public class SlidingWindowMaximum {

    public static int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> dq = new ArrayDeque<>();
        int[] res = new int[nums.length - k + 1];
        for (int i = 0; i < nums.length; i++) {
            while (!dq.isEmpty() && dq.peekFirst() <= i - k) dq.pollFirst();
            while (!dq.isEmpty() && nums[dq.peekLast()] <= nums[i]) dq.pollLast();
            dq.addLast(i);
            if (i >= k - 1) res[i - k + 1] = nums[dq.peekFirst()];
        }
        return res;
    }

    public static void main(String[] args) {
        int[] res = maxSlidingWindow(new int[]{1, 3, -1, -3, 5, 3, 6, 7}, 3);
        for (int x : res) System.out.print(x + " ");
        System.out.println(); // 3 3 5 5 6 7
    }
}
