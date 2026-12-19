// Problem: Count Primes (LeetCode 204)
// Link: https://leetcode.com/problems/count-primes/
// Idea: Sieve of Eratosthenes — mark multiples of each prime up to n.
// Count unmarked. O(n log log n).

public class CountPrimes {

    public static int countPrimes(int n) {
        if (n <= 2) return 0;
        boolean[] isComposite = new boolean[n];
        int count = 0;
        for (int i = 2; i < n; i++) {
            if (!isComposite[i]) {
                count++;
                for (long j = (long) i * i; j < n; j += i)
                    isComposite[(int) j] = true;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(countPrimes(10)); // 4 (2,3,5,7)
        System.out.println(countPrimes(2));  // 0
        System.out.println(countPrimes(1));  // 0
    }
}
