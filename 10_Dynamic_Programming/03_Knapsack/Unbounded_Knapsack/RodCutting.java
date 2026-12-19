// Problem: Rod Cutting (GFG)
// Link: https://www.geeksforgeeks.org/cutting-a-rod-dp-13/
// Idea: dp[i] = max revenue for rod length i = max over cut j of
// price[j] + dp[i-j]. Unbounded (cuts unlimited). O(n^2).

public class RodCutting {

    public static int rodCutting(int[] price, int n) {
        // price[i] = price for length i+1
        int[] dp = new int[n + 1];
        for (int len = 1; len <= n; len++) {
            for (int cut = 1; cut <= len; cut++) {
                dp[len] = Math.max(dp[len], price[cut - 1] + dp[len - cut]);
            }
        }
        return dp[n];
    }

    public static void main(String[] args) {
        int[] price = {1, 5, 8, 9, 10, 17, 17, 20};
        System.out.println(rodCutting(price, 4)); // 10 (2+2 -> 5+5)
        System.out.println(rodCutting(price, 8)); // 22 (2+6 -> 5+17)
    }
}
