// Problem: Travelling Salesman Problem (Held-Karp DP)
// Link: https://en.wikipedia.org/wiki/Held%E2%80%93Karp_algorithm
// Idea: dp[mask][i] = min cost path visiting cities in `mask` ending at i.
// Transition: dp[mask][i] = min over j in mask\{i} of dp[mask^bit(i)][j] +
// dist[j][i]. Answer = min over i of dp[full][i] + dist[i][0]. O(n^2 2^n).

public class TravellingSalesmanProblem {

    public static int tsp(int[][] dist) {
        int n = dist.length;
        int size = 1 << n;
        int[][] dp = new int[size][n];
        for (int[] row : dp) java.util.Arrays.fill(row, Integer.MAX_VALUE / 4);
        dp[1][0] = 0; // start at city 0
        for (int mask = 1; mask < size; mask++) {
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) == 0) continue;
                if (dp[mask][i] >= Integer.MAX_VALUE / 8) continue;
                for (int j = 0; j < n; j++) {
                    if ((mask & (1 << j)) != 0) continue;
                    int nmask = mask | (1 << j);
                    dp[nmask][j] = Math.min(dp[nmask][j], dp[mask][i] + dist[i][j]);
                }
            }
        }
        int full = size - 1, best = Integer.MAX_VALUE;
        for (int i = 1; i < n; i++) {
            best = Math.min(best, dp[full][i] + dist[i][0]);
        }
        return best;
    }

    public static void main(String[] args) {
        int[][] d = {
            {0,10,15,20},
            {10,0,35,25},
            {15,35,0,30},
            {20,25,30,0}
        };
        System.out.println(tsp(d)); // 80
    }
}
