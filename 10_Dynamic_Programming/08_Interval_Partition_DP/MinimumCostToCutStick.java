// Problem: Minimum Cost to Cut Stick (LeetCode 1547)
// Link: https://leetcode.com/problems/minimum-cost-to-cut-stick/
// Idea: Same interval DP as Burst Balloons — cut stick at position k last:
// dp[i][j] = min(dp[i][k] + dp[k][j] + (j-i)). Virtual ends 0 and n.
// O(n^3).

import java.util.*;

public class MinimumCostToCutStick {

    public static int minCost(int n, int[] cuts) {
        int[] arr = new int[cuts.length + 2];
        arr[0] = 0;
        arr[arr.length - 1] = n;
        System.arraycopy(cuts, 0, arr, 1, cuts.length);
        Arrays.sort(arr);
        int m = arr.length;
        int[][] dp = new int[m][m];
        for (int len = 2; len < m; len++) {
            for (int i = 0; i + len < m; i++) {
                int j = i + len;
                dp[i][j] = Integer.MAX_VALUE;
                for (int k = i + 1; k < j; k++) {
                    dp[i][j] = Math.min(dp[i][j],
                        dp[i][k] + dp[k][j] + arr[j] - arr[i]);
                }
            }
        }
        return dp[0][m - 1];
    }

    public static void main(String[] args) {
        int[] cuts = {1,3,4,5};
        System.out.println(minCost(6, cuts)); // 16
    }
}
