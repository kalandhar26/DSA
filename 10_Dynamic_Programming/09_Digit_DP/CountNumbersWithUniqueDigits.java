// Problem: Count Numbers With Unique Digits (LeetCode 357)
// Link: https://leetcode.com/problems/count-numbers-with-unique-digits/
// Idea: Count numbers <= n with all distinct digits. For each digit-length L,
// count = 9 * P(9, L-1) permutations. Handle the boundary number n digit by
// digit with a "tight" flag. O(log n).

public class CountNumbersWithUniqueDigits {

    public static int countNumbersWithUniqueDigits(int n) {
        if (n == 0) return 1;
        // count for lengths < len(n)
        int digits = String.valueOf(n).length();
        int count = 0;
        for (int len = 1; len < digits; len++) {
            count += countWithDigits(len);
        }
        // handle n itself digit-by-digit with tight constraint
        String s = String.valueOf(n);
        boolean[] used = new boolean[10];
        int cur = 0;
        for (int i = 0; i < digits; i++) {
            int d = s.charAt(i) - '0';
            for (int x = (i == 0 ? 1 : 0); x < d; x++) {
                if (!used[x]) {
                    // remaining positions can be any unused digit
                    cur += perm(9 - i, digits - i - 1);
                }
            }
            if (used[d]) return count + cur; // n has dup digit -> stop
            used[d] = true;
        }
        return count + cur + 1; // +1 for n itself
    }

    // numbers with exactly `len` digits all unique
    private static int countWithDigits(int len) {
        int res = 9;
        for (int i = 1; i < len; i++) res *= (9 - i);
        return res;
    }

    // permutations P(total, k)
    private static int perm(int total, int k) {
        int res = 1;
        for (int i = 0; i < k; i++) res *= (total - i);
        return res;
    }

    public static void main(String[] args) {
        System.out.println(countNumbersWithUniqueDigits(10));  // 10
        System.out.println(countNumbersWithUniqueDigits(0));   // 1
        System.out.println(countNumbersWithUniqueDigits(100)); // 90? verify
    }
}
