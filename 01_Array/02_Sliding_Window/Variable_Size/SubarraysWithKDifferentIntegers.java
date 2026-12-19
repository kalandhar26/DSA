// Problem: Subarrays With K Different Integers (LeetCode 992)
// Link: https://leetcode.com/problems/subarrays-with-k-different-integers/
// Idea: Count subarrays with EXACTLY k distinct = (at most k) - (at most k-1).
// Helper slides a window counting distinct values via a frequency map.
// O(n) time.

import java.util.*;

public class SubarraysWithKDifferentIntegers {

    public static int subarraysWithKDistinct(int[] nums, int k) {
        return atMost(nums, k) - atMost(nums, k - 1);
    }

    static int atMost(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        int left = 0, count = 0;
        for (int right = 0; right < nums.length; right++) {
            freq.merge(nums[right], 1, Integer::sum);
            while (freq.size() > k) {
                int out = nums[left++];
                freq.merge(out, -1, Integer::sum);
                if (freq.get(out) == 0) freq.remove(out);
            }
            count += right - left + 1; // every window ending at right is valid
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(subarraysWithKDistinct(new int[]{1, 2, 1, 2, 3}, 2)); // 8
    }
}
