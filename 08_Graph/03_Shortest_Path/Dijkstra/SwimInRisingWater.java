// Problem: Swim in Rising Water (LeetCode 778)
// Link: https://leetcode.com/problems/swim-in-rising-water/
// Idea: Minimize the MAXIMUM cell height along the path (same trick as
// PathWithMinimumEffort). Dijkstra/binary-search-on-answer: cost = max
// height encountered. O(mn log(mn)).

import java.util.*;

public class SwimInRisingWater {

    public static int swimInWater(int[][] grid) {
        int n = grid.length;
        int[][] cost = new int[n][n];
        for (int[] row : cost) Arrays.fill(row, Integer.MAX_VALUE);
        cost[0][0] = grid[0][0];
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.offer(new int[]{grid[0][0], 0, 0});
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int c = cur[0], r = cur[1], col = cur[2];
            if (r == n - 1 && col == n - 1) return c;
            if (c > cost[r][col]) continue;
            for (int[] d : dirs) {
                int nr = r + d[0], nc = col + d[1];
                if (nr < 0 || nc < 0 || nr >= n || nc >= n) continue;
                int nc2 = Math.max(c, grid[nr][nc]);
                if (nc2 < cost[nr][nc]) {
                    cost[nr][nc] = nc2;
                    pq.offer(new int[]{nc2, nr, nc});
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[][] g = {{0,1,2,3,4},{24,23,22,21,5},{12,13,14,15,16},{47,46,45,44,17},{37,38,39,40,41}};
        System.out.println(swimInWater(g)); // 23? verify at runtime
        int[][] g2 = {{0,2},{1,3}};
        System.out.println(swimInWater(g2)); // 3
    }
}
