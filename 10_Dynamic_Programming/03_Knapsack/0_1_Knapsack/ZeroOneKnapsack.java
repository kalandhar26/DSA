// Problem: 0/1 Knapsack (take each item at most once)
// Link: https://www.geeksforgeeks.org/0-1-knapsack-dp-10/
// Idea: dp[w] = max value with capacity w. Iterate weights DESCENDING so
// each item used once. dp[w] = max(dp[w], dp[w-wt]+val). O(nW).

public class ZeroOneKnapsack {

    public static int knapsack(int[] weights, int[] values, int capacity) {
        int[] dp = new int[capacity + 1];
        for (int i = 0; i < weights.length; i++) {
            for (int w = capacity; w >= weights[i]; w--) { // descending = 0/1
                dp[w] = Math.max(dp[w], dp[w - weights[i]] + values[i]);
            }
        }
        return dp[capacity];
    }

    public static void main(String[] args) {
        int[] wt = {1, 3, 4, 5};
        int[] val = {1, 4, 5, 7};
        System.out.println(knapsack(wt, val, 7)); // 9 (items 1+2: wt 3+4=7, val 4+5=9)
    }
}
