// Problem: Happy Number (LeetCode 202)
// Link: https://leetcode.com/problems/happy-number/
// Idea: Repeatedly sum squares of digits. If we revisit a number we're in a
// loop -> not happy; if we hit 1 -> happy. Set detects the loop. O(log n).

import java.util.*;

public class HappyNumber {

    public static boolean isHappy(int n) {
        Set<Integer> seen = new HashSet<>();
        while (n != 1 && seen.add(n)) {
            int sum = 0;
            while (n > 0) {
                int d = n % 10;
                sum += d * d;
                n /= 10;
            }
            n = sum;
        }
        return n == 1;
    }

    public static void main(String[] args) {
        System.out.println(isHappy(19)); // true
        System.out.println(isHappy(2));  // false
    }
}
