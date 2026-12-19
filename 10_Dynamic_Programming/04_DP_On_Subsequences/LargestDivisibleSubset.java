// Problem: Largest Divisible Subset (LeetCode 368)
// Link: https://leetcode.com/problems/largest-divisible-subset/
// Idea: Sort ascending; dp[i] = largest subset ending at i. For j<i, if
// nums[i]%nums[j]==0, dp[i] = max(dp[i], dp[j]+1). Reconstruct via parent.
// O(n^2).

import java.util.*;

public class LargestDivisibleSubset {

    public static List<Integer> largestDivisibleSubset(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        int[] dp = new int[n], parent = new int[n];
        Arrays.fill(dp, 1);
        Arrays.fill(parent, -1);
        int best = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[i] % nums[j] == 0 && dp[j] + 1 > dp[i]) {
                    dp[i] = dp[j] + 1;
                    parent[i] = j;
                }
            }
            if (dp[i] > dp[best]) best = i;
        }
        List<Integer> res = new ArrayList<>();
        for (int i = best; i != -1; i = parent[i]) res.add(nums[i]);
        Collections.reverse(res);
        return res;
    }

    public static void main(String[] args) {
        System.out.println(largestDivisibleSubset(new int[]{1,2,3}));       // [1,2]
        System.out.println(largestDivisibleSubset(new int[]{1,2,4,8}));     // [1,2,4,8]
    }
}
