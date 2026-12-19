// Problem: Min Stack (LeetCode 155)
// Link: https://leetcode.com/problems/min-stack/
// Idea: Two stacks — values and mins. On push, record min(current, newVal).
// peek/pop O(1). O(1) per op.

import java.util.*;

public class MinStack {

    static class MinStackDS {
        private final Deque<Integer> stack = new ArrayDeque<>();
        private final Deque<Integer> mins = new ArrayDeque<>();

        void push(int val) {
            stack.push(val);
            mins.push(mins.isEmpty() ? val : Math.min(val, mins.peek()));
        }

        void pop() {
            stack.pop();
            mins.pop();
        }

        int top() { return stack.peek(); }
        int getMin() { return mins.peek(); }
    }

    public static void main(String[] args) {
        MinStackDS s = new MinStackDS();
        s.push(-2); s.push(0); s.push(-3);
        System.out.println(s.getMin()); // -3
        s.pop();
        System.out.println(s.top());    // 0
        System.out.println(s.getMin()); // -2
    }
}
