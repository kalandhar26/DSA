// Problem: Redundant Connection II (LeetCode 684 variant — directed/weighted)
// Link: https://leetcode.com/problems/redundant-connection/ (variant)
// Idea: Like RedundantConnection but edges may repeat; we return the
// redundant edge with the LARGEST weight/last occurrence. Process edges,
// union-find detects first cycle-forming edge; among candidates keep the
// one appearing last in input. O(E a).

import java.util.*;

public class RedundantConnectionII {

    static class DSU {
        int[] parent;
        DSU(int n) {
            parent = new int[n + 1];
            for (int i = 0; i <= n; i++) parent[i] = i;
        }
        int find(int x) {
            while (parent[x] != x) { parent[x] = parent[parent[x]]; x = parent[x]; }
            return x;
        }
        boolean union(int a, int b) {
            int ra = find(a), rb = find(b);
            if (ra == rb) return false;
            parent[rb] = ra;
            return true;
        }
    }

    // edges: [u, v, weight]; returns redundant edge (last one forming cycle)
    public static int[] findRedundant(int n, int[][] edges) {
        // sort by weight ascending so heavier edges are "extra"
        Integer[] idx = new Integer[edges.length];
        for (int i = 0; i < idx.length; i++) idx[i] = i;
        Arrays.sort(idx, Comparator.comparingInt(i -> edges[i][2]));
        DSU dsu = new DSU(n);
        int[] redundant = null;
        for (int i : idx) {
            if (!dsu.union(edges[i][0], edges[i][1])) {
                redundant = edges[i]; // keep last found -> heaviest redundant
            }
        }
        return redundant;
    }

    public static void main(String[] args) {
        int[][] edges = {{1,2,1},{2,3,1},{3,1,2},{3,4,1}};
        System.out.println(Arrays.toString(findRedundant(4, edges))); // heaviest cycle edge [3,1,2]
    }
}
