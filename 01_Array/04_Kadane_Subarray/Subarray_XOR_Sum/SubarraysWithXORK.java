// Problem: Subarrays With XOR K (InterviewBit)
// Link: https://www.interviewbit.com/problems/subarray-with-given-xor/
// Idea: Same prefix-XOR hashmap as Subarray Sum Equals K: count pairs where
// prefix[j] ^ prefix[i] = k, i.e. prefix[j] ^ k seen before. O(n).

import java.util.*;

public class SubarraysWithXORK {

    public static int subarraysXor(int[] A, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        freq.put(0, 1);
        int prefix = 0, count = 0;
        for (int x : A) {
            prefix ^= x;
            count += freq.getOrDefault(prefix ^ k, 0);
            freq.merge(prefix, 1, Integer::sum);
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(subarraysXor(new int[]{1, 2, 3, 4, 5}, 4)); // count subarrays with xor 4
    }
}
