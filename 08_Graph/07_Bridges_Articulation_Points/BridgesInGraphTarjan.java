// Problem: Bridges in Graph (Tarjan's algorithm)
// Link: https://www.geeksforgeeks.org/bridge-in-graph/
// Idea: Tarjan DFS with disc[]/low[]. low[v] = earliest discovery reachable
// from subtree of v without using parent edge. Edge u-v is a bridge iff
// low[v] > disc[u]. O(V+E).

import java.util.*;

public class BridgesInGraphTarjan {

    private List<List<int[]>> adj; // [neighbor, edgeId]
    private int[] disc, low;
    private boolean[] isBridge;
    private int time, m;

    public List<int[]> findBridges(int n, int[][] edges) {
        adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        m = edges.length;
        for (int i = 0; i < m; i++) {
            adj.get(edges[i][0]).add(new int[]{edges[i][1], i});
            adj.get(edges[i][1]).add(new int[]{edges[i][0], i});
        }
        disc = new int[n];
        low = new int[n];
        isBridge = new boolean[m];
        time = 0;
        for (int i = 0; i < n; i++)
            if (disc[i] == 0) dfs(i, -1);
        List<int[]> res = new ArrayList<>();
        for (int i = 0; i < m; i++)
            if (isBridge[i]) res.add(edges[i]);
        return res;
    }

    private void dfs(int u, int pe) {
        disc[u] = low[u] = ++time;
        for (int[] e : adj.get(u)) {
            int v = e[0], eid = e[1];
            if (eid == pe) continue; // don't go back on same edge
            if (disc[v] == 0) {
                dfs(v, eid);
                low[u] = Math.min(low[u], low[v]);
                if (low[v] > disc[u]) isBridge[eid] = true;
            } else {
                low[u] = Math.min(low[u], disc[v]);
            }
        }
    }

    public static void main(String[] args) {
        BridgesInGraphTarjan b = new BridgesInGraphTarjan();
        int[][] edges = {{0,1},{1,2},{2,0},{1,3},{3,4},{4,5},{5,3}};
        List<int[]> bridges = b.findBridges(6, edges);
        for (int[] e : bridges) System.out.println(Arrays.toString(e)); // [1,3] [3,4]? verify
    }
}
