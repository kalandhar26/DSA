// Problem: Letter Combinations of Phone Number (LeetCode 17)
// Link: https://leetcode.com/problems/letter-combinations-of-a-phone-number/
// Idea: Each digit maps to 3-4 letters; DFS appends one letter per digit.
// Backtrack after exploring each letter. O(3^n * n).

import java.util.*;

public class LetterCombinationsOfPhoneNumber {

    private static final String[] MAP = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

    public static List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        if (digits.isEmpty()) return res;
        backtrack(digits, 0, new StringBuilder(), res);
        return res;
    }

    private static void backtrack(String digits, int idx, StringBuilder sb,
                                  List<String> res) {
        if (idx == digits.length()) {
            res.add(sb.toString());
            return;
        }
        for (char c : MAP[digits.charAt(idx) - '0'].toCharArray()) {
            sb.append(c);
            backtrack(digits, idx + 1, sb, res);
            sb.deleteCharAt(sb.length() - 1);
        }
    }

    public static void main(String[] args) {
        System.out.println(letterCombinations("23")); // [ad, ae, af, bd, be, bf, cd, ce, cf]
    }
}
