// Problem: Number of Provinces (LeetCode 547)
// Link: https://leetcode.com/problems/number-of-provinces/
// Idea: Cities connected directly or transitively = connected components.
// Union-Find: union all connected pairs, count distinct roots. O(n^2 a).

public class NumberOfProvinces {

    static class DSU {
        int[] parent, rank;
        DSU(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) parent[i] = i;
        }
        int find(int x) {
            while (parent[x] != x) {
                parent[x] = parent[parent[x]]; // path halving
                x = parent[x];
            }
            return x;
        }
        void union(int a, int b) {
            int ra = find(a), rb = find(b);
            if (ra == rb) return;
            if (rank[ra] < rank[rb]) { int t = ra; ra = rb; rb = t; }
            parent[rb] = ra;
            if (rank[ra] == rank[rb]) rank[ra]++;
        }
    }

    public static int findCircle(int[][] isConnected) {
        int n = isConnected.length;
        DSU dsu = new DSU(n);
        for (int i = 0; i < n; i++)
            for (int j = i + 1; j < n; j++)
                if (isConnected[i][j] == 1) dsu.union(i, j);
        int provinces = 0;
        for (int i = 0; i < n; i++)
            if (dsu.find(i) == i) provinces++;
        return provinces;
    }

    public static void main(String[] args) {
        int[][] m = {{1,1,0},{1,1,0},{0,0,1}};
        System.out.println(findCircle(m)); // 2
    }
}
