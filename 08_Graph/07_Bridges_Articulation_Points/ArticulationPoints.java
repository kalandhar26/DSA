// Problem: Articulation Points (Cut Vertices)
// Link: https://www.geeksforgeeks.org/articulation-points-or-cut-vertices-in-a-graph/
// Idea: Tarjan variant — u is an articulation point if (a) it's a root with
// >=2 DFS children, or (b) a non-root with some child v having low[v] >=
// disc[u] (subtree can't reach above u). O(V+E).

import java.util.*;

public class ArticulationPoints {

    private List<List<Integer>> adj;
    private int[] disc, low;
    private boolean[] isAP;
    private int time;

    public List<Integer> findArticulationPoints(int n, List<List<Integer>> edges) {
        adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (List<Integer> e : edges) {
            adj.get(e.get(0)).add(e.get(1));
            adj.get(e.get(1)).add(e.get(0));
        }
        disc = new int[n];
        low = new int[n];
        isAP = new boolean[n];
        time = 0;
        for (int i = 0; i < n; i++)
            if (disc[i] == 0) dfs(i, -1, true);
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < n; i++) if (isAP[i]) res.add(i);
        return res;
    }

    // isRoot flag: root is AP iff >=2 children (handled via child count)
    private int dfs(int u, int parent, boolean isRoot) {
        disc[u] = low[u] = ++time;
        int children = 0;
        for (int v : adj.get(u)) {
            if (v == parent) continue;
            if (disc[v] == 0) {
                children++;
                dfs(v, u, false);
                low[u] = Math.min(low[u], low[v]);
                if (!isRoot && low[v] >= disc[u]) isAP[u] = true;
            } else {
                low[u] = Math.min(low[u], disc[v]);
            }
        }
        if (isRoot && children > 1) isAP[u] = true;
        return children;
    }

    public static void main(String[] args) {
        ArticulationPoints a = new ArticulationPoints();
        // two triangles joined by bridge edge 1-4
        List<List<Integer>> edges = Arrays.asList(
            Arrays.asList(0,1), Arrays.asList(1,2), Arrays.asList(2,0),
            Arrays.asList(1,4),
            Arrays.asList(4,5), Arrays.asList(5,6), Arrays.asList(6,4)
        );
        System.out.println(a.findArticulationPoints(7, edges)); // [1, 4]
    }
}
