// Problem: Maximal Square (LeetCode 221)
// Link: https://leetcode.com/problems/maximal-square/
// Idea: DP: dp[i][j] = side of largest all-1 square with bottom-right at
// (i,j) = 1 + min(up, left, diag) when cell is '1'. Track max. O(mn).

public class MaximalSquare {

    public static int maximalSquare(char[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        int[][] dp = new int[m][n];
        int best = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == '1') {
                    if (i == 0 || j == 0) dp[i][j] = 1;
                    else dp[i][j] = 1 + Math.min(dp[i - 1][j],
                        Math.min(dp[i][j - 1], dp[i - 1][j - 1]));
                    best = Math.max(best, dp[i][j]);
                }
            }
        }
        return best * best; // return AREA
    }

    public static void main(String[] args) {
        char[][] mat = {
            {'1', '0', '1', '0', '0'},
            {'1', '0', '1', '1', '1'},
            {'1', '1', '1', '1', '1'},
            {'1', '0', '0', '1', '0'}};
        System.out.println(maximalSquare(mat)); // 4
    }
}
