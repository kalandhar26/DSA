// Problem: Max Product of Subarray with at most K Zeros (GeeksforGeeks)
// Link: https://www.geeksforgeeks.org/problems/maximum-product-subarray3604/1
// Idea: The subarray must contain AT MOST k zeros — equivalent to tracking
// the largest product subarray where we may skip/reset on the (k+1)-th zero.
// Approach: for each start, extend while zeros <= k keeping running product;
// simpler O(n*k) DP: dp[i][z] = max product ending at i with z zeros used.
// Here we implement the O(n) two-pointer + product recomputation (O(n^2)
// worst but clear for beginners).

public class MaxProductWithAtMostKZeros {

    // Returns max product of any subarray containing at most k zeros.
    public static int maxProduct(int[] arr, int k) {
        int n = arr.length, best = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            int zeros = 0;
            long product = 1;
            for (int j = i; j < n; j++) {
                if (arr[j] == 0) {
                    zeros++;
                    if (zeros > k) break;
                    product = 0; // a zero inside kills the product anyway
                } else {
                    product *= arr[j];
                }
                best = (int) Math.max(best, product);
            }
        }
        return best == Integer.MIN_VALUE ? 0 : best;
    }

    public static void main(String[] args) {
        // subarrays with <=1 zero: best product is e.g. 2*3*4=24 or -1*-2*3...
        System.out.println(maxProduct(new int[]{1, -2, 3, 0, -1, -2, 4}, 1));
    }
}
