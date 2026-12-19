// Problem: Strongly Connected Components (Kosaraju's Algorithm)
// Link: https://www.geeksforgeeks.org/strongly-connected-components/
// Idea: (1) DFS on graph, push nodes to stack by finish time;
// (2) DFS on TRANSPOSED graph in stack order — each tree is an SCC.
// O(V+E).

import java.util.*;

public class StronglyConnectedComponentsKosaraju {

    private List<List<Integer>> adj, radj;
    private boolean[] visited;
    private Deque<Integer> stack;

    public List<List<Integer>> scc(int n, List<List<Integer>> edges) {
        adj = new ArrayList<>();
        radj = new ArrayList<>();
        for (int i = 0; i < n; i++) { adj.add(new ArrayList<>()); radj.add(new ArrayList<>()); }
        for (List<Integer> e : edges) {
            adj.get(e.get(0)).add(e.get(1));
            radj.get(e.get(1)).add(e.get(0));
        }
        // pass 1: order by finish time
        visited = new boolean[n];
        stack = new ArrayDeque<>();
        for (int i = 0; i < n; i++)
            if (!visited[i]) dfs1(i);
        // pass 2: pop order, DFS on transpose
        visited = new boolean[n];
        List<List<Integer>> sccs = new ArrayList<>();
        while (!stack.isEmpty()) {
            int u = stack.pop();
            if (!visited[u]) {
                List<Integer> comp = new ArrayList<>();
                dfs2(u, comp);
                sccs.add(comp);
            }
        }
        return sccs;
    }

    private void dfs1(int u) {
        visited[u] = true;
        for (int v : adj.get(u))
            if (!visited[v]) dfs1(v);
        stack.push(u);
    }

    private void dfs2(int u, List<Integer> comp) {
        visited[u] = true;
        comp.add(u);
        for (int v : radj.get(u))
            if (!visited[v]) dfs2(v, comp);
    }

    public static void main(String[] args) {
        StronglyConnectedComponentsKosaraju k = new StronglyConnectedComponentsKosaraju();
        // 0->1->2->0 cycle, 2->3->4->2 cycle, 4->5 (5 alone)
        List<List<Integer>> edges = Arrays.asList(
            Arrays.asList(0,1), Arrays.asList(1,2), Arrays.asList(2,0),
            Arrays.asList(2,3), Arrays.asList(3,4), Arrays.asList(4,2),
            Arrays.asList(4,5)
        );
        System.out.println(k.scc(6, edges)); // [[5],[4,3,2],[1,0]] order varies
    }
}
