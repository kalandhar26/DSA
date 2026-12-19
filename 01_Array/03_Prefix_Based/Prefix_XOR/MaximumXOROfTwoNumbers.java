// Problem: Maximum XOR of Two Numbers in an Array (LeetCode 421)
// Link: https://leetcode.com/problems/maximum-xor-of-two-numbers-in-an-array/
// Idea: Greedy bit-by-bit (binary trie idea simplified): try to build the
// max XOR from the highest bit down. For each bit, check if there exist two
// numbers whose XOR has that bit set while keeping higher bits at best.
// O(n * 32 * n) worst — acceptable; trie version in 14_Trie/03_XOR_Trie.

import java.util.*;

public class MaximumXOROfTwoNumbers {

    public static int findMaximumXOR(int[] nums) {
        int max = 0;
        // Try bits from high to low; keep candidate prefix.
        for (int bit = 30; bit >= 0; bit--) {
            int candidate = max | (1 << bit);
            Set<Integer> prefixes = new HashSet<>();
            for (int num : nums) prefixes.add(num & candidate);
            boolean possible = false;
            for (int num : nums) {
                if (prefixes.contains((num & candidate) ^ candidate)) {
                    possible = true;
                    break;
                }
            }
            if (possible) max = candidate;
        }
        return max;
    }

    public static void main(String[] args) {
        System.out.println(findMaximumXOR(new int[]{3, 10, 5, 25, 2, 8})); // 28
        System.out.println(findMaximumXOR(new int[]{0}));                 // 0
    }
}
