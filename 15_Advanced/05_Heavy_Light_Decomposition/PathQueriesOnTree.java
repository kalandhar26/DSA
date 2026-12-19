// Problem: Path Queries On Tree (generic HLD demo — path aggregate queries)
// Link: https://www.geeksforgeeks.org/heavy-light-decomposition-set-1-introduction/
// Idea: Decompose tree into heavy paths; each path = contiguous segment in a
// base array handled by a segment tree. Path query u-v climbs heads, querying
// whole segments. O(log^2 n) per query after O(n) preprocess.

import java.util.*;

public class PathQueriesOnTree {

    static int n;
    static List<List<Integer>> adj;
    static int[] parent, depth, heavy, head, pos, sz, val, base, euler;
    static int curPos;
    static int[] seg;

    private static void dfs1(int u, int p) {
        parent[u] = p;
        depth[u] = p == -1 ? 0 : depth[p] + 1;
        sz[u] = 1;
        heavy[u] = -1;
        int maxSz = 0;
        for (int v : adj.get(u)) {
            if (v == p) continue;
            dfs1(v, u);
            sz[u] += sz[v];
            if (sz[v] > maxSz) { maxSz = sz[v]; heavy[u] = v; }
        }
    }

    private static void dfs2(int u, int h) {
        head[u] = h;
        pos[u] = curPos;
        base[curPos++] = val[u];
        if (heavy[u] != -1) dfs2(heavy[u], h);
        for (int v : adj.get(u))
            if (v != parent[u] && v != heavy[u]) dfs2(v, v);
    }

    private static void buildSeg(int node, int l, int r) {
        if (l == r) { seg[node] = base[l]; return; }
        int m = (l + r) / 2;
        buildSeg(2 * node + 1, l, m);
        buildSeg(2 * node + 2, m + 1, r);
        seg[node] = seg[2 * node + 1] + seg[2 * node + 2];
    }

    private static int segQuery(int node, int l, int r, int ql, int qr) {
        if (qr < l || r < ql) return 0;
        if (ql <= l && r <= qr) return seg[node];
        int m = (l + r) / 2;
        return segQuery(2 * node + 1, l, m, ql, qr)
             + segQuery(2 * node + 2, m + 1, r, ql, qr);
    }

    public static int pathSum(int u, int v) {
        int res = 0;
        while (head[u] != head[v]) {
            if (depth[head[u]] < depth[head[v]]) { int t = u; u = v; v = t; }
            res += segQuery(1, 0, n - 1, pos[head[u]], pos[u]);
            u = parent[head[u]];
        }
        if (depth[u] > depth[v]) { int t = u; u = v; v = t; }
        return res + segQuery(1, 0, n - 1, pos[u], pos[v]);
    }

    public static void main(String[] args) {
        // Tree: 0-1, 0-2, 1-3, 1-4, 2-5 ; values 1..6
        n = 6;
        adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        int[][] edges = {{0,1},{0,2},{1,3},{1,4},{2,5}};
        for (int[] e : edges) { adj.get(e[0]).add(e[1]); adj.get(e[1]).add(e[0]); }
        val = new int[]{1,2,3,4,5,6};

        parent = new int[n]; depth = new int[n]; heavy = new int[n];
        head = new int[n]; pos = new int[n]; sz = new int[n];
        base = new int[n]; curPos = 0;
        dfs1(0, -1);
        dfs2(0, 0);
        seg = new int[4 * n + 5];
        buildSeg(1, 0, n - 1);

        System.out.println(pathSum(3, 5)); // 3-1-0-2-5: 4+2+1+3+6=16
        System.out.println(pathSum(4, 5)); // 17
        System.out.println(pathSum(3, 4)); // 11
    }
}
