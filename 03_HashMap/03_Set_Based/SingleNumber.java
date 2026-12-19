// Problem: Single Number (LeetCode 136)
// Link: https://leetcode.com/problems/single-number/
// Idea: Every element appears twice except one. XOR all numbers — duplicates
// cancel (x^x=0), leaving the single. O(n), O(1). Hash-set alternative below.

import java.util.*;

public class SingleNumber {

    public static int singleNumber(int[] nums) {
        int xor = 0;
        for (int x : nums) xor ^= x;
        return xor;
    }

    // Hash-set version for comparison
    public static int singleNumberSet(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int x : nums) {
            if (!seen.add(x)) seen.remove(x); // seen twice -> remove
        }
        return seen.iterator().next();
    }

    public static void main(String[] args) {
        System.out.println(singleNumber(new int[]{4, 1, 2, 1, 2})); // 4
        System.out.println(singleNumberSet(new int[]{4, 1, 2, 1, 2})); // 4
    }
}
