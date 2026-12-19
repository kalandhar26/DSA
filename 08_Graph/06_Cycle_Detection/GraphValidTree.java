// Problem: Graph Valid Tree (GFG)
// Link: https://www.geeksforgeeks.org/check-if-a-given-graph-is-tree-or-not/
// Idea: A graph is a tree iff it's connected AND has exactly n-1 edges AND
// acyclic. Check: edge count == n-1, then DSU/BFS connectivity.
// O(V+E).

import java.util.*;

public class GraphValidTree {

    public static boolean isTree(int n, int[][] edges) {
        if (edges.length != n - 1) return false;
        // DSU connectivity + cycle check in one pass
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        for (int[] e : edges) {
            int ra = find(parent, e[0]), rb = find(parent, e[1]);
            if (ra == rb) return false; // cycle
            parent[rb] = ra;
        }
        // all connected? (n-1 edges + no cycle => connected automatically)
        return true;
    }

    private static int find(int[] p, int x) {
        while (p[x] != x) { p[x] = p[p[x]]; x = p[x]; }
        return x;
    }

    public static void main(String[] args) {
        System.out.println(isTree(5, new int[][]{{0,1},{0,2},{0,3},{0,4}})); // true (star)
        System.out.println(isTree(4, new int[][]{{0,1},{1,2},{2,3},{3,0}})); // false (cycle)
        System.out.println(isTree(4, new int[][]{{0,1},{1,2}}));             // false (too few edges)
    }
}
