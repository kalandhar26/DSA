// Problem: Edit Distance (DP-on-strings canonical version — same as 2D_DP copy)
// Link: https://leetcode.com/problems/edit-distance/
// Idea: dp[i][j] = min edits s1[:i] -> s2[:j]. Full 2D table version for
// clarity (vs the space-optimized one in 02_2D_DP_Grids).
// O(mn).

public class EditDistance {

    public static int minDistance(String word1, String word2) {
        int m = word1.length(), n = word2.length();
        int[][] dp = new int[m + 1][n + 1];
        for (int i = 0; i <= m; i++) dp[i][0] = i;
        for (int j = 0; j <= n; j++) dp[0][j] = j;
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    dp[i][j] = 1 + Math.min(dp[i - 1][j - 1],
                                Math.min(dp[i - 1][j], dp[i][j - 1]));
                }
            }
        }
        return dp[m][n];
    }

    public static void main(String[] args) {
        System.out.println(minDistance("horse", "ros")); // 3
        System.out.println(minDistance("", "abc"));     // 3
    }
}
