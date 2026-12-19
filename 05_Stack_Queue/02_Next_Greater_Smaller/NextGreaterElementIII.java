// Problem: Next Greater Element III (LeetCode 556)
// Link: https://leetcode.com/problems/next-greater-element-iii/
// Idea: Smallest number > n using same digits = "next permutation" of the
// digit string. Find ascent, swap with smallest larger digit to the right,
// sort the suffix ascending. If none, return -1. O(digits^2).

import java.util.*;

public class NextGreaterElementIII {

    public static int nextGreaterElement(int n) {
        char[] digits = Integer.toString(n).toCharArray();
        int i = digits.length - 2;
        while (i >= 0 && digits[i] >= digits[i + 1]) i--;
        if (i < 0) return -1;
        int j = digits.length - 1;
        while (digits[j] <= digits[i]) j--;
        char tmp = digits[i];
        digits[i] = digits[j];
        digits[j] = tmp;
        Arrays.sort(digits, i + 1, digits.length);
        try {
            return Integer.parseInt(new String(digits));
        } catch (NumberFormatException e) {
            return -1; // overflow
        }
    }

    public static void main(String[] args) {
        System.out.println(nextGreaterElement(12));    // 21
        System.out.println(nextGreaterElement(21));    // -1
        System.out.println(nextGreaterElement(12345)); // 12354
    }
}
