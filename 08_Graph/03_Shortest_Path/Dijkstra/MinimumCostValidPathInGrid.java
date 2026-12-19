// Problem: Minimum Cost Valid Path In Grid (LeetCode 1391)
// Link: https://leetcode.com/problems/minimum-cost-valid-path-in-a-grid/
// Idea: Each cell's sign forces movement direction: 1 = increasing
// (down or right), 2 = decreasing (up or left). Cost = number of DIRECTION
// CHANGES along the path. 0-1 BFS over state (r, c, incomingDir).
// O(mn).

import java.util.*;

public class MinimumCostValidPathInGrid {

    // dirs: 0=down,1=right,2=up,3=left ; delta per dir
    private static final int[][] DELTA = {{1,0},{0,1},{-1,0},{0,-1}};

    public static int minCost(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        // dist[r][c][dir] = min cost arriving at (r,c) moving in dir
        int[][][] dist = new int[rows][cols][4];
        for (int[][] a : dist) for (int[] b : a) Arrays.fill(b, Integer.MAX_VALUE);

        Deque<int[]> dq = new ArrayDeque<>();
        // from (0,0) we can start moving in any allowed dir at cost 0
        for (int d = 0; d < 4; d++) {
            int nr = DELTA[d][0], nc = DELTA[d][1];
            if (nr >= 0 && nc >= 0 && nr < rows && nc < cols
                    && canMove(grid, 0, 0, nr, nc)) {
                dist[0][0][d] = 0;
                dq.offerFirst(new int[]{0, 0, d});
            }
        }
        while (!dq.isEmpty()) {
            int[] cur = dq.poll();
            int r = cur[0], c = cur[1], dir = cur[2];
            // try continuing in same dir (cost 0) or turning (cost 1)
            for (int nd = 0; nd < 4; nd++) {
                int nr = r + DELTA[nd][0], nc = c + DELTA[nd][1];
                if (nr < 0 || nc < 0 || nr >= rows || nc >= cols) continue;
                if (!canMove(grid, r, c, nr, nc)) continue;
                int w = (nd == dir) ? 0 : 1;
                if (dist[r][c][dir] + w < dist[nr][nc][nd]) {
                    dist[nr][nc][nd] = dist[r][c][dir] + w;
                    if (w == 0) dq.offerFirst(new int[]{nr, nc, nd});
                    else dq.offerLast(new int[]{nr, nc, nd});
                }
            }
        }
        int ans = Integer.MAX_VALUE;
        for (int d = 0; d < 4; d++) ans = Math.min(ans, dist[rows - 1][cols - 1][d]);
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }

    // can we move from (r,c) to (nr,nc)? Only along current cell's sign AND
    // the move must be consistent with that sign's axis.
    private static boolean canMove(int[][] g, int r, int c, int nr, int nc) {
        int sign = g[r][c];
        boolean downOrRight = (nr == r + 1 && nc == c) || (nr == r && nc == c + 1);
        boolean upOrLeft = (nr == r - 1 && nc == c) || (nr == r && nc == c - 1);
        return sign == 1 ? downOrRight : upOrLeft;
    }

    public static void main(String[] args) {
        int[][] g = {{1,1,1,1},{2,2,2,2},{1,1,1,1},{2,2,2,2}};
        System.out.println(minCost(g)); // 3 (LC example)
        int[][] g2 = {{1,2},{2,1}};
        System.out.println(minCost(g2)); // 1
    }
}
