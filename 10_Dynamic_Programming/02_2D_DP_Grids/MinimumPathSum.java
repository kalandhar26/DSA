// Problem: Minimum Path Sum (LeetCode 64)
// Link: https://leetcode.com/problems/minimum-path-sum/
// Idea: dp[i][j] = grid[i][j] + min(dp[i-1][j], dp[i][j-1]). In-place on the
// grid row by row. O(mn).

public class MinimumPathSum {

    public static int minPathSum(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        // first row
        for (int j = 1; j < n; j++) grid[0][j] += grid[0][j - 1];
        // first col
        for (int i = 1; i < m; i++) grid[i][0] += grid[i - 1][0];
        // rest
        for (int i = 1; i < m; i++)
            for (int j = 1; j < n; j++)
                grid[i][j] += Math.min(grid[i - 1][j], grid[i][j - 1]);
        return grid[m - 1][n - 1];
    }

    public static void main(String[] args) {
        int[][] g = {{1,3,1,5},{2,0,4,1},{5,2,6,7}};
        System.out.println(minPathSum(g)); // 7
    }
}
