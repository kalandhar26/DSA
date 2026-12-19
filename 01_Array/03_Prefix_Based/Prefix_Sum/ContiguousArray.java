// Problem: Contiguous Array (LeetCode 560 variant — 525)
// Link: https://leetcode.com/problems/contiguous-array/
// Idea: Treat 0 as -1 and 1 as +1. A subarray with equal 0s and 1s has sum 0,
// i.e. two equal prefix sums. Store first index of each prefix sum.
// O(n) time.

import java.util.*;

public class ContiguousArray {

    public static int findMaxLength(int[] nums) {
        Map<Integer, Integer> firstSeen = new HashMap<>();
        firstSeen.put(0, -1);
        int prefix = 0, best = 0;
        for (int i = 0; i < nums.length; i++) {
            prefix += nums[i] == 0 ? -1 : 1;
            if (firstSeen.containsKey(prefix)) {
                best = Math.max(best, i - firstSeen.get(prefix));
            } else {
                firstSeen.put(prefix, i);
            }
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(findMaxLength(new int[]{0, 1}));                    // 2
        System.out.println(findMaxLength(new int[]{0, 1, 0, 0, 0, 0, 1, 1}));  // 8
    }
}
