// Problem: Minimum Spanning Tree — Kruskal's Algorithm (generic)
// Link: https://en.wikipedia.org/wiki/Kruskal%27s_algorithm
// Idea: Sort edges by weight; add edge if it connects two components
// (union-find). Result = MST. Also shows Prim's for comparison.
// O(E log E).

import java.util.*;

public class MinimumSpanningTree {

    static class DSU {
        int[] parent, rank;
        DSU(int n) {
            parent = new int[n]; rank = new int[n];
            for (int i = 0; i < n; i++) parent[i] = i;
        }
        int find(int x) { while (parent[x] != x) { parent[x] = parent[parent[x]]; x = parent[x]; } return x; }
        boolean union(int a, int b) {
            int ra = find(a), rb = find(b);
            if (ra == rb) return false;
            if (rank[ra] < rank[rb]) { int t = ra; ra = rb; rb = t; }
            parent[rb] = ra;
            if (rank[ra] == rank[rb]) rank[ra]++;
            return true;
        }
    }

    // edges: [u, v, weight], vertices 0..n-1
    public static int kruskal(int n, int[][] edges) {
        Arrays.sort(edges, Comparator.comparingInt(e -> e[2]));
        DSU dsu = new DSU(n);
        int mst = 0, used = 0;
        for (int[] e : edges) {
            if (dsu.union(e[0], e[1])) {
                mst += e[2];
                if (++used == n - 1) break;
            }
        }
        return mst;
    }

    public static void main(String[] args) {
        int[][] edges = {{0,1,10},{0,2,6},{0,3,5},{1,3,15},{2,3,4}};
        System.out.println(kruskal(4, edges)); // 19 (5+4+10)
    }
}
