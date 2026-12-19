// Problem: Matrix Chain Multiplication (GFG)
// Link: https://www.geeksforgeeks.org/matrix-chain-multiplication-dp-8/
// Idea: dp[i][j] = min cost to multiply matrices i..j. Try every split k:
// cost = dp[i][k] + dp[k+1][j] + dims[i]*dims[k+1]*dims[j+1].
// Fill by chain length. O(n^3).

public class MatrixChainMultiplication {

    public static int matrixChainOrder(int[] dims) {
        // dims has n+1 entries for n matrices; matrix i has dims[i] x dims[i+1]
        int n = dims.length - 1;
        int[][] dp = new int[n][n];
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len <= n; i++) {
                int j = i + len - 1;
                dp[i][j] = Integer.MAX_VALUE;
                for (int k = i; k < j; k++) {
                    int cost = dp[i][k] + dp[k + 1][j]
                             + dims[i] * dims[k + 1] * dims[j + 1];
                    dp[i][j] = Math.min(dp[i][j], cost);
                }
            }
        }
        return dp[0][n - 1];
    }

    public static void main(String[] args) {
        int[] dims = {10, 30, 5, 60}; // 3 matrices: 10x30, 30x5, 5x60
        System.out.println(matrixChainOrder(dims)); // 4500
    }
}
