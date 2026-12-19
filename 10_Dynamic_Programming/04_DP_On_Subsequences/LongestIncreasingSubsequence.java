// Problem: Longest Increasing Subsequence (LeetCode 300)
// Link: https://leetcode.com/problems/longest-increasing-subsequence/
// Idea: dp[i] = LIS ending at i = 1 + max(dp[j] for j<i, nums[j]<nums[i]).
// O(n^2) DP; also mention O(n log n) patience-sorting variant.
// Here: O(n log n) tails array.

import java.util.*;

public class LongestIncreasingSubsequence {

    // O(n log n): tails[k] = smallest tail of an increasing subseq of len k+1
    public static int lengthOfLIS(int[] nums) {
        List<Integer> tails = new ArrayList<>();
        for (int num : nums) {
            int pos = Collections.binarySearch(tails, num);
            if (pos < 0) pos = -pos - 1;
            if (pos == tails.size()) tails.add(num);
            else tails.set(pos, num);
        }
        return tails.size();
    }

    public static void main(String[] args) {
        System.out.println(lengthOfLIS(new int[]{10,9,2,5,3,7,101,18})); // 4
        System.out.println(lengthOfLIS(new int[]{0,1,0,3,2,3}));          // 4
    }
}
