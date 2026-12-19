// Problem: Count of Integers (LC 600-related / digit DP generic)
// Link: https://leetcode.com/problems/count-numbers-with-unique-digits/ (family)
// Idea: Generic digit DP template — count numbers in [0, n] satisfying a
// digit property, using tight-flag recursion + memoization. Here: count
// numbers whose digits are all EVEN. Demonstrates the reusable pattern.
// O(log n).

import java.util.*;

public class CountOfIntegers {

    private String s;
    private Map<String, Integer> memo;

    // count numbers in [0, n] with all digits even
    public int countEvenDigitNumbers(int n) {
        s = String.valueOf(n);
        memo = new HashMap<>();
        return dfs(0, true);
    }

    private int dfs(int pos, boolean tight) {
        if (pos == s.length()) return 1;
        String key = pos + "," + tight;
        if (memo.containsKey(key)) return memo.get(key);
        int limit = tight ? s.charAt(pos) - '0' : 9;
        int count = 0;
        for (int d = 0; d <= limit; d++) {
            if (d % 2 != 0) continue; // only even digits
            boolean newTight = tight && d == limit;
            if (newTight) {
                count += dfs(pos + 1, true);
            } else {
                // free positions: count even-digit completions = 5^(remaining)
                int remaining = s.length() - pos - 1;
                count += (int) Math.pow(5, remaining);
            }
        }
        memo.put(key, count);
        return count;
    }

    public static void main(String[] args) {
        CountOfIntegers c = new CountOfIntegers();
        System.out.println(c.countEvenDigitNumbers(25)); // verify: {0,2,4,6,8,20,22,24} -> 8? but 0 counts
    }
}
