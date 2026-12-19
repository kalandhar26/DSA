// Problem: Best Time To Buy And Sell Stock II (LeetCode 122)
// Link: https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/
// Idea: Unlimited transactions — capture EVERY upward step: whenever
// price[i] > price[i-1], add the difference. Equivalent to summing all
// positive day-to-day gains. O(n), O(1).

public class BestTimeToBuyAndSellStockII {

    public static int maxProfit(int[] prices) {
        int profit = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > prices[i - 1])
                profit += prices[i] - prices[i - 1];
        }
        return profit;
    }

    public static void main(String[] args) {
        System.out.println(maxProfit(new int[]{7, 1, 5, 3, 6, 4})); // 7
        System.out.println(maxProfit(new int[]{1, 2, 3, 4, 5}));    // 4
        System.out.println(maxProfit(new int[]{7, 6, 4, 3, 1}));    // 0
    }
}
