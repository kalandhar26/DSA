// Problem: Uncrossed Lines (LeetCode 1035)
// Link: https://leetcode.com/problems/uncrossed-lines/
// Idea: Lines connect equal numbers; uncrossed max = LCS of nums1, nums2.
// Same DP as Longest Common Subsequence. O(mn).

public class UncrossedLines {

    public static int maxUncrossedLines(int[] nums1, int[] nums2) {
        int m = nums1.length, n = nums2.length;
        int[] dp = new int[n + 1];
        for (int i = 1; i <= m; i++) {
            int prevDiag = 0;
            for (int j = 1; j <= n; j++) {
                int temp = dp[j];
                if (nums1[i - 1] == nums2[j - 1]) {
                    dp[j] = prevDiag + 1;
                } else {
                    dp[j] = Math.max(dp[j], dp[j - 1]);
                }
                prevDiag = temp;
            }
        }
        return dp[n];
    }

    public static void main(String[] args) {
        System.out.println(maxUncrossedLines(new int[]{1,4,2}, new int[]{1,2,4})); // 2
        System.out.println(maxUncrossedLines(new int[]{2,5,1,2,5}, new int[]{2,5,1,2,5})); // 5
    }
}
