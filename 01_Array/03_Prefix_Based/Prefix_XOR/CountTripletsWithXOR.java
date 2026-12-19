// Problem: Count Triplets That Can Form Two Arrays of Equal XOR
// (LeetCode 1442)
// Link: https://leetcode.com/problems/count-triplets-that-can-form-two-arrays-of-equal-xor/
// Idea: With prefix XOR P, xor(i..j-1) == xor(j..k) simplifies to
// P[i] == P[k+1]. For prefix value v occurring at indices i1<...<im, each
// pair (ia, ib) contributes (ib - ia - 1) valid middle positions j.
// Accumulate per value: cnt*(b-1) - sumOfIndices. O(n).

import java.util.*;

public class CountTripletsWithXOR {

    public static int countTriplets(int[] arr) {
        Map<Integer, long[]> stats = new HashMap<>(); // v -> {count, sumIndices}
        stats.put(0, new long[]{1, 0}); // P[0] = 0 at index 0
        int prefix = 0;
        long answer = 0;
        for (int i = 1; i <= arr.length; i++) {
            prefix ^= arr[i - 1];
            long[] s = stats.get(prefix);
            if (s != null) {
                answer += s[0] * (i - 1) - s[1];
                s[0]++;
                s[1] += i;
            } else {
                stats.put(prefix, new long[]{1, i});
            }
        }
        return (int) answer;
    }

    public static void main(String[] args) {
        System.out.println(countTriplets(new int[]{2, 3, 1, 6})); // 4
        System.out.println(countTriplets(new int[]{1, 1, 1, 1})); // 6
    }
}
