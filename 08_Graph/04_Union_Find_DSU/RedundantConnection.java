// Problem: Redundant Connection (LeetCode 684)
// Link: https://leetcode.com/problems/redundant-connection/
// Idea: Tree + one extra edge. Process edges in order with Union-Find —
// the FIRST edge whose endpoints are already connected is the redundant
// one (and the answer, since it's the last edge in input order).
// O(E a).

public class RedundantConnection {

    static class DSU {
        int[] parent;
        DSU(int n) {
            parent = new int[n + 1];
            for (int i = 0; i <= n; i++) parent[i] = i;
        }
        int find(int x) {
            while (parent[x] != x) {
                parent[x] = parent[parent[x]];
                x = parent[x];
            }
            return x;
        }
        boolean union(int a, int b) {
            int ra = find(a), rb = find(b);
            if (ra == rb) return false;
            parent[rb] = ra;
            return true;
        }
    }

    public static int[] findRedundantConnection(int[][] edges) {
        DSU dsu = new DSU(edges.length);
        for (int[] e : edges) {
            if (!dsu.union(e[0], e[1])) return e;
        }
        return new int[0];
    }

    public static void main(String[] args) {
        int[][] edges = {{1,2},{1,3},{2,3}};
        System.out.println(java.util.Arrays.toString(findRedundantConnection(edges))); // [2,3]
        int[][] e2 = {{1,2},{2,3},{3,4},{1,4},{1,5}};
        System.out.println(java.util.Arrays.toString(findRedundantConnection(e2))); // [1,4]
    }
}
