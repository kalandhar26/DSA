// Problem: Possible Bipartition? (LeetCode 886)
// Link: https://leetcode.com/problems/possible-bipartition/
// Idea: Same 2-coloring as IsGraphBipartite but dislikes are given as edges
// [a,b] meaning a and b must be OPPOSITE — identical check.
// O(V+E).

import java.util.*;

public class PossibleBipartition {

    public static boolean possibleBipartition(int n, List<int[]> dislikes) {
        // LC886 people are numbered 1..n — use n+1 sized arrays
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) adj.add(new ArrayList<>());
        for (int[] d : dislikes) {
            adj.get(d[0]).add(d[1]);
            adj.get(d[1]).add(d[0]);
        }
        int[] color = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            if (color[i] == 0) {
                if (!bfs(adj, i, color)) return false;
            }
        }
        return true;
    }

    private static boolean bfs(List<List<Integer>> adj, int start, int[] color) {
        Queue<Integer> q = new ArrayDeque<>();
        color[start] = 1;
        q.offer(start);
        while (!q.isEmpty()) {
            int u = q.poll();
            for (int v : adj.get(u)) {
                if (color[v] == 0) {
                    color[v] = 3 - color[u];
                    q.offer(v);
                } else if (color[v] == color[u]) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        List<int[]> d1 = Arrays.asList(new int[]{1,2}, new int[]{1,3}, new int[]{2,4});
        System.out.println(possibleBipartition(4, d1)); // true
        List<int[]> d2 = Arrays.asList(new int[]{1,2}, new int[]{2,3}, new int[]{1,3});
        System.out.println(possibleBipartition(3, d2)); // false
    }
}
