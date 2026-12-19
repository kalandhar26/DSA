// Problem: Number of Islands (LeetCode 200)
// Link: https://leetcode.com/problems/number-of-islands/
// Idea: Scan grid; each unvisited '1' starts a new island — flood-fill (DFS
// or BFS) marking all connected land as visited ('0'). O(m*n).

public class NumberOfIslands {

    public static int numIslands(char[][] grid) {
        int rows = grid.length, cols = grid[0].length, count = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '1') {
                    count++;
                    dfs(grid, r, c);
                }
            }
        }
        return count;
    }

    private static void dfs(char[][] g, int r, int c) {
        if (r < 0 || c < 0 || r >= g.length || c >= g[0].length || g[r][c] != '1')
            return;
        g[r][c] = '0'; // mark visited
        dfs(g, r + 1, c);
        dfs(g, r - 1, c);
        dfs(g, r, c + 1);
        dfs(g, r, c - 1);
    }

    public static void main(String[] args) {
        char[][] g = {
            {'1','1','1','1','0'},
            {'1','1','0','1','0'},
            {'1','1','0','0','0'},
            {'0','0','0','0','0'}
        };
        System.out.println(numIslands(g)); // 1
    }
}
