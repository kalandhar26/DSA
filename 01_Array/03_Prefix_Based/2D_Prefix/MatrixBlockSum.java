// Problem: Matrix Block Sum (LeetCode 1314)
// Link: https://leetcode.com/problems/matrix-block-sum/
// Idea: For each cell, sum the KxK block centered on it. Compute the 2D
// prefix sum once, then each answer is one inclusion-exclusion query.
// O(m*n) build + O(m*n) queries.

public class MatrixBlockSum {

    public static int[][] matrixBlockSum(int[][] mat, int K) {
        int m = mat.length, n = mat[0].length;
        int[][] P = new int[m + 1][n + 1];
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                P[i + 1][j + 1] = mat[i][j] + P[i][j + 1]
                                + P[i + 1][j] - P[i][j];
        int[][] res = new int[m][n];
        int r = K / 2;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int r1 = Math.max(0, i - r), r2 = Math.min(m - 1, i + r);
                int c1 = Math.max(0, j - r), c2 = Math.min(n - 1, j + r);
                res[i][j] = P[r2 + 1][c2 + 1] - P[r1][c2 + 1]
                          - P[r2 + 1][c1] + P[r1][c1];
            }
        }
        return res;
    }

    public static void main(String[] args) {
        int[][] mat = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int[][] res = matrixBlockSum(mat, 3);
        for (int[] row : res) {
            for (int x : row) System.out.print(x + " ");
            System.out.println();
        }
        // 45 45 45 / 45 45 45 / 45 45 45
    }
}
