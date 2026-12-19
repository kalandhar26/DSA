// Problem: Implement Stack using Queues (LeetCode 225)
// Link: https://leetcode.com/problems/implement-stack-using-queues/
// Idea: One queue; push appends then rotates the whole queue so the newest
// element is at the front. pop/peek/top are then O(1). O(n) push.

import java.util.*;

public class ImplementStackUsingQueues {

    static class MyStack {
        private final Queue<Integer> q = new ArrayDeque<>();

        void push(int x) {
            q.offer(x);
            for (int i = 0; i < q.size() - 1; i++) {
                q.offer(q.poll());
            }
        }

        int pop() { return q.poll(); }
        int top() { return q.peek(); }
        boolean empty() { return q.isEmpty(); }
    }

    public static void main(String[] args) {
        MyStack s = new MyStack();
        s.push(1); s.push(2); s.push(3);
        System.out.println(s.top());  // 3
        System.out.println(s.pop());  // 3
        System.out.println(s.pop());  // 2
        System.out.println(s.empty()); // false
    }
}
