// Problem: Count Number of Nice Subarrays (LeetCode 1248)
// Link: https://leetcode.com/problems/count-number-of-nice-subarrays/
// Idea: "Nice" = subarray with exactly k odd numbers. Map odd->1, even->0
// and count subarrays summing to k via prefix sums + hashmap. O(n).

import java.util.*;

public class CountNumberOfNiceSubarrays {

    public static int numberOfSubarrays(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        freq.put(0, 1);
        int prefix = 0, count = 0;
        for (int x : nums) {
            prefix += (x % 2 == 1) ? 1 : 0;
            count += freq.getOrDefault(prefix - k, 0);
            freq.merge(prefix, 1, Integer::sum);
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(numberOfSubarrays(new int[]{1, 1, 2, 1, 1}, 3)); // 2
        System.out.println(numberOfSubarrays(new int[]{2, 2, 2, 1, 2, 2, 1, 2, 1, 2}, 2)); // 16
    }
}
