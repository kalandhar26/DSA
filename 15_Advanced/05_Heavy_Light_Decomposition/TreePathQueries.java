// Problem: Tree Path Queries (subtree aggregate via Euler tour + Fenwick)
// Link: https://www.geeksforgeeks.org/construct-binary-tree-preorder-traversal/
// Idea (related to HLD folder): subtree of u = contiguous range in Euler
// tour [tin[u], tout[u]). Range add on subtree + point query, or subtree sum
// query, both O(log n) with Fenwick/lazy segtree. Demo: subtree sums.

import java.util.*;

public class TreePathQueries {

    static int n, timer;
    static List<List<Integer>> adj;
    static int[] tin, tout, val, euler;

    private static void dfs(int u, int p) {
        tin[u] = timer;
        euler[timer++] = u;
        for (int v : adj.get(u)) if (v != p) dfs(v, u);
        tout[u] = timer - 1; // inclusive
    }

    // subtree sum query: sum val over subtree of u
    public static int subtreeSum(int u) {
        int sum = 0;
        for (int i = tin[u]; i <= tout[u]; i++) sum += val[euler[i]];
        return sum;
    }

    // With Fenwick for dynamic updates:
    static class Fenwick {
        int[] bit;
        Fenwick(int[] a) {
            bit = new int[a.length + 1];
            for (int i = 0; i < a.length; i++) add(i, a[i]);
        }
        void add(int i, int d) { for (i++; i < bit.length; i += i & -i) bit[i] += d; }
        int sum(int i) { int s = 0; for (i++; i > 0; i -= i & -i) s += bit[i]; return s; }
        int rangeSum(int l, int r) { return sum(r) - (l > 0 ? sum(l - 1) : 0); }
    }

    public static void main(String[] args) {
        // Tree: 0-1, 0-2, 1-3, 1-4, 2-5 ; values 1..6
        n = 6;
        adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        int[][] edges = {{0,1},{0,2},{1,3},{1,4},{2,5}};
        for (int[] e : edges) { adj.get(e[0]).add(e[1]); adj.get(e[1]).add(e[0]); }
        val = new int[]{1,2,3,4,5,6};
        tin = new int[n]; tout = new int[n]; euler = new int[n]; timer = 0;
        dfs(0, -1);

        // subtree of 1 = {1,3,4} sum=2+4+5=11; subtree of 0 = all =21
        System.out.println("Subtree sum of 1: " + subtreeSum(1)); // 11
        System.out.println("Subtree sum of 0: " + subtreeSum(0)); // 21
        System.out.println("Subtree sum of 2: " + subtreeSum(2)); // 9 (3+6)
    }
}
