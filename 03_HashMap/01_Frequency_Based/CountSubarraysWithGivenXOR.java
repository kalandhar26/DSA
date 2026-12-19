// Problem: Count number of subarrays with given XOR (InterviewBit)
// Link: https://www.interviewbit.com/problems/subarray-with-given-xor/
// Idea: prefixXor map — same trick as Subarray Sum Equals K but with XOR:
// count += freq[prefix ^ k]. O(n).

import java.util.*;

public class CountSubarraysWithGivenXOR {

    public static int solve(int[] A, int B) {
        Map<Integer, Integer> freq = new HashMap<>();
        freq.put(0, 1);
        int prefix = 0, count = 0;
        for (int x : A) {
            prefix ^= x;
            count += freq.getOrDefault(prefix ^ B, 0);
            freq.merge(prefix, 1, Integer::sum);
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(solve(new int[]{1, 2, 3, 4, 5}, 4)); // subarrays with xor 4
    }
}
