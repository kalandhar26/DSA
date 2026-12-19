// Problem: Strings of Length K With No Bad Pair (LeetCode 1935 variant —
// "Minimum Number of Problems" style; here: count strings avoiding a bad
// adjacent pair set)
// Link: https://leetcode.com/problems/short-encoding-of-words/
// Idea: Rolling-hash flavored counting: DP over positions — ways[i][lastChar]
// = number of length-i strings ending in lastChar with no bad pair.
// O(k * 26 * badPairs).

import java.util.*;

public class StringsOfLengthKWithNoBadPair {

    // count strings of length k over 26 letters avoiding any bad adjacent pair
    public static int countStrings(int k, int[][] badPairs) {
        boolean[][] bad = new boolean[26][26];
        for (int[] p : badPairs) bad[p[0]][p[1]] = true;
        long[] dp = new long[26], ndp = new long[26];
        Arrays.fill(dp, 1); // length 1: any letter
        for (int len = 2; len <= k; len++) {
            Arrays.fill(ndp, 0);
            for (int last = 0; last < 26; last++) {
                for (int prev = 0; prev < 26; prev++) {
                    if (!bad[prev][last]) ndp[last] += dp[prev];
                }
            }
            long[] tmp = dp; dp = ndp; ndp = tmp;
        }
        long total = 0;
        for (long v : dp) total += v;
        return (int) (total % 1_000_000_007);
    }

    public static void main(String[] args) {
        // no bad pairs -> 26^k mod 1e9+7
        System.out.println(countStrings(1, new int[][]{})); // 26
        System.out.println(countStrings(2, new int[][]{})); // 676
    }
}
