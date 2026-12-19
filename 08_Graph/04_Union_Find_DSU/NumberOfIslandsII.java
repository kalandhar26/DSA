// Problem: Number of Islands II (LeetCode 305)
// Link: https://leetcode.com/problems/number-of-islands-ii/
// Idea: Dynamic connectivity — add land cells one by one; each addition
// may merge up to 4 neighboring island components. DSU with rollback-free
// incremental union; record component count after each step. O(L a).

import java.util.*;

public class NumberOfIslandsII {

    static class DSU {
        int[] parent, size;
        int components;
        DSU(int n) {
            parent = new int[n];
            size = new int[n];
            Arrays.fill(parent, -1); // -1 = water
            components = 0;
        }
        int find(int x) {
            while (parent[x] != x) { parent[x] = parent[parent[x]]; x = parent[x]; }
            return x;
        }
        // add cell; returns new component count
        int add(int idx) {
            parent[idx] = idx;
            size[idx] = 1;
            components++;
            return components;
        }
        void union(int a, int b) {
            int ra = find(a), rb = find(b);
            if (ra == rb) return;
            if (size[ra] < size[rb]) { int t = ra; ra = rb; rb = t; }
            parent[rb] = ra;
            size[ra] += size[rb];
            components--;
        }
    }

    public static List<Integer> numIslands2(int m, int n, int[][] positions) {
        DSU dsu = new DSU(m * n);
        List<Integer> res = new ArrayList<>();
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};
        for (int[] pos : positions) {
            int idx = pos[0] * n + pos[1];
            dsu.add(idx);
            for (int[] d : dirs) {
                int nr = pos[0] + d[0], nc = pos[1] + d[1];
                if (nr >= 0 && nc >= 0 && nr < m && nc < n) {
                    int nidx = nr * n + nc;
                    if (dsu.parent[nidx] != -1) dsu.union(idx, nidx);
                }
            }
            res.add(dsu.components);
        }
        return res;
    }

    public static void main(String[] args) {
        int[][] pos = {{0,0},{0,1},{1,1},{1,0}};
        System.out.println(numIslands2(2, 2, pos)); // [1,1,1,1]
        int[][] p2 = {{0,0},{1,1},{0,1},{1,0}};
        System.out.println(numIslands2(2, 2, p2)); // [1,2,1,1]
    }
}
