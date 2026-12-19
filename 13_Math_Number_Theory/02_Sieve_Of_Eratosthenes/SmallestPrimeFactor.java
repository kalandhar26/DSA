// Problem: Smallest Prime Factor (SPF) array via sieve
// Link: https://www.geeksforgeeks.org/sieve-of-eratosthenes/
// Idea: During sieve, record the FIRST prime that divides each number —
// that's its smallest prime factor. O(n log log n).

import java.util.*;

public class SmallestPrimeFactor {

    public static int[] smallestPrimeFactors(int n) {
        int[] spf = new int[n + 1];
        for (int i = 0; i <= n; i++) spf[i] = i;
        for (int i = 2; (long) i * i <= n; i++) {
            if (spf[i] == i) { // i is prime
                for (long j = (long) i * i; j <= n; j += i) {
                    if (spf[(int) j] == j) spf[(int) j] = i;
                }
            }
        }
        return spf;
    }

    public static void main(String[] args) {
        int[] spf = smallestPrimeFactors(20);
        for (int i = 2; i <= 20; i++)
            System.out.println(i + " -> " + spf[i]);
        // 12 -> 2, 15 -> 3, 17 -> 17
    }
}
