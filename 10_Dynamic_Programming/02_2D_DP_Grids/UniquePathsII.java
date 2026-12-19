// Problem: Unique Paths II (LeetCode 63)
// Link: https://leetcode.com/problems/unique-paths-ii/
// Idea: Like Unique Paths but obstacles (1) block cells — dp=0 there.
// Same 1D DP with obstacle check. O(mn).

public class UniquePathsII {

    public static int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length, n = obstacleGrid[0].length;
        int[] dp = new int[n];
        dp[0] = 1;
        for (int j = 1; j < n; j++) {
            dp[j] = obstacleGrid[0][j] == 1 ? 0 : dp[j - 1];
        }
        for (int i = 1; i < m; i++) {
            dp[0] = obstacleGrid[i][0] == 1 ? 0 : dp[0];
            for (int j = 1; j < n; j++) {
                if (obstacleGrid[i][j] == 1) {
                    dp[j] = 0;
                } else {
                    dp[j] += dp[j - 1];
                }
            }
        }
        return dp[n - 1];
    }

    public static void main(String[] args) {
        int[][] g = {{0,0,0},{0,1,0},{0,0,0}};
        System.out.println(uniquePathsWithObstacles(g)); // 2
        int[][] g2 = {{0,1},{0,0}};
        System.out.println(uniquePathsWithObstacles(g2)); // 1
    }
}
