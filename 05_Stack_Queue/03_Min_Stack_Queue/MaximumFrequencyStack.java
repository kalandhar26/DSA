// Problem: Maximum Frequency Stack (LeetCode 895)
// Link: https://leetcode.com/problems/maximum-frequency-stack/
// Idea: Track frequency per value and a map freq -> stack of values with
// that freq. On push: freq[v]++, push v onto freq-stack. pop: take top of
// the highest non-empty freq stack. O(1) amortized.

import java.util.*;

public class MaximumFrequencyStack {

    static class FreqStack {
        private final Map<Integer, Integer> freq = new HashMap<>();
        private final Map<Integer, Deque<Integer>> freqStack = new HashMap<>();
        private int maxFreq = 0;

        void push(int val) {
            int f = freq.getOrDefault(val, 0) + 1;
            freq.put(val, f);
            freqStack.computeIfAbsent(f, k -> new ArrayDeque<>()).push(val);
            maxFreq = Math.max(maxFreq, f);
        }

        int pop() {
            Deque<Integer> top = freqStack.get(maxFreq);
            int val = top.pop();
            freq.put(val, freq.get(val) - 1);
            if (top.isEmpty()) maxFreq--;
            return val;
        }
    }

    public static void main(String[] args) {
        FreqStack fs = new FreqStack();
        fs.push(5); fs.push(7); fs.push(5); fs.push(7); fs.push(4); fs.push(5);
        System.out.println(fs.pop()); // 5 (freq 3)
        System.out.println(fs.pop()); // 7 or 5 (freq 2)
        System.out.println(fs.pop());
        System.out.println(fs.pop());
        System.out.println(fs.pop());
        System.out.println(fs.pop());
    }
}
