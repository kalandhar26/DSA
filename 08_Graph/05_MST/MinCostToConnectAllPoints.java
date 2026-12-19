// Problem: Min Cost to Connect All Points (LeetCode 1584)
// Link: https://leetcode.com/problems/min-cost-to-connect-all-points/
// Idea: Complete graph where edge weight = Manhattan distance. Kruskal:
// sort all O(n^2) edges, union cheapest that connects components. O(n^2 log n).

import java.util.*;

public class MinCostToConnectAllPoints {

    static class DSU {
        int[] parent;
        DSU(int n) { parent = new int[n]; for (int i = 0; i < n; i++) parent[i] = i; }
        int find(int x) { while (parent[x] != x) { parent[x] = parent[parent[x]]; x = parent[x]; } return x; }
        boolean union(int a, int b) {
            int ra = find(a), rb = find(b);
            if (ra == rb) return false;
            parent[rb] = ra;
            return true;
        }
    }

    public static int minCostConnectPoints(int[][] points) {
        int n = points.length;
        List<int[]> edges = new ArrayList<>(); // [u, v, weight]
        for (int i = 0; i < n; i++)
            for (int j = i + 1; j < n; j++)
                edges.add(new int[]{i, j,
                    Math.abs(points[i][0] - points[j][0]) + Math.abs(points[i][1] - points[j][1])});
        edges.sort(Comparator.comparingInt(e -> e[2]));
        DSU dsu = new DSU(n);
        int cost = 0, used = 0;
        for (int[] e : edges) {
            if (dsu.union(e[0], e[1])) {
                cost += e[2];
                if (++used == n - 1) break;
            }
        }
        return cost;
    }

    public static void main(String[] args) {
        int[][] pts = {{0,0},{2,2},{3,10},{5,2},{7,0}};
        System.out.println(minCostConnectPoints(pts)); // 20
    }
}
