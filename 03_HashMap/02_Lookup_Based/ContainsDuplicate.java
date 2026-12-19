// Problem: Contains Duplicate (LeetCode 217)
// Link: https://leetcode.com/problems/contains-duplicate/
// Idea: If n+1 numbers are drawn from only n possible values, a duplicate
// must exist. Hash set detects it in one pass. O(n).

import java.util.*;

public class ContainsDuplicate {

    public static boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int x : nums) {
            if (!seen.add(x)) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(containsDuplicate(new int[]{1, 2, 3, 1})); // true
        System.out.println(containsDuplicate(new int[]{1, 2, 3, 4})); // false
    }
}
