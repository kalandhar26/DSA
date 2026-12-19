// Problem: Longest Continuous Subarray With Absolute Diff <= Limit
// (LeetCode 1438)
// Idea: Window [left,right] valid iff max-min <= limit. Maintain monotonic
// deques for max and min; expand right, shrink left while invalid. O(n).

import java.util.*;

public class LongestContinuousSubarray {

    public static int longestSubarray(int[] nums, int limit) {
        Deque<Integer> maxDq = new ArrayDeque<>(); // decreasing
        Deque<Integer> minDq = new ArrayDeque<>(); // increasing
        int left = 0, best = 0;
        for (int right = 0; right < nums.length; right++) {
            while (!maxDq.isEmpty() && nums[maxDq.peekLast()] <= nums[right]) maxDq.pollLast();
            maxDq.addLast(right);
            while (!minDq.isEmpty() && nums[minDq.peekLast()] >= nums[right]) minDq.pollLast();
            minDq.addLast(right);
            while (nums[maxDq.peekFirst()] - nums[minDq.peekFirst()] > limit) {
                left++;
                if (maxDq.peekFirst() < left) maxDq.pollFirst();
                if (minDq.peekFirst() < left) minDq.pollFirst();
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(longestSubarray(new int[]{8, 2, 4, 7, 4, 7, 5, 5, 4, 8}, 4)); // 5
        System.out.println(longestSubarray(new int[]{10, 1, 2, 4, 7, 2}, 5));           // 4
    }
}
