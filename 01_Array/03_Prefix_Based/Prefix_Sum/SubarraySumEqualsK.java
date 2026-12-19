// Problem: Subarray Sum Equals K (LeetCode 560)
// Link: https://leetcode.com/problems/subarray-sum-equals-k/
// Idea: prefix[i] - prefix[j] = k  <=>  prefix[i] - k = prefix[j]. Store
// prefix sums in a hash map; for each new prefix check if prefix-k was seen.
// Works with negatives too. O(n).

import java.util.*;

public class SubarraySumEqualsK {

    public static int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1); // empty prefix before index 0
        int prefix = 0, count = 0;
        for (int x : nums) {
            prefix += x;
            count += prefixCount.getOrDefault(prefix - k, 0);
            prefixCount.merge(prefix, 1, Integer::sum);
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(subarraySum(new int[]{1, 1, 1}, 2));        // 2
        System.out.println(subarraySum(new int[]{1, 2, 3}, 3));        // 2
        System.out.println(subarraySum(new int[]{-1, -1, 1}, 0));      // 1
    }
}
