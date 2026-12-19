// Problem: Best Time to Buy and Sell Stock (LeetCode 121)
// Link: https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
// Idea: Kadane-like running minimum. Track the lowest price seen so far;
// profit candidate = price - minPrice. One pass, O(n), O(1).

public class BestTimeToBuyAndSellStock {

    public static int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE, best = 0;
        for (int price : prices) {
            minPrice = Math.min(minPrice, price);
            best = Math.max(best, price - minPrice);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(maxProfit(new int[]{7, 1, 5, 3, 6, 4})); // 5
        System.out.println(maxProfit(new int[]{7, 6, 4, 3, 1}));    // 0
    }
}
