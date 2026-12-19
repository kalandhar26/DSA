// Problem: Ones and Zeroes (LeetCode 474)
// Link: https://leetcode.com/problems/ones-and-zeroes/
// Idea: 2D knapsack — maximize strings count with m zeros and n ones.
// dp[z][o] = max strings; iterate strings, update z/o DESCENDING (each
// string once). O(L * m * n).

public class OnesAndZeroes {

    public static int findMaxForm(String[] strs, int m, int n) {
        int[][] dp = new int[m + 1][n + 1];
        for (String s : strs) {
            int z = 0, o = 0;
            for (char c : s.toCharArray()) {
                if (c == '0') z++; else o++;
            }
            for (int i = m; i >= z; i--) {
                for (int j = n; j >= o; j--) {
                    dp[i][j] = Math.max(dp[i][j], dp[i - z][j - o] + 1);
                }
            }
        }
        return dp[m][n];
    }

    public static void main(String[] args) {
        String[] strs = {"10","0001","111001","1","0"};
        System.out.println(findMaxForm(strs, 5, 3)); // 4
    }
}
