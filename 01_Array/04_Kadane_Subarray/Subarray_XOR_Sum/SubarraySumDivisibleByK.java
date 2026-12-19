// Problem: Subarray Sum Divisible by K (LeetCode 974)
// Link: https://leetcode.com/problems/subarray-sums-divisible-by-k/
// Idea: prefix[i] % k == prefix[j] % k means the subarray between them sums
// to a multiple of k. Store counts of each remainder (normalized for
// negatives). O(n).

import java.util.*;

public class SubarraySumDivisibleByK {

    public static int subarraysDivByK(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        freq.put(0, 1);
        int prefix = 0, count = 0;
        for (int x : nums) {
            prefix = ((prefix + x) % k + k) % k;
            count += freq.getOrDefault(prefix, 0);
            freq.merge(prefix, 1, Integer::sum);
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(subarraysDivByK(new int[]{4, 5, 0, -2, -3, 1}, 5)); // 7
        System.out.println(subarraysDivByK(new int[]{5}, 5));                 // 1
    }
}
