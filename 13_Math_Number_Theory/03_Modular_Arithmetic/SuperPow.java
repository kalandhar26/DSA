// Problem: Super Pow (LeetCode 372)
// Link: https://leetcode.com/problems/super-pow/
// Idea: Compute a^b mod m where b is a huge number given as array of digits.
// Process digits right-to-left: result = result * a^(10^i) mod m; precompute
// a^(10^i) by repeated squaring (10 times per position). O(len(b) * 10 * log m).

public class SuperPow {

    private static final int MOD = 1337;

    public static int superPow(int a, int[] b) {
        // number b = d0 d1 ... dk evaluated left-to-right in base 10:
        // res = res^10 * a^digit for each digit
        int result = 1;
        int base = a % MOD;
        for (int digit : b) {
            result = (int) (powmod(result, 10) * powmod(base, digit) % MOD);
        }
        return result;
    }

    private static long powmod(long base, long exp) {
        long res = 1;
        base %= MOD;
        while (exp > 0) {
            if ((exp & 1) == 1) res = res * base % MOD;
            base = base * base % MOD;
            exp >>= 1;
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(superPow(2, new int[]{3}));        // 8
        System.out.println(superPow(2, new int[]{0}));        // 1
        System.out.println(superPow(2147483647, new int[]{2,0,0})); // verify
    }
}
