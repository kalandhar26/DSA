// Problem: Best Time to Buy and Sell Stock with Cooldown (LeetCode 309)
// Link: https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-cooldown/
// Idea: DP with 2 states per day: hold[i] = max profit ending day i holding a
// stock; notHold[i] = max profit not holding. Transitions:
//   hold[i]    = max(hold[i-1], notHold[i-2] - price[i])  // buy today (cooldown 1 day)
//   notHold[i] = max(notHold[i-1], hold[i-1] + price[i])  // sell or stay out
// Answer = max at last day. O(n).

public class BestTimeToBuyAndSellStockWithCooldown {

    public static int maxProfit(int[] prices) {
        int n = prices.length;
        if (n <= 1) return 0;
        int[][] dp = new int[n][2]; // [][0]=not holding, [][1]=holding
        dp[0][1] = -prices[0];      // buy on day 0
        dp[0][0] = 0;
        for (int i = 1; i < n; i++) {
            // not holding: sell today or remain out
            dp[i][0] = Math.max(dp[i - 1][0], dp[i - 1][1] + prices[i]);
            // holding: keep holding, or buy today — must have been out on i-1
            // (i.e., notHold[i-2] or start)
            int prevNotHold = i >= 2 ? dp[i - 2][0] : 0;
            dp[i][1] = Math.max(dp[i - 1][1], prevNotHold - prices[i]);
        }
        return Math.max(dp[n - 1][0], dp[n - 1][1]);
    }

    public static void main(String[] args) {
        System.out.println(maxProfit(new int[]{1,2,3,0,2})); // 3
        System.out.println(maxProfit(new int[]{1}));          // 0
    }
}
