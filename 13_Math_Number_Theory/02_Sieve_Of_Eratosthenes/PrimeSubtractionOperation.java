// Problem: Prime Subtraction Operation (GFG — make array elements prime)
// Link: https://practice.geeksforgeeks.org/problems/prime-subtraction-operation/0
// Idea: For each element, subtract the smallest prime <= it? Variant: count
// operations to make all elements prime by subtracting primes. Here we demo:
// for each x, find nearest prime <= x and count steps. Uses sieve for primes.
// O(n log log max + n).

import java.util.*;

public class PrimeSubtractionOperation {

    // for each element, min subtractions of a prime to reach a prime
    public static int[] primeSteps(int[] arr, int maxVal) {
        boolean[] comp = new boolean[maxVal + 1];
        for (int i = 2; (long) i * i <= maxVal; i++)
            if (!comp[i])
                for (long j = (long) i * i; j <= maxVal; j += i)
                    comp[(int) j] = true;
        // prevPrime[x] = largest prime <= x
        int[] prevPrime = new int[maxVal + 1];
        int last = -1;
        for (int i = 2; i <= maxVal; i++) {
            if (!comp[i]) last = i;
            prevPrime[i] = last;
        }
        int[] res = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            int x = arr[i];
            if (x < 2) { res[i] = -1; continue; }
            int p = prevPrime[x];
            res[i] = (x == p) ? 0 : x - p; // steps to subtract down to prime
        }
        return res;
    }

    public static void main(String[] args) {
        int[] arr = {4, 6, 8, 9, 10};
        System.out.println(Arrays.toString(primeSteps(arr, 10)));
        // 4->3 (1 step? 4-3=1), 6->5(1), 8->7(1), 9->7(2), 10->7(3)
    }
}
