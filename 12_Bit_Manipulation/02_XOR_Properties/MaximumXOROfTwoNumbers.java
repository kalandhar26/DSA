// Problem: Maximum XOR of Two Numbers in an Array (LeetCode 421)
// Link: https://leetcode.com/problems/maximum-xor-of-two-numbers/
// Idea: Greedy bit-by-bit with a HashSet: try to set answer's bit from MSB;
// check if any pair achieves prefix^bit via set lookup (num ^ prefix^bit).
// O(32n).

import java.util.*;

public class MaximumXOROfTwoNumbers {

    public static int findMaximumXOR(int[] nums) {
        int max = 0;
        int mask = 0;
        for (int bit = 31; bit >= 0; bit--) {
            mask |= (1 << bit);
            Set<Integer> prefixes = new HashSet<>();
            for (int num : nums) prefixes.add(num & mask);
            int candidate = max | (1 << bit);
            for (int p : prefixes) {
                if (prefixes.contains(candidate ^ p)) {
                    max = candidate;
                    break;
                }
            }
        }
        return max;
    }

    public static void main(String[] args) {
        System.out.println(findMaximumXOR(new int[]{3,10,5,25,2,8})); // 28
        System.out.println(findMaximumXOR(new int[]{14,70,53,83,13,54,93,90})); // 127? verify
    }
}
