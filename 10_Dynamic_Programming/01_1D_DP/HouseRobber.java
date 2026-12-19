// Problem: House Robber (LeetCode 198)
// Link: https://leetcode.com/problems/house-robber/
// Idea: Can't rob adjacent houses. dp[i] = max(dp[i-1] skip, nums[i]+dp[i-2]
// rob). Track two vars. O(n).

public class HouseRobber {

    public static int rob(int[] nums) {
        int prev2 = 0, prev1 = 0;
        for (int num : nums) {
            int cur = Math.max(prev1, num + prev2);
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }

    public static void main(String[] args) {
        System.out.println(rob(new int[]{1,2,3,1}));    // 4
        System.out.println(rob(new int[]{2,7,9,3,1})); // 12
    }
}
