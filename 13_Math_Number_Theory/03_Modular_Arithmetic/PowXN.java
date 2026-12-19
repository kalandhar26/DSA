// Problem: Pow(x, n) (LeetCode 50)
// Link: https://leetcode.com/problems/powx-n/
// Idea: Fast exponentiation — square base, halve exponent. Handle negative
// exponent via 1/result. O(log n).

public class PowXN {

    public static double myPow(double x, int n) {
        long exp = n; // use long to handle Integer.MIN_VALUE
        if (exp < 0) {
            x = 1 / x;
            exp = -exp;
        }
        double result = 1;
        while (exp > 0) {
            if ((exp & 1) == 1) result *= x;
            x *= x;
            exp >>= 1;
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(myPow(2.0, 10));   // 1024.0
        System.out.println(myPow(2.1, 3));    // 9.261
        System.out.println(myPow(2.0, -2));   // 0.25
    }
}
