// Problem: Pacific Atlantic Water Flow (LeetCode 417)
// Link: https://leetcode.com/problems/pacific-atlantic-water-flow/
// Idea: Reverse thinking — cells that can reach Pacific = DFS/BFS uphill
// FROM the top+left borders; same for Atlantic from bottom+right. Answer =
// intersection. O(m*n).

import java.util.*;

public class PacificAtlanticWaterFlow {

    public static List<List<Integer>> pacificAtlantic(int[][] heights) {
        int rows = heights.length, cols = heights[0].length;
        boolean[][] pacific = new boolean[rows][cols];
        boolean[][] atlantic = new boolean[rows][cols];
        // multi-source DFS from borders (water flows to lower-or-equal)
        for (int c = 0; c < cols; c++) {
            dfs(heights, 0, c, pacific);
            dfs(heights, rows - 1, c, atlantic);
        }
        for (int r = 0; r < rows; r++) {
            dfs(heights, r, 0, pacific);
            dfs(heights, r, cols - 1, atlantic);
        }
        List<List<Integer>> res = new ArrayList<>();
        for (int r = 0; r < rows; r++)
            for (int c = 0; c < cols; c++)
                if (pacific[r][c] && atlantic[r][c])
                    res.add(Arrays.asList(r, c));
        return res;
    }

    // mark cells reachable FROM ocean: can flow to a lower-or-equal neighbor
    private static void dfs(int[][] h, int r, int c, boolean[][] ocean) {
        if (ocean[r][c]) return;
        ocean[r][c] = true;
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};
        for (int[] d : dirs) {
            int nr = r + d[0], nc = c + d[1];
            if (nr >= 0 && nc >= 0 && nr < h.length && nc < h[0].length
                    && !ocean[nr][nc] && h[nr][nc] >= h[r][c]) {
                dfs(h, nr, nc, ocean);
            }
        }
    }

    public static void main(String[] args) {
        int[][] h = {
            {1,2,2,3,5},
            {3,2,3,4,4},
            {2,4,5,3,1},
            {6,7,1,4,5},
            {5,1,1,2,4}
        };
        System.out.println(pacificAtlantic(h)); // [[0,4],[1,3],[1,4],[2,2],[3,0],[3,1],[4,0]]
    }
}
