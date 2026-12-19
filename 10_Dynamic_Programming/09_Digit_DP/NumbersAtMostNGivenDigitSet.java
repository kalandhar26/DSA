// Problem: Numbers At Most N Given Digit Set (LeetCode 1066)
// Link: https://leetcode.com/problems/numbers-at-most-n-given-digit-set/
// Idea: Count numbers formable from digit set that are <= n. Digit DP:
// process n's digits left-to-right with tight flag; at each position, any
// smaller available digit is "free" (count += 10^remaining... generalize
// to variable radix). O(digits * set).

import java.util.*;

public class NumbersAtMostNGivenDigitSet {

    private Set<Integer> digits;
    private String nStr;
    private int[] pow10;

    public int atMostNGivenDigitSet(String[] digitsArr, int n) {
        digits = new HashSet<>();
        for (String d : digitsArr) digits.add(Integer.parseInt(d));
        nStr = String.valueOf(n);
        int len = nStr.length();
        pow10 = new int[len + 1];
        pow10[0] = 1;
        for (int i = 1; i <= len; i++) pow10[i] = pow10[i - 1] * digits.size();
        return dfs(0, true);
    }

    // count numbers with prefix built so far, at position pos, tight = still == n prefix
    private int dfs(int pos, boolean tight) {
        if (pos == nStr.length()) return 1; // the number n-prefix itself counts once
        // try each digit
        int count = 0;
        int limit = tight ? nStr.charAt(pos) - '0' : 9;
        for (int d : digits) {
            if (d > limit) continue;
            boolean newTight = tight && d == limit;
            if (newTight) {
                count += dfs(pos + 1, true);
            } else {
                // not tight: remaining positions free -> digits.size()^(remaining)
                int remaining = nStr.length() - pos - 1;
                count += pow10[remaining];
            }
        }
        return count;
    }

    public static void main(String[] args) {
        NumbersAtMostNGivenDigitSet s = new NumbersAtMostNGivenDigitSet();
        System.out.println(s.atMostNGivenDigitSet(new String[]{"1","3","5"}, 100)); // 20
        System.out.println(s.atMostNGivenDigitSet(new String[]{"0","1"}, 1000)); // 21? verify
    }
}
