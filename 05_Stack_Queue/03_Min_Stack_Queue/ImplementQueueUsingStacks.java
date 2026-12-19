// Problem: Implement Queue using Stacks (LeetCode 232)
// Link: https://leetcode.com/problems/implement-queue-using-stacks/
// Idea: Two stacks — inStack for pushes, outStack for pops. When outStack
// empties, pour inStack into it (reversing order = FIFO). Amortized O(1).

import java.util.*;

public class ImplementQueueUsingStacks {

    static class MyQueue {
        private final Deque<Integer> in = new ArrayDeque<>();
        private final Deque<Integer> out = new ArrayDeque<>();

        void push(int x) { in.push(x); }

        int pop() {
            shift();
            return out.pop();
        }

        int peek() {
            shift();
            return out.peek();
        }

        boolean empty() { return in.isEmpty() && out.isEmpty(); }

        private void shift() {
            if (out.isEmpty()) {
                while (!in.isEmpty()) out.push(in.pop());
            }
        }
    }

    public static void main(String[] args) {
        MyQueue q = new MyQueue();
        q.push(1); q.push(2); q.push(3);
        System.out.println(q.peek()); // 1
        System.out.println(q.pop());  // 1
        System.out.println(q.pop());  // 2
        System.out.println(q.empty()); // false
    }
}
