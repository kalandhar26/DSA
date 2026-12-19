// Problem: Evaluate Reverse Polish Notation (LeetCode 150)
// Link: https://leetcode.com/problems/evaluate-reverse-polish-notation/
// Idea: Stack — numbers push; operators pop two operands, apply, push result.
// Division truncates toward zero (Java's / already does for ints). O(n).

import java.util.*;

public class EvaluateReversePolishNotation {

    public static int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (String t : tokens) {
            if (t.equals("+")) {
                int b = stack.pop(), a = stack.pop();
                stack.push(a + b);
            } else if (t.equals("-")) {
                int b = stack.pop(), a = stack.pop();
                stack.push(a - b);
            } else if (t.equals("*")) {
                int b = stack.pop(), a = stack.pop();
                stack.push(a * b);
            } else if (t.equals("/")) {
                int b = stack.pop(), a = stack.pop();
                stack.push(a / b);
            } else {
                stack.push(Integer.parseInt(t));
            }
        }
        return stack.pop();
    }

    public static void main(String[] args) {
        System.out.println(evalRPN(new String[]{"2","1","+","3","*"})); // 9
        System.out.println(evalRPN(new String[]{"4","13","5","/","+"})); // 6
        System.out.println(evalRPN(new String[]{"10","6","9","3","-","11","*","/","*","17","+","5","+"})); // 22
    }
}
