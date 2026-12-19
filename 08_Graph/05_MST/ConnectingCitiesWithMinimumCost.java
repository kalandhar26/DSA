// Problem: Connecting Cities With Minimum Cost (LC 1135)
// Link: https://leetcode.com/problems/connecting-cities-with-minimum-cost/
// Idea: Kruskal over given edges sorted by cost; union until all cities
// connected. Return total cost or -1 if impossible. O(E log E).

import java.util.*;

public class ConnectingCitiesWithMinimumCost {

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

    // edges: [cityA, cityB, cost] 1-indexed
    public static int minimumCost(int n, int[][] edges) {
        Arrays.sort(edges, Comparator.comparingInt(e -> e[2]));
        DSU dsu = new DSU(n + 1);
        int cost = 0, used = 0;
        for (int[] e : edges) {
            if (dsu.union(e[0], e[1])) {
                cost += e[2];
                if (++used == n - 1) return cost;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[][] edges = {{1,2,3},{2,3,1},{3,4,1},{1,4,2},{2,4,3}};
        System.out.println(minimumCost(4, edges)); // 3
    }
}
