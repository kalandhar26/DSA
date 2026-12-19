// Problem: Max Area of Island (LeetCode 695)
// Link: https://leetcode.com/problems/max-area-of-island/
// Idea: Same flood-fill as Number of Islands, but DFS returns the SIZE of
// each island; track the maximum. O(m*n).

public class MaxAreaOfIsland {

    public static int maxAreaOfIsland(int[][] grid) {
        int max = 0;
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] == 1) {
                    max = Math.max(max, dfs(grid, r, c));
                }
            }
        }
        return max;
    }

    private static int dfs(int[][] g, int r, int c) {
        if (r < 0 || c < 0 || r >= g.length || c >= g[0].length || g[r][c] != 1)
            return 0;
        g[r][c] = 0;
        return 1 + dfs(g, r + 1, c) + dfs(g, r - 1, c)
                 + dfs(g, r, c + 1) + dfs(g, r, c - 1);
    }

    public static void main(String[] args) {
        int[][] g = {
            {0,0,1,0,0,0,0,1,0,0,0,0,0},
            {0,0,1,1,1,0,0,1,1,1,0,0,0},
            {0,0,0,0,0,0,0,0,0,0,0,0,0}
        };
        System.out.println(maxAreaOfIsland(g)); // 6
    }
}
