// Problem: Alien Dictionary (LeetCode 269)
// Link: https://leetcode.com/problems/alien-dictionary/
// Idea: Adjacent words give character-order constraints (first differing
// char of word[i] < word[i+1]). Build graph of char precedences, topo sort.
// Handle prefix rule (shorter word first). O(C + words*len).

import java.util.*;

public class AlienDictionary {

    public static String alienOrder(String[] words) {
        Map<Character, Set<Character>> graph = new HashMap<>();
        Map<Character, Integer> inDegree = new HashMap<>();
        for (String w : words)
            for (char c : w.toCharArray()) {
                graph.putIfAbsent(c, new HashSet<>());
                inDegree.putIfAbsent(c, 0);
            }
        for (int i = 0; i < words.length - 1; i++) {
            String a = words[i], b = words[i + 1];
            int j = 0;
            while (j < a.length() && j < b.length() && a.charAt(j) == b.charAt(j)) j++;
            if (j == a.length()) continue; // a is prefix of b, fine
            if (j == b.length()) return ""; // b is prefix of a -> invalid
            char u = a.charAt(j), v = b.charAt(j);
            if (graph.get(u).add(v)) inDegree.put(v, inDegree.get(v) + 1);
        }
        // Kahn's with lexicographic order for determinism
        PriorityQueue<Character> pq = new PriorityQueue<>();
        for (char c : inDegree.keySet())
            if (inDegree.get(c) == 0) pq.offer(c);
        StringBuilder res = new StringBuilder();
        while (!pq.isEmpty()) {
            char u = pq.poll();
            res.append(u);
            for (char v : graph.get(u)) {
                if (inDegree.merge(v, -1, Integer::sum) == 0) pq.offer(v);
            }
        }
        return res.length() == inDegree.size() ? res.toString() : "";
    }

    public static void main(String[] args) {
        System.out.println(alienOrder(new String[]{"wrt","wrf","er","ett","rftt"})); // "wertf"
        System.out.println(alienOrder(new String[]{"z","x"}));                     // "zx"
    }
}
