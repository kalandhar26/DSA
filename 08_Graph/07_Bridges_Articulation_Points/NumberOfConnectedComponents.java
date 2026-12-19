// Problem: Number of Connected Components (GFG — undirected graph)
// Link: https://www.geeksforgeeks.org/connected-components-in-an-undirected-graph/
// Idea: Count connected components via DFS/BFS or DSU. Simple DFS marking
// visited; each unvisited node starts a new component. O(V+E).

import java.util.*;

public class NumberOfConnectedComponents {

    public static int countComponents(int n, List<List<Integer>> edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (List<Integer> e : edges) {
            adj.get(e.get(0)).add(e.get(1));
            adj.get(e.get(1)).add(e.get(0));
        }
        boolean[] visited = new boolean[n];
        int components = 0;
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                components++;
                dfs(adj, i, visited);
            }
        }
        return components;
    }

    private static void dfs(List<List<Integer>> adj, int u, boolean[] visited) {
        visited[u] = true;
        for (int v : adj.get(u))
            if (!visited[v]) dfs(adj, v, visited);
    }

    public static void main(String[] args) {
        List<List<Integer>> e = Arrays.asList(
            Arrays.asList(0,1), Arrays.asList(1,2), Arrays.asList(3,4)
        );
        System.out.println(countComponents(5, e)); // 2
    }
}
