// Problem: Ugly Number (LC 263)
// Link: https://leetcode.com/problems/ugly-number/
// Idea: Keep dividing by 2,3,5 until 1 remains -> ugly. Handle negatives.
// O(log n).

public class UglyNumber {

    public static boolean isUgly(int n) {
        if (n <= 0) return false;
        int[] primes = {2, 3, 5};
        for (int p : primes) {
            while (n % p == 0) n /= p;
        }
        return n == 1;
    }

    public static void main(String[] args) {
        System.out.println(isUgly(6));    // true (2*3)
        System.out.println(isUgly(8));    // true (2^3)
        System.out.println(isUgly(14));   // false (has 7)
        System.out.println(isUgly(1));    // true
    }
}
