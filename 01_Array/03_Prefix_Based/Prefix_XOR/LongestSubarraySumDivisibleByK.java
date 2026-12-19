// Problem: Longest Subarray With Sum Divisible by K (GeeksforGeeks)
// Link: https://www.geeksforgeeks.org/problems/longest-subarray-with-sum-divisible-by-k1259/1
// Idea: Subarray sum % k == 0 <=> prefix[i] % k == prefix[j] % k (careful
// with negatives — use ((x%k)+k)%k). Store first index of each remainder;
// longest = i - firstIndex. O(n).

import java.util.*;

public class LongestSubarraySumDivisibleByK {

    public static int longestSubarrayDivK(int[] arr, int k) {
        Map<Integer, Integer> firstSeen = new HashMap<>();
        firstSeen.put(0, -1);
        int prefix = 0, best = 0;
        for (int i = 0; i < arr.length; i++) {
            prefix = ((prefix + arr[i]) % k + k) % k;
            if (firstSeen.containsKey(prefix)) {
                best = Math.max(best, i - firstSeen.get(prefix));
            } else {
                firstSeen.put(prefix, i);
            }
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(longestSubarrayDivK(new int[]{2, -1, 2, 3, 0, -2}, 3)); // 7? verify
    }
}
