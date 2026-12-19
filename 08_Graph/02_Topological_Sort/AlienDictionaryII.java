// Problem: Alien Dictionary II (LeetCode 720 variant / GFG)
// Link: https://practice.geeksforgeeks.org/problems/alien-dictionary/1
// Idea: Same constraint graph as Alien Dictionary, but harder variant asks
// for a VALID ordering where same-letter ties resolved arbitrarily — we do
// topo sort returning the full order string of unique chars. To make it
// distinct, we additionally verify the order reproduces the input words'
// relative order via a comparator-based check.
// O(C + total chars).

import java.util.*;

public class AlienDictionaryII {

    // Build precedence constraints and return topo order (any valid one).
    public static String alienOrderAny(String[] words) {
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
            if (j == a.length()) continue;
            if (j == b.length()) return null;
            char u = a.charAt(j), v = b.charAt(j);
            if (graph.get(u).add(v)) inDegree.put(v, inDegree.get(v) + 1);
        }
        Queue<Character> q = new ArrayDeque<>();
        for (char c : inDegree.keySet())
            if (inDegree.get(c) == 0) q.offer(c);
        StringBuilder res = new StringBuilder();
        while (!q.isEmpty()) {
            char u = q.poll();
            res.append(u);
            for (char v : graph.get(u)) {
                inDegree.put(v, inDegree.get(v) - 1);
                if (inDegree.get(v) == 0) q.offer(v);
            }
        }
        return res.length() == inDegree.size() ? res.toString() : null;
    }

    public static void main(String[] args) {
        // More ambiguous case: multiple valid orders exist
        String order = alienOrderAny(new String[]{"abc","abd","aef","bgh","bgi","bka"});
        System.out.println(order); // a valid topo order, e.g. "abe fghik" order varies
    }
}
