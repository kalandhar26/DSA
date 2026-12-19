// Problem: Is Graph Bipartite? (LeetCode 785)
// Link: https://leetcode.com/problems/is-graph-bipartite/
// Idea: 2-color the graph via BFS/DFS — adjacent nodes must have opposite
// colors. If we ever see a neighbor with the SAME color, not bipartite.
// O(V+E).

import java.util.*;

public class IsGraphBipartite {

    public static boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] color = new int[n]; // 0 = uncolored, 1/2 = two sides
        for (int i = 0; i < n; i++) {
            if (color[i] == 0) {
                if (!bfs(graph, i, color)) return false;
            }
        }
        return true;
    }

    private static boolean bfs(int[][] graph, int start, int[] color) {
        Queue<Integer> q = new ArrayDeque<>();
        color[start] = 1;
        q.offer(start);
        while (!q.isEmpty()) {
            int u = q.poll();
            for (int v : graph[u]) {
                if (color[v] == 0) {
                    color[v] = 3 - color[u]; // opposite color
                    q.offer(v);
                } else if (color[v] == color[u]) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[][] g1 = {{1,3},{0,2},{1,3},{0,2}};
        System.out.println(isBipartite(g1)); // true
        int[][] g2 = {{1,2,3},{0,2},{0,1,3},{0,2}};
        System.out.println(isBipartite(g2)); // false (triangle 0-1-2)
    }
}
