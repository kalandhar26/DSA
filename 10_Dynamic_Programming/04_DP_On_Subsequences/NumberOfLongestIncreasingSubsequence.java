// Problem: Number of Longest Increasing Subsequence (LeetCode 673)
// Link: https://leetcode.com/problems/number-of-longest-increasing-subsequence/
// Idea: Track len[i] (LIS ending at i) and cnt[i] (ways to form it).
// For each j<i with nums[j]<nums[i]: extend — keep max len, sum counts.
// O(n^2).

public class NumberOfLongestIncreasingSubsequence {

    public static int findNumberOfLIS(int[] nums) {
        int n = nums.length;
        int[] len = new int[n], cnt = new int[n];
        java.util.Arrays.fill(len, 1);
        java.util.Arrays.fill(cnt, 1);
        int maxLen = 1, res = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i]) {
                    if (len[j] + 1 > len[i]) {
                        len[i] = len[j] + 1;
                        cnt[i] = cnt[j];
                    } else if (len[j] + 1 == len[i]) {
                        cnt[i] += cnt[j];
                    }
                }
            }
            if (len[i] > maxLen) {
                maxLen = len[i];
                res = cnt[i];
            } else if (len[i] == maxLen) {
                res += cnt[i];
            }
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(findNumberOfLIS(new int[]{1,3,5,4,7})); // 2
        System.out.println(findNumberOfLIS(new int[]{2,2,2,2,2})); // 5 (all len-1)
    }
}
