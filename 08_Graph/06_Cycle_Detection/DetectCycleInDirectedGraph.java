// Problem: Detect Cycle in Directed Graph
// Link: https://www.geeksforgeeks.org/detect-cycle-in-a-graph/
// Idea: Same 3-color DFS on directed graph — a GRAY neighbor means cycle.
// O(V+E).

import java.util.*;

public class DetectCycleInDirectedGraph {

    private List<List<Integer>> adj;
    private int[] state; // 0 unvisited, 1 in-stack, 2 done

    public boolean hasCycle(int n, List<List<Integer>> edges) {
        adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (List<Integer> e : edges) adj.get(e.get(0)).add(e.get(1));
        state = new int[n];
        for (int i = 0; i < n; i++)
            if (state[i] == 0 && dfs(i)) return true;
        return false;
    }

    private boolean dfs(int u) {
        state[u] = 1;
        for (int v : adj.get(u)) {
            if (state[v] == 1) return true;
            if (state[v] == 0 && dfs(v)) return true;
        }
        state[u] = 2;
        return false;
    }

    public static void main(String[] args) {
        DetectCycleInDirectedGraph d = new DetectCycleInDirectedGraph();
        List<List<Integer>> e1 = Arrays.asList(
            Arrays.asList(0,1), Arrays.asList(1,2), Arrays.asList(2,0)
        );
        System.out.println(d.hasCycle(3, e1)); // true
        List<List<Integer>> e2 = Arrays.asList(
            Arrays.asList(0,1), Arrays.asList(1,2), Arrays.asList(0,2)
        );
        System.out.println(d.hasCycle(3, e2)); // false (DAG)
    }
}
