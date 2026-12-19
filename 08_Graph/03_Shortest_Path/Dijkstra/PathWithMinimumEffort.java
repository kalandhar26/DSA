// Problem: Path With Minimum Effort (LeetCode 1631)
// Link: https://leetcode.com/problems/path-with-minimum-effort/
// Idea: Minimize the MAXIMUM height difference along the path. Dijkstra
// variant: cost of path = max edge weight; use min-heap ordered by that
// "bottleneck" cost. O(mn log(mn)).

import java.util.*;

public class PathWithMinimumEffort {

    public static int minimumEffortPath(int[][] heights) {
        int rows = heights.length, cols = heights[0].length;
        int[][] effort = new int[rows][cols];
        for (int[] row : effort) Arrays.fill(row, Integer.MAX_VALUE);
        effort[0][0] = 0;
        // min-heap by effort: [effort, r, c]
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.offer(new int[]{0, 0, 0});
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int e = cur[0], r = cur[1], c = cur[2];
            if (r == rows - 1 && c == cols - 1) return e;
            if (e > effort[r][c]) continue;
            for (int[] d : dirs) {
                int nr = r + d[0], nc = c + d[1];
                if (nr < 0 || nc < 0 || nr >= rows || nc >= cols) continue;
                int ne = Math.max(e, Math.abs(heights[r][c] - heights[nr][nc]));
                if (ne < effort[nr][nc]) {
                    effort[nr][nc] = ne;
                    pq.offer(new int[]{ne, nr, nc});
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[][] h = {{1,2,2},{3,8,2},{5,3,5}};
        System.out.println(minimumEffortPath(h)); // 2
        int[][] h2 = {{1,2,1},{1,1,1}};
        System.out.println(minimumEffortPath(h2)); // 0
    }
}
