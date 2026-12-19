// Problem: Minimum Remove To Make Valid Parentheses (LeetCode 1249)
// Link: https://leetcode.com/problems/minimum-remove-to-make-valid-parentheses/
// Idea: Two passes. Pass 1: remove unmatched ')' (when count of '(' is 0).
// Pass 2 (right-to-left): remove unmatched '(' exceeding ')'. O(n).

public class MinimumRemoveToMakeValidParentheses {

    public static String minRemoveToValid(String s) {
        // pass 1: drop ')' with no matching '('
        StringBuilder sb = new StringBuilder();
        int open = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') {
                open++;
                sb.append(c);
            } else if (c == ')') {
                if (open > 0) {
                    open--;
                    sb.append(c);
                } // else skip this ')'
            } else {
                sb.append(c);
            }
        }
        // pass 2: drop excess '(' from the right
        StringBuilder res = new StringBuilder();
        int balance = 0;
        for (int i = sb.length() - 1; i >= 0; i--) {
            char c = sb.charAt(i);
            if (c == ')') {
                balance++;
                res.append(c);
            } else if (c == '(') {
                if (balance > 0) {
                    balance--;
                    res.append(c);
                } // else skip
            } else {
                res.append(c);
            }
        }
        return res.reverse().toString();
    }

    public static void main(String[] args) {
        System.out.println(minRemoveToValid("())())"));   // ()()
        System.out.println(minRemoveToValid("((())"));    // "(())"
        System.out.println(minRemoveToValid("))("));      // ""
    }
}
