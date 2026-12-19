// Problem: Sieve of Eratosthenes (canonical implementation + print primes)
// Link: https://en.wikipedia.org/wiki/Sieve_of_Eratosthenes
// Idea: Boolean array; for each unmarked i, mark all multiples i*i, i*i+i...
// Print all primes <= n. O(n log log n).

import java.util.*;

public class SieveOfEratosthenes {

    public static List<Integer> sieve(int n) {
        boolean[] composite = new boolean[n + 1];
        List<Integer> primes = new ArrayList<>();
        for (int i = 2; i <= n; i++) {
            if (!composite[i]) {
                primes.add(i);
                for (long j = (long) i * i; j <= n; j += i)
                    composite[(int) j] = true;
            }
        }
        return primes;
    }

    public static void main(String[] args) {
        System.out.println(sieve(30)); // [2,3,5,7,11,13,17,19,23,29]
    }
}
