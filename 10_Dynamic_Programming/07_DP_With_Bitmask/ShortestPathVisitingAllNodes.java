// Problem: Shortest Path Visiting All Nodes (LeetCode 847)
// Link: https://leetcode.com/problems/shortest-path-visiting-all-nodes/
// Idea: Held-Karp BFS/DP on (mask, node) states — unweighted graph, BFS over
// bitmask states. dp[mask][u] = min steps to visit mask ending at u.
// O(2^n * n^2).

import java.util.*;

public class ShortestPathVisitingAllNodes {

    public static int shortestPathLength(int[][] graph) {
        int n = graph.length;
        int full = (1 << n) - 1;
        // dp[mask][u] = min steps; use BFS layers over states
        int[][] dp = new int[1 << n][n];
        for (int[] row : dp) Arrays.fill(row, Integer.MAX_VALUE);
        Queue<int[]> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            dp[1 << i][i] = 0;
            q.offer(new int[]{1 << i, i});
        }
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int mask = cur[0], u = cur[1];
            if (mask == full) return dp[mask][u];
            for (int v : graph[u]) {
                int nmask = mask | (1 << v);
                if (dp[nmask][v] > dp[mask][u] + 1) {
                    dp[nmask][v] = dp[mask][u] + 1;
                    q.offer(new int[]{nmask, v});
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[][] g = {{1,2,3},{0},{0,3},{0,2}};
        System.out.println(shortestPathLength(g)); // 4
    }
}
