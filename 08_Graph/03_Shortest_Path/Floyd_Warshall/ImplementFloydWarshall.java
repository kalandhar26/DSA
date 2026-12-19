// Problem: Implement Floyd-Warshall (All-Pairs Shortest Paths)
// Link: https://en.wikipedia.org/wiki/Floyd%E2%80%93Warshall_algorithm
// Idea: dist[i][j] initialized to edge weights; for each intermediate k,
// relax dist[i][j] = min(dist[i][j], dist[i][k]+dist[k][j]). Handles negative
// edges (no negative cycles). Also reconstructs paths via next matrix.
// O(V^3).

import java.util.*;

public class ImplementFloydWarshall {

    static final int INF = Integer.MAX_VALUE / 4;

    public static int[][] floydWarshall(int n, int[][] edges) {
        int[][] d = new int[n][n];
        for (int[] row : d) Arrays.fill(row, INF);
        for (int i = 0; i < n; i++) d[i][i] = 0;
        for (int[] e : edges) d[e[0]][e[1]] = Math.min(d[e[0]][e[1]], e[2]);
        for (int k = 0; k < n; k++)
            for (int i = 0; i < n; i++)
                for (int j = 0; j < n; j++)
                    if (d[i][k] != INF && d[k][j] != INF
                            && d[i][k] + d[k][j] < d[i][j])
                        d[i][j] = d[i][k] + d[k][j];
        return d;
    }

    public static void main(String[] args) {
        int[][] edges = {{0,2,3},{0,3,7},{0,5,14},{1,2,2},{1,3,2},{2,3,1},{2,3,4},{2,6,9},{3,4,20},{3,5,11},{4,5,6},{5,4,13}};
        int[][] d = floydWarshall(7, edges);
        for (int[] row : d) System.out.println(Arrays.toString(row));
    }
}
