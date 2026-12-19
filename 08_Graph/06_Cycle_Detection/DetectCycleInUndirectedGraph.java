// Problem: Detect Cycle in Undirected Graph
// Link: https://www.geeksforgeeks.org/detect-cycle-undirected-graph/
// Idea: DFS with colors: WHITE=unvisited, GRAY=in current path, BLACK=done.
// A GRAY neighbor (other than parent) means a back edge = cycle.
// O(V+E).

import java.util.*;

public class DetectCycleInUndirectedGraph {

    private List<List<Integer>> adj;
    private int[] color; // 0 white, 1 gray, 2 black

    public boolean hasCycle(int n, List<List<Integer>> edges) {
        adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (List<Integer> e : edges) {
            adj.get(e.get(0)).add(e.get(1));
            adj.get(e.get(1)).add(e.get(0));
        }
        color = new int[n];
        for (int i = 0; i < n; i++)
            if (color[i] == 0 && dfs(i, -1)) return true;
        return false;
    }

    private boolean dfs(int u, int parent) {
        color[u] = 1; // gray
        for (int v : adj.get(u)) {
            if (v == parent) continue;
            if (color[v] == 1) return true;  // back edge
            if (color[v] == 0 && dfs(v, u)) return true;
        }
        color[u] = 2; // black
        return false;
    }

    public static void main(String[] args) {
        DetectCycleInUndirectedGraph d = new DetectCycleInUndirectedGraph();
        List<List<Integer>> e1 = Arrays.asList(
            Arrays.asList(0,1), Arrays.asList(1,2), Arrays.asList(2,0)
        );
        System.out.println(d.hasCycle(3, e1)); // true
        List<List<Integer>> e2 = Arrays.asList(
            Arrays.asList(0,1), Arrays.asList(1,2)
        );
        System.out.println(d.hasCycle(3, e2)); // false
    }
}
