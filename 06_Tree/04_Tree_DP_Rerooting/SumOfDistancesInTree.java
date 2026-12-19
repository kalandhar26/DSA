// Problem: Sum of Distances in Tree (LeetCode 834)
// Link: https://leetcode.com/problems/sum-of-distances-in-tree/
// Idea: Rerooting DP. Root tree at 0: compute subtree sizes and dist[0] =
// sum of depths. For child c of u: dist[c] = dist[u] + n - 2*size[c]
// (nodes closer to c than u flip sides). O(n).

import java.util.*;

public class SumOfDistancesInTree {

    private List<List<Integer>> adj;
    private int[] size, dist;
    private int n;

    public int[] sumOfDistancesInTree(int n, int[][] edges) {
        this.n = n;
        adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        size = new int[n];
        dist = new int[n];
        // build rooted tree parent[] via BFS from 0
        int[] parent = new int[n];
        Arrays.fill(parent, -2);
        parent[0] = -1;
        Queue<Integer> q = new ArrayDeque<>();
        q.offer(0);
        List<Integer> order = new ArrayList<>();
        while (!q.isEmpty()) {
            int u = q.poll();
            order.add(u);
            for (int v : adj.get(u)) {
                if (parent[v] == -2) {
                    parent[v] = u;
                    q.offer(v);
                }
            }
        }
        // subtree sizes (process reverse BFS order)
        for (int i = order.size() - 1; i >= 0; i--) {
            int u = order.get(i);
            size[u] = 1;
            for (int v : adj.get(u)) {
                if (parent[v] == u) size[u] += size[v];
            }
        }
        // dist[0] = sum of depths
        int[] depth = new int[n];
        for (int u : order) {
            for (int v : adj.get(u)) {
                if (parent[v] == u) depth[v] = depth[u] + 1;
            }
        }
        for (int d : depth) dist[0] += d;
        // reroot
        for (int u : order) {
            for (int v : adj.get(u)) {
                if (parent[v] == u) {
                    dist[v] = dist[u] + n - 2 * size[v];
                }
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        SumOfDistancesInTree s = new SumOfDistancesInTree();
        int[][] edges = {{0,1},{0,2},{2,3},{2,4}};
        System.out.println(Arrays.toString(s.sumOfDistancesInTree(5, edges)));
        // [6, 9, 5, 8, 8]
    }
}
