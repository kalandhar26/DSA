// Problem: Critical Connections in Network (Tarjan bridges — same as MST copy)
// Link: https://leetcode.com/problems/critical-connections-in-a-network/
// Idea: Tarjan's bridge-finding: disc/low arrays; edge (u,v) is a bridge
// iff low[v] > disc[u]. Kept here as the canonical Bridges-folder version.
// O(V+E).

import java.util.*;

public class CriticalConnectionsInNetwork {

    private List<List<Integer>> adj;
    private int[] disc, low, parentEdge;
    private int time;
    private List<List<Integer>> bridges;

    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (List<Integer> c : connections) {
            adj.get(c.get(0)).add(c.get(1));
            adj.get(c.get(1)).add(c.get(0));
        }
        disc = new int[n];
        low = new int[n];
        bridges = new ArrayList<>();
        time = 0;
        for (int i = 0; i < n; i++)
            if (disc[i] == 0) dfs(i, -1);
        return bridges;
    }

    private void dfs(int u, int pe) {
        disc[u] = low[u] = ++time;
        for (int v : adj.get(u)) {
            if (disc[v] == 0) {
                dfs(v, u);
                low[u] = Math.min(low[u], low[v]);
                if (low[v] > disc[u]) bridges.add(Arrays.asList(u, v));
            } else if (v != pe) {
                low[u] = Math.min(low[u], disc[v]);
            }
        }
    }

    public static void main(String[] args) {
        CriticalConnectionsInNetwork c = new CriticalConnectionsInNetwork();
        List<List<Integer>> conns = Arrays.asList(
            Arrays.asList(0,1), Arrays.asList(1,2), Arrays.asList(2,0), Arrays.asList(1,3)
        );
        System.out.println(c.criticalConnections(4, conns)); // [[1, 3]]
    }
}
