// Problem: Binary Subarrays With Sum (LeetCode 930)
// Link: https://leetcode.com/problems/binary-subarrays-with-sum/
// Idea: Count subarrays with sum == goal using prefix sums + hashmap —
// identical pattern to Subarray Sum Equals K, input happens to be 0/1.
// O(n).

import java.util.*;

public class BinarySubarraysWithSum {

    public static int numSubarraysWithSum(int[] nums, int goal) {
        Map<Integer, Integer> freq = new HashMap<>();
        freq.put(0, 1);
        int prefix = 0, count = 0;
        for (int x : nums) {
            prefix += x;
            count += freq.getOrDefault(prefix - goal, 0);
            freq.merge(prefix, 1, Integer::sum);
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(numSubarraysWithSum(new int[]{1, 0, 1, 0, 1}, 2)); // 4
        System.out.println(numSubarraysWithSum(new int[]{0, 0, 0, 0, 0}, 0)); // 15
    }
}
