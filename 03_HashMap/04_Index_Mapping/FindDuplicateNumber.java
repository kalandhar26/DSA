// Problem: Find the Duplicate Number (LeetCode 287 — array version)
// Link: https://leetcode.com/problems/find-the-duplicate-number/
// Idea: Floyd's cycle detection on the "linked list" nums[i] -> nums[nums[i]].
// The duplicate creates a cycle; find cycle entry = duplicate. O(n), O(1).
// (HashSet O(n) alternative also shown.)

import java.util.*;

public class FindDuplicateNumber {

    public static int findDuplicate(int[] nums) {
        // Phase 1: find meeting point inside cycle
        int slow = nums[0], fast = nums[0];
        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);
        // Phase 2: entry point
        slow = nums[0];
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }
        return slow;
    }

    // Hash-set version
    public static int findDuplicateSet(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int x : nums) {
            if (!seen.add(x)) return x;
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(findDuplicate(new int[]{1, 3, 4, 2, 2})); // 2
        System.out.println(findDuplicateSet(new int[]{1, 3, 4, 2, 2})); // 2
    }
}
