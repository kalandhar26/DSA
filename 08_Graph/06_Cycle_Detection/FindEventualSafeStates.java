// Problem: Find Eventual Safe States (LeetCode 802)
// Link: https://leetcode.com/problems/find-eventual-safe-states/
// Idea: A node is "safe" if all paths from it end in a terminal node (out-
// degree 0) — i.e., it can't reach a cycle. Reverse the graph and peel
// nodes with out-degree 0 iteratively (like leaf stripping on DAG).
// Remaining nodes are unsafe. O(V+E).

import java.util.*;

public class FindEventualSafeStates {

    public static List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        // build reverse graph + out-degree
        List<List<Integer>> radj = new ArrayList<>();
        int[] outDeg = new int[n];
        for (int i = 0; i < n; i++) radj.add(new ArrayList<>());
        for (int u = 0; u < n; u++) {
            for (int v : graph[u]) {
                radj.get(v).add(u);
                outDeg[u]++;
            }
        }
        // queue of safe nodes (out-degree 0 initially)
        Queue<Integer> q = new ArrayDeque<>();
        boolean[] safe = new boolean[n];
        for (int i = 0; i < n; i++)
            if (outDeg[i] == 0) { q.offer(i); safe[i] = true; }
        while (!q.isEmpty()) {
            int node = q.poll();
            for (int prev : radj.get(node)) {
                if (!safe[prev] && --outDeg[prev] == 0) {
                    safe[prev] = true;
                    q.offer(prev);
                }
            }
        }
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < n; i++) if (safe[i]) res.add(i);
        return res;
    }

    public static void main(String[] args) {
        // nodes 0..9; terminals 5-9 safe; node1 has self-loop -> unsafe
        int[][] g = {
            {1,2,3,4},{1,2},{6,7},{9},{9},{},{},{},{},{}
        };
        System.out.println(eventualSafeNodes(g)); // [2, 3, 4, 5, 6, 7, 8, 9]
    }
}
