// Problem: Counting Bits (LeetCode 338)
// Link: https://leetcode.com/problems/counting-bits/
// Idea: dp[i] = dp[i>>1] + (i&1) — reuse previous result. Or Brian
// Kernighan per number. O(n).

import java.util.*;

public class CountingBits {

    public static int[] countBits(int n) {
        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            dp[i] = dp[i >> 1] + (i & 1);
        }
        return dp;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(countBits(5))); // [0,1,1,2,1,2]
    }
}
