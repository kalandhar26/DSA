// Problem: Edit Distance (LeetCode 72)
// Link: https://leetcode.com/problems/edit-distance/
// Idea: dp[i][j] = min ops to convert s1[:i] to s2[:j].
// Match -> dp[i-1][j-1]; else 1 + min(delete=dp[i-1][j], insert=dp[i][j-1],
// replace=dp[i-1][j-1]). Space-optimized. O(mn).

public class EditDistance {

    public static int minDistance(String word1, String word2) {
        int m = word1.length(), n = word2.length();
        int[] dp = new int[n + 1];
        for (int j = 0; j <= n; j++) dp[j] = j; // convert "" to word2[:j]
        for (int i = 1; i <= m; i++) {
            int prevDiag = dp[0];
            dp[0] = i;
            for (int j = 1; j <= n; j++) {
                int temp = dp[j];
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[j] = prevDiag;
                } else {
                    dp[j] = 1 + Math.min(prevDiag, Math.min(dp[j], dp[j - 1]));
                }
                prevDiag = temp;
            }
        }
        return dp[n];
    }

    public static void main(String[] args) {
        System.out.println(minDistance("horse", "ros"));      // 3
        System.out.println(minDistance("intention", "execution")); // 5
    }
}
