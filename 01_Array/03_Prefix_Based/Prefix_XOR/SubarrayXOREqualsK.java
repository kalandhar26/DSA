// Problem: Subarray XOR Equals K (GeeksforGeeks)
// Link: https://www.geeksforgeeks.org/problems/subarrays-with-xor-k/1
// Idea: xor(i..j) = prefixXor[j] ^ prefixXor[i-1]. We need prefixXor[j] ^ k
// to have appeared before — same hash-map trick as Subarray Sum Equals K,
// but with XOR instead of subtraction. O(n).

import java.util.*;

public class SubarrayXOREqualsK {

    public static int subarrayXorK(int[] arr, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        freq.put(0, 1);
        int prefix = 0, count = 0;
        for (int x : arr) {
            prefix ^= x;
            count += freq.getOrDefault(prefix ^ k, 0);
            freq.merge(prefix, 1, Integer::sum);
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(subarrayXorK(new int[]{4, 2, 2, 6, 4}, 6)); // 3
    }
}
