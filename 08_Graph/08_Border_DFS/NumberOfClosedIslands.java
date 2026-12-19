// Problem: Number of Closed Islands (GFG)
// Link: https://practice.geeksforgeeks.org/problems/number-of-closed-islands-in-a-given-grid/1
// Idea: An island is "closed" if NO cell touches the grid border. Flood-fill
// all border-connected land first (mark as visited/water), then count
// remaining land components via DFS. O(m*n).

public class NumberOfClosedIslands {

    public static int closedIslands(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        // mark all border-connected 1s as visited (they're "open")
        for (int c = 0; c < cols; c++) {
            if (grid[0][c] == 1) dfs(grid, 0, c);
            if (grid[rows - 1][c] == 1) dfs(grid, rows - 1, c);
        }
        for (int r = 0; r < rows; r++) {
            if (grid[r][0] == 1) dfs(grid, r, 0);
            if (grid[r][cols - 1] == 1) dfs(grid, r, cols - 1);
        }
        // remaining 1s = closed islands
        int count = 0;
        for (int r = 0; r < rows; r++)
            for (int c = 0; c < cols; c++)
                if (grid[r][c] == 1) {
                    count++;
                    dfs(grid, r, c);
                }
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
            {0,1,1,0,0},
            {1,0,1,1,0},
            {1,1,0,0,1},
            {0,0,1,1,0},
            {1,1,0,0,0}
        };
        System.out.println(closedIslands(g)); // count closed islands
    }
}
