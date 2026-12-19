// Problem: Coin Change (LeetCode 322)
// Link: https://leetcode.com/problems/coin-change/
// Idea: dp[amt] = min coins for amount. Unbounded: iterate amounts ASCENDING
// (reuse coins). dp[amt] = 1 + min(dp[amt - coin]). O(amount * coins).

import java.util.*;

public class CoinChange {

    public static int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
        for (int amt = 1; amt <= amount; amt++) {
            for (int coin : coins) {
                if (coin <= amt && dp[amt - coin] != Integer.MAX_VALUE) {
                    dp[amt] = Math.min(dp[amt], dp[amt - coin] + 1);
                }
            }
        }
        return dp[amount] == Integer.MAX_VALUE ? -1 : dp[amount];
    }

    public static void main(String[] args) {
        System.out.println(coinChange(new int[]{1,2,5}, 11)); // 3 (5+5+1)
        System.out.println(coinChange(new int[]{2}, 3));     // -1
        System.out.println(coinChange(new int[]{1}, 0));     // 0
    }
}
