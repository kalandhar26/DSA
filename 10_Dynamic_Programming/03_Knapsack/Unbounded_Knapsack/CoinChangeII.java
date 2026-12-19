// Problem: Coin Change II (LeetCode 518)
// Link: https://leetcode.com/problems/coin-change-ii/
// Idea: Count ways to make amount — ORDER doesn't matter (combinations).
// Iterate coins outer, amounts inner ascending; dp[amt] += dp[amt-coin].
// O(amount * coins).

public class CoinChangeII {

    public static int change(int amount, int[] coins) {
        int[] dp = new int[amount + 1];
        dp[0] = 1;
        for (int coin : coins) {
            for (int amt = coin; amt <= amount; amt++) {
                dp[amt] += dp[amt - coin];
            }
        }
        return dp[amount];
    }

    public static void main(String[] args) {
        System.out.println(change(5, new int[]{1,2,5})); // 4 ([1x5],[1,1,1,2],[1,2,2],[5])
        System.out.println(change(3, new int[]{2}));    // 0
    }
}
