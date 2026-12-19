// Problem: Non-Negative Integers Without Consecutive Ones (LC 600)
// Link: https://leetcode.com/problems/non-negative-integers-without-consecutive-ones/
// Idea: Count binary strings <= n with no "11". Digit DP over bits of n:
// track prev bit + tight. Fibonacci-like counts for free positions.
// O(log n).

public class NonNegativeIntegersWithoutConsecutiveOnes {

    public static int findIntegers(int n) {
        if (n == 0) return 1;
        // dp over bit positions; tight = still equal to n's prefix
        // count[pos][prevOne][tight] via recursion
        return dfs(n, 0, 0, true);
    }

    // pos = bit index from MSB; prev = previous bit placed
    private static int dfs(int n, int pos, int prev, boolean tight) {
        int totalBits = 32 - Integer.numberOfLeadingZeros(n);
        if (pos == totalBits) return 1; // completed a valid number
        int bit = (n >> (totalBits - 1 - pos)) & 1;
        int count = 0;
        for (int d = 0; d <= 1; d++) {
            if (tight && d > bit) break;
            if (d == 1 && prev == 1) continue; // no consecutive ones
            boolean newTight = tight && d == bit;
            if (newTight) {
                count += dfs(n, pos + 1, d, true);
            } else {
                // not tight: count all valid completions of remaining bits
                count += countFree(totalBits - pos - 1, d);
            }
        }
        return count;
    }

    // count binary strings of length `len` avoiding "11", first bit = prev
    private static int countFree(int len, int prev) {
        int[] dp0 = new int[len + 1], dp1 = new int[len + 1];
        dp0[0] = 1; dp1[0] = prev == 1 ? 0 : 1;
        for (int i = 1; i <= len; i++) {
            dp0[i] = dp0[i - 1] + dp1[i - 1];
            dp1[i] = dp0[i - 1];
        }
        return dp0[len] + dp1[len];
    }

    public static void main(String[] args) {
        System.out.println(findIntegers(5));  // 5 ([0,1,2,4,5])
        System.out.println(findIntegers(1));  // 2 ([0,1])
    }
}
