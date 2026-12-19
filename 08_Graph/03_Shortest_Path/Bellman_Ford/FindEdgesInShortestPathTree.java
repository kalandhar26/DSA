// Problem: Find Edges That Are in Shortest Paths (GFG variant)
// Link: https://www.geeksforgeeks.org/find-edges-shortest-paths-floyd-warshall/
// Idea: Compute all-pairs shortest paths with Floyd-Warshall; an edge (u,v,w)
// is "in a shortest path" if dist[s][u] + w + dist[v][t] == dist[s][t] for
// some source s and target t. Demo marks such edges. O(V^3 + E*V^2).

import java.util.*;

public class FindEdgesInShortestPathTree {

    static final int INF = Integer.MAX_VALUE / 4;

    public static List<int[]> findEdges(int n, int[][] edges, int src, int dst) {
        // adjacency matrix
        int[][] d = new int[n][n];
        for (int[] row : d) Arrays.fill(row, INF);
        for (int i = 0; i < n; i++) d[i][i] = 0;
        for (int[] e : edges) d[e[0]][e[1]] = Math.min(d[e[0]][e[1]], e[2]);

        // Floyd-Warshall
        for (int k = 0; k < n; k++)
            for (int i = 0; i < n; i++)
                for (int j = 0; j < n; j++)
                    if (d[i][k] + d[k][j] < d[i][j])
                        d[i][j] = d[i][k] + d[k][j];

        // edge (u,v,w) lies on SOME s-t shortest path if it tightens the
        // distance for the given src->dst pair
        List<int[]> res = new ArrayList<>();
        for (int[] e : edges) {
            if (d[src][e[0]] + e[2] + d[e[1]][dst] == d[src][dst]) {
                res.add(e);
            }
        }
        return res;
    }

    public static void main(String[] args) {
        int[][] edges = {{0,1,1},{1,2,1},{0,2,3},{2,3,1}};
        List<int[]> res = findEdges(4, edges, 0, 3);
        for (int[] e : res) System.out.println(Arrays.toString(e)); // edges on shortest paths 0->3
    }
}
