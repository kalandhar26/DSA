// Problem: Closest Prime Numbers in Range (GFG variant)
// Link: https://practice.geeksforgeeks.org/problems/closest-prime-numbers-in-a-range/1
// Idea: Sieve primes up to r, collect primes in [l,r], return pair with min
// difference (or {-1,-1} if fewer than 2). O(r log log r).

import java.util.*;

public class ClosestPrimeNumbersInRange {

    public static int[] closestPrimes(int l, int r) {
        if (r < 2) return new int[]{-1, -1};
        boolean[] comp = new boolean[r + 1];
        for (int i = 2; (long) i * i <= r; i++)
            if (!comp[i])
                for (long j = (long) i * i; j <= r; j += i)
                    comp[(int) j] = true;
        List<Integer> primes = new ArrayList<>();
        for (int i = Math.max(2, l); i <= r; i++)
            if (!comp[i]) primes.add(i);
        if (primes.size() < 2) return new int[]{-1, -1};
        int best = Integer.MAX_VALUE, a = -1, b = -1;
        for (int i = 1; i < primes.size(); i++) {
            int diff = primes.get(i) - primes.get(i - 1);
            if (diff < best) {
                best = diff;
                a = primes.get(i - 1);
                b = primes.get(i);
            }
        }
        return new int[]{a, b};
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(closestPrimes(10, 30))); // [11,13] or [17,19]? diffs: 11-13=2,17-19=2 -> first found [11,13]
        System.out.println(Arrays.toString(closestPrimes(1, 10)));  // [2,3]
    }
}
