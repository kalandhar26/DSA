// Problem: Numbers With Repeated Digits (LC 1012 variant)
// Link: https://leetcode.com/problems/numbers-with-repeated-digits/ (inverse)
// Idea: Count numbers <= n that HAVE at least one repeated digit = n+1 -
// count(unique). Reuse unique-digit counter. O(log n).

public class NumbersWithRepeatedDigits {

    // count <= n with at least one repeated digit (n >= 0)
    public static int numsWithRepeatedDigits(int n) {
        if (n <= 0) return 0;
        int unique = countUnique(n);
        return n + 1 - unique;
    }

    private static int countUnique(int n) {
        // numbers in [1, n] with all unique digits + 1 for number 0
        int digits = String.valueOf(n).length();
        int count = 0;
        for (int len = 1; len < digits; len++) count += countLen(len);
        // boundary
        String s = String.valueOf(n);
        boolean[] used = new boolean[10];
        int cur = 0;
        for (int i = 0; i < digits; i++) {
            int d = s.charAt(i) - '0';
            for (int x = (i == 0 ? 1 : 0); x < d; x++) {
                if (!used[x]) cur += perm(9 - i, digits - i - 1);
            }
            if (used[d]) return count + cur + 1; // n itself has dup
            used[d] = true;
        }
        return count + cur + 1; // includes n if unique, +1 for 0
    }

    private static int countLen(int len) {
        int res = 9;
        for (int i = 1; i < len; i++) res *= (9 - i);
        return res;
    }

    private static int perm(int total, int k) {
        int res = 1;
        for (int i = 0; i < k; i++) res *= (total - i);
        return res;
    }

    public static void main(String[] args) {
        System.out.println(numsWithRepeatedDigits(25));  // 1 (only 22)
        System.out.println(numsWithRepeatedDigits(100)); // 10? verify
    }
}
