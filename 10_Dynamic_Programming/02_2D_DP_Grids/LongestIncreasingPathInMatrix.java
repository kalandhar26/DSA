// Problem: Longest Increasing Path In Matrix (LeetCode 329)
// Link: https://leetcode.com/problems/longest-increasing-path-in-a-matrix/
// Idea: DFS + memoization — longest path starting at each cell moving to
// strictly greater neighbors. dp[r][c] caches result. O(mn).

public class LongestIncreasingPathInMatrix {

    private int[][] memo;
    private int[][] mat;
    private int rows, cols;

    public int longestIncreasingPath(int[][] matrix) {
        mat = matrix;
        rows = matrix.length;
        cols = matrix[0].length;
        memo = new int[rows][cols];
        int best = 0;
        for (int r = 0; r < rows; r++)
            for (int c = 0; c < cols; c++)
                best = Math.max(best, dfs(r, c));
        return best;
    }

    private int dfs(int r, int c) {
        if (memo[r][c] != 0) return memo[r][c];
        int best = 1;
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};
        for (int[] d : dirs) {
            int nr = r + d[0], nc = c + d[1];
            if (nr >= 0 && nc >= 0 && nr < rows && nc < cols
                    && mat[nr][nc] > mat[r][c]) {
                best = Math.max(best, 1 + dfs(nr, nc));
            }
        }
        memo[r][c] = best;
        return best;
    }

    public static void main(String[] args) {
        int[][] m = {{9,9,4},{6,6,8},{2,1,1}};
        System.out.println(new LongestIncreasingPathInMatrix().longestIncreasingPath(m)); // 4
        int[][] m2 = {{3,1,2},{4,5,1}};
        System.out.println(new LongestIncreasingPathInMatrix().longestIncreasingPath(m2)); // 4
    }
}
