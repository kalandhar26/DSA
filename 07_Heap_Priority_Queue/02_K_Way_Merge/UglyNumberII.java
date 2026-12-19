// Problem: Ugly Number II (LeetCode 264)
// Link: https://leetcode.com/problems/ugly-number-ii/
// Idea: Ugly numbers are built from primes 2,3,5. Keep three pointers
// i2,i3,i5 into the result list; next ugly = min(2*u[i2], 3*u[i3], 5*u[i5]);
// advance pointer(s) that produced the min. O(n).

import java.util.*;

public class UglyNumberII {

    public static int nthUglyNumber(int n) {
        int[] dp = new int[n + 1];
        dp[1] = 1;
        int i2 = 1, i3 = 1, i5 = 1;
        for (int i = 2; i <= n; i++) {
            int v2 = dp[i2] * 2, v3 = dp[i3] * 3, v5 = dp[i5] * 5;
            int min = Math.min(v2, Math.min(v3, v5));
            dp[i] = min;
            if (min == v2) i2++;
            if (min == v3) i3++;
            if (min == v5) i5++;
        }
        return dp[n];
    }

    public static void main(String[] args) {
        System.out.println(nthUglyNumber(10)); // 12
        System.out.println(nthUglyNumber(1));  // 1
    }
}
