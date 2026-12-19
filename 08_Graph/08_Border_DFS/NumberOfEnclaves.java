// Problem: Number of Enclaves (LeetCode 1020)
// Link: https://leetcode.com/problems/number-of-enclaves/
// Idea: Land cells not connected to the border are "enclaves". Flood-fill
// from all border land cells marking them safe; count remaining 1s.
// O(m*n).

public class NumberOfEnclaves {

    public static int numEnclaves(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        for (int c = 0; c < cols; c++) {
            if (grid[0][c] == 1) dfs(grid, 0, c);
            if (grid[rows - 1][c] == 1) dfs(grid, rows - 1, c);
        }
        for (int r = 0; r < rows; r++) {
            if (grid[r][0] == 1) dfs(grid, r, 0);
            if (grid[r][cols - 1] == 1) dfs(grid, r, cols - 1);
        }
        int count = 0;
        for (int r = 0; r < rows; r++)
            for (int c = 0; c < cols; c++)
                if (grid[r][c] == 1) count++;
        return count;
    }

    private static void dfs(int[][] g, int r, int c) {
        if (r < 0 || c < 0 || r >= g.length || c >= g[0].length || g[r][c] != 1)
            return;
        g[r][c] = 0;
        dfs(g, r + 1, c);
        dfs(g, r - 1, c);
        dfs(g, r, c + 1);
        dfs(g, r, c - 1);
    }

    public static void main(String[] args) {
        int[][] g = {
            {0,0,1,0},
            {1,0,1,0},
            {0,0,1,0},
            {0,0,0,0}
        };
        System.out.println(numEnclaves(g)); // 0? middle column cells connect top->bottom via border? top row has 1 at c2 border -> flood -> all middle col marked -> 0
        int[][] g2 = {
            {0,1,1,0},
            {1,0,1,0},
            {0,1,1,0},
            {0,0,0,0}
        };
        System.out.println(numEnclaves(g2)); // verify
    }
}
