// Problem: Count Square Submatrices With All Ones (LeetCode 1277)
// Link: https://leetcode.com/problems/count-square-submatrices-with-all-ones/
// Idea: DP: dp[i][j] = side length of largest all-ones square ending at
// (i,j) = 1 + min(up, left, diag). Every square of side s ending here also
// counts squares of side 1..s — so add dp[i][j] itself to the answer.
// O(m*n).

public class CountSquareSubmatrices {

    public static int countSquares(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        int[][] dp = new int[m][n];
        int count = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == 1) {
                    if (i == 0 || j == 0) {
                        dp[i][j] = 1;
                    } else {
                        dp[i][j] = 1 + Math.min(dp[i - 1][j],
                            Math.min(dp[i][j - 1], dp[i - 1][j - 1]));
                    }
                    count += dp[i][j];
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[][] mat = {{0, 1, 1, 1}, {1, 1, 1, 1}, {0, 1, 1, 1}};
        System.out.println(countSquares(mat)); // 15
    }
}
