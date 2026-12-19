// Problem: Optimize Water Distribution in a Village (LC 1168)
// Link: https://leetcode.com/problems/optimize-water-distribution-in-a-village/
// Idea: Two "edge types": pipes (cost per village) and wells (cost per
// village). Build graph: super-source connects to each village's well cost;
// pipe edges connect villages. MST gives min total cost. Kruskal with
// sorted mixed edges. O(E log E).

import java.util.*;

public class OptimizeWaterDistribution {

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

    // villages 1..n; pipes [u,v,cost]; wells [village,cost]
    public static int minCost(int n, int[] wells, int[][] pipes) {
        // nodes 0..n-1 for villages, node n = super source for wells
        List<int[]> edges = new ArrayList<>(); // [u, v, cost]
        for (int i = 0; i < n; i++) edges.add(new int[]{n, i, wells[i]}); // well option
        for (int[] p : pipes) edges.add(new int[]{p[0] - 1, p[1] - 1, p[2]});
        edges.sort(Comparator.comparingInt(e -> e[2]));
        DSU dsu = new DSU(n + 1);
        int cost = 0, used = 0;
        for (int[] e : edges) {
            if (dsu.union(e[0], e[1])) {
                cost += e[2];
                if (++used == n) return cost; // connect n villages + source
            }
        }
        return cost;
    }

    public static void main(String[] args) {
        int[] wells = {1,2,3};
        int[][] pipes = {{1,2,1},{2,3,3}};
        System.out.println(minCost(3, wells, pipes)); // 5? verify: well1=1 + pipe1-2=1 + well3=3 =5
    }
}
