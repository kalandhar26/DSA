// Problem: nCr mod p (binomial coefficient modulo prime)
// Link: https://www.geeksforgeeks.org/ncr-mod-p-computing-binomial-coefficient-modulo-prime/
// Idea: Precompute factorials and inverse factorials mod p up to n once;
// nCr = fact[n] * invFact[r] * invFact[n-r] mod p. O(n + log p) per query.

import java.util.*;

public class NCrModuloP {

    private static long[] fact, invFact;
    private static long mod;
    private static int maxN;

    public static void init(int n, long p) {
        mod = p;
        maxN = n;
        fact = new long[n + 1];
        invFact = new long[n + 1];
        fact[0] = 1;
        for (int i = 1; i <= n; i++) fact[i] = fact[i - 1] * i % mod;
        invFact[n] = modPow(fact[n], mod - 2);
        for (int i = n - 1; i >= 0; i--)
            invFact[i] = invFact[i + 1] * (i + 1) % mod;
    }

    public static long nCr(int n, int r) {
        if (r < 0 || r > n) return 0;
        return fact[n] * invFact[r] % mod * invFact[n - r] % mod;
    }

    private static long modPow(long base, long exp) {
        long res = 1;
        base %= mod;
        while (exp > 0) {
            if ((exp & 1) == 1) res = res * base % mod;
            base = base * base % mod;
            exp >>= 1;
        }
        return res;
    }

    public static void main(String[] args) {
        init(100, 1000000007L);
        System.out.println(nCr(5, 2));  // 10
        System.out.println(nCr(10, 3)); // 120
        System.out.println(nCr(50, 25)); // large mod p
    }
}
