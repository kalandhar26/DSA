// Problem: Count Paths in a Graph (GFG — count shortest paths via FW)
// Link: https://www.geeksforgeeks.org/count-ways-shortest-path-moving-u-v/
// Idea: Floyd-Warshall variant that counts the NUMBER of shortest paths
// between every pair: when a strictly shorter path is found reset count,
// when equal add counts. O(V^3).

import java.util.*;

public class CountPathsInGraph {

    public static long[][] countShortestPaths(int n, int[][] edges) {
        long INF = Long.MAX_VALUE / 4;
        long[][] d = new long[n][n];
        long[][] ways = new long[n][n];
        for (long[] row : d) Arrays.fill(row, INF);
        for (int i = 0; i < n; i++) { d[i][i] = 0; ways[i][i] = 1; }
        for (int[] e : edges) {
            if (e[2] < d[e[0]][e[1]]) {
                d[e[0]][e[1]] = e[2];
                ways[e[0]][e[1]] = 1;
            } else if (e[2] == d[e[0]][e[1]]) {
                ways[e[0]][e[1]]++;
            }
        }
        for (int k = 0; k < n; k++)
            for (int i = 0; i < n; i++)
                for (int j = 0; j < n; j++) {
                    if (d[i][k] >= INF || d[k][j] >= INF) continue;
                    if (d[i][k] + d[k][j] < d[i][j]) {
                        d[i][j] = d[i][k] + d[k][j];
                        ways[i][j] = ways[i][k] * ways[k][j];
                    } else if (d[i][k] + d[k][j] == d[i][j]) {
                        ways[i][j] += ways[i][k] * ways[k][j];
                    }
                }
        return ways;
    }

    public static void main(String[] args) {
        // 0->1, 0->2, 1->3, 2->3 : two shortest paths 0->3
        int[][] edges = {{0,1,1},{1,3,1},{0,2,1},{2,3,1}};
        long[][] ways = countShortestPaths(4, edges);
        System.out.println("paths 0->3: " + ways[0][3]); // 2
    }
}
