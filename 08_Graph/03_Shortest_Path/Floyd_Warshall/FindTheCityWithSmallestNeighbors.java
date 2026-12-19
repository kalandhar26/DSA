// Problem: Find The City With The Smallest Number of Neighbors at Distance Threshold (LC 1334)
// Link: https://leetcode.com/problems/find-the-city-with-the-smallest-number-of-neighbors-at-a-distance-threshold/
// Idea: Floyd-Warshall all-pairs shortest paths, then for each city count
// how many cities are within distanceThreshold. Return city with min count
// (ties -> largest index). O(V^3).

import java.util.*;

public class FindTheCityWithSmallestNeighbors {

    public static int findTheCity(int n, int[][] edges, int distanceThreshold) {
        int INF = Integer.MAX_VALUE / 4;
        int[][] d = new int[n][n];
        for (int[] row : d) Arrays.fill(row, INF);
        for (int i = 0; i < n; i++) d[i][i] = 0;
        for (int[] e : edges) {
            d[e[0]][e[1]] = Math.min(d[e[0]][e[1]], e[2]);
            d[e[1]][e[0]] = Math.min(d[e[1]][e[0]], e[2]); // undirected
        }
        for (int k = 0; k < n; k++)
            for (int i = 0; i < n; i++)
                for (int j = 0; j < n; j++)
                    if (d[i][k] + d[k][j] < d[i][j])
                        d[i][j] = d[i][k] + d[k][j];

        int bestCity = 0, bestCount = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            int cnt = 0;
            for (int j = 0; j < n; j++)
                if (i != j && d[i][j] <= distanceThreshold) cnt++;
            if (cnt < bestCount || (cnt == bestCount && i > bestCity)) {
                bestCount = cnt;
                bestCity = i;
            }
        }
        return bestCity;
    }

    public static void main(String[] args) {
        int[][] edges = {{0,3,1},{1,2,1},{2,1,1}};
        System.out.println(findTheCity(4, edges, 1200)); // 3? verify
        int[][] e2 = {{0,1,3},{0,2,1},{1,2,1},{1,3,2},{2,3,4}};
        System.out.println(findTheCity(4, e2, 4)); // 0
    }
}
