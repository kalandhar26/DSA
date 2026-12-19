// Problem: Remove Invalid Parentheses (LeetCode 301)
// Link: https://leetcode.com/problems/remove-invalid-parentheses/
// Idea: Try removing 0,1,2... invalid parens (BFS by removal count). For
// each candidate removal set, check validity AND that it's a real removal
// (not just ignored chars). Stop at first level producing valid strings.
// O(n * 3^n) worst.

import java.util.*;

public class RemoveInvalidParentheses {

    public static List<String> removeInvalidParentheses(String s) {
        List<String> res = new ArrayList<>();
        if (s.isEmpty()) return res;
        Queue<String> q = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        q.offer(s);
        visited.add(s);
        boolean foundLevel = false;
        while (!q.isEmpty() && !foundLevel) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                String cur = q.poll();
                if (isValid(cur)) {
                    res.add(cur);
                    foundLevel = true; // only same removal-count level
                } else {
                    // try removing each paren
                    for (int j = 0; j < cur.length(); j++) {
                        char ch = cur.charAt(j);
                        if (ch == '(' || ch == ')') {
                            String next = cur.substring(0, j) + cur.substring(j + 1);
                            if (visited.add(next)) q.offer(next);
                        }
                    }
                }
            }
        }
        return res;
    }

    private static boolean isValid(String s) {
        int balance = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') balance++;
            else if (c == ')') {
                balance--;
                if (balance < 0) return false;
            }
        }
        return balance == 0;
    }

    public static void main(String[] args) {
        System.out.println(removeInvalidParentheses("()())()")); // ["(())()"]
        System.out.println(removeInvalidParentheses("(a)())()")); // ["(a())()","(a)()()"]
    }
}
