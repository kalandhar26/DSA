// Problem: Generate Parentheses (LeetCode 22)
// Link: https://leetcode.com/problems/generate-parentheses/
// Idea: Backtracking — at each step add '(' if open<max, or ')' if
// close<open (keeps string balanced). Stop at length 2n. O(Catalan).

import java.util.*;

public class GenerateParentheses {

    public static List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        backtrack(n, 0, 0, new StringBuilder(), res);
        return res;
    }

    private static void backtrack(int n, int open, int close,
                                  StringBuilder sb, List<String> res) {
        if (sb.length() == 2 * n) {
            res.add(sb.toString());
            return;
        }
        if (open < n) {
            sb.append('(');
            backtrack(n, open + 1, close, sb, res);
            sb.deleteCharAt(sb.length() - 1);
        }
        if (close < open) {
            sb.append(')');
            backtrack(n, open, close + 1, sb, res);
            sb.deleteCharAt(sb.length() - 1);
        }
    }

    public static void main(String[] args) {
        System.out.println(generateParenthesis(3));
        // [["((()))","(()())","(())()","()(())","()()()"]]
    }
}
