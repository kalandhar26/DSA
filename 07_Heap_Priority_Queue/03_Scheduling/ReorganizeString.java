// Problem: Reorganize String (LeetCode 767)
// Link: https://leetcode.com/problems/reorganize-string/
// Idea: If the most frequent char count > (n+1)/2, impossible. Otherwise
// greedily place the most frequent char, then fill gaps with the next most
// frequent. Two heaps (current + waiting) or a single max-heap with cooldown.
// O(n log n).

import java.util.*;

public class ReorganizeString {

    static class Item {
        char ch;
        int freq;
        Item(char c, int f) { ch = c; freq = f; }
    }

    public static String reorganizeString(String s) {
        int n = s.length();
        Map<Character, Integer> count = new HashMap<>();
        for (char c : s.toCharArray()) count.merge(c, 1, Integer::sum);

        PriorityQueue<Item> heap = new PriorityQueue<>((a, b) -> b.freq - a.freq);
        for (Map.Entry<Character, Integer> e : count.entrySet())
            heap.offer(new Item(e.getKey(), e.getValue()));

        StringBuilder res = new StringBuilder();
        Item waiting = null; // most recent char in cooldown
        for (int i = 0; i < n; i++) {
            if (waiting != null && waiting.freq > 0) heap.offer(waiting);
            if (heap.isEmpty()) return ""; // impossible
            Item cur = heap.poll();
            res.append(cur.ch);
            cur.freq--;
            waiting = cur;
        }
        return res.toString();
    }

    public static void main(String[] args) {
        System.out.println(reorganizeString("aab"));   // aba
        System.out.println(reorganizeString("aaab"));  // "" (impossible)
        System.out.println(reorganizeString("aabbcc")); // e.g. abcabc variants
    }
}
