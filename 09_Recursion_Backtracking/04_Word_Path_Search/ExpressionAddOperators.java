// Problem: Expression Add Operators (LeetCode 282)
// Link: https://leetcode.com/problems/expression-add-operators/
// Idea: Backtracking over the digit string — at each position try +,-,*;
// evaluate incrementally (handle * precedence by tracking last operand).
// Prune by length bounds. O(4^(n-1)).

import java.util.*;

public class ExpressionAddOperators {

    public static List<String> addOperators(String num, int target) {
        List<String> res = new ArrayList<>();
        backtrack(num, target, 0, new StringBuilder(), 0, 0, res);
        return res;
    }

    // idx: current position; eval: current value; last: last operand (for *)
    private static void backtrack(String num, int target, int idx,
                                  StringBuilder path, int eval, int last,
                                  List<String> res) {
        if (idx == num.length()) {
            if (eval == target) res.add(path.toString());
            return;
        }
        // try every split point for the next number
        for (int i = idx; i < num.length(); i++) {
            String part = num.substring(idx, i + 1);
            // avoid leading zeros like "05" (but "0" itself ok)
            if (part.length() > 1 && part.charAt(0) == '0') break;
            int val = Integer.parseInt(part);
            int len = path.length();
            if (len == 0) {
                path.append(part);
                backtrack(num, target, i + 1, path, val, val, res);
            } else {
                path.append('+').append(part);
                backtrack(num, target, i + 1, path, eval + val, val, res);
                path.setLength(len);
                path.append('-').append(part);
                backtrack(num, target, i + 1, path, eval - val, -val, res);
                path.setLength(len);
                path.append('*').append(part);
                backtrack(num, target, i + 1, path, eval - last + last * val, last * val, res);
                path.setLength(len);
            }
        }
    }

    public static void main(String[] args) {
        System.out.println(addOperators("123", 6)); // [1+2+3]
        System.out.println(addOperators("00", 0)); // [0+0, 0*0]
    }
}
