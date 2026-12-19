// Problem: Contains Duplicate II (LeetCode 219)
// Link: https://leetcode.com/problems/contains-duplicate-ii/
// Idea: Sliding window of size k — keep last-seen index per value in a map;
// a duplicate within distance k means |i - lastIdx| <= k. O(n).

import java.util.*;

public class ContainsDuplicateII {

    public static boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer, Integer> lastSeen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            Integer prev = lastSeen.get(nums[i]);
            if (prev != null && i - prev <= k) return true;
            lastSeen.put(nums[i], i);
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(containsNearbyDuplicate(new int[]{1, 2, 3, 1, 2, 3}, 2)); // true
        System.out.println(containsNearbyDuplicate(new int[]{1, 2, 3, 1, 2, 3}, 1)); // false
    }
}
