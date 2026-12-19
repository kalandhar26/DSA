// Problem: Unique Paths (LeetCode 62) — combinatorics version
// Link: https://leetcode.com/problems/unique-paths/
// Idea: m*n grid, only right/down moves => C(m+n-2, m-1) paths.
// Computed iteratively to avoid factorial overflow. O(min(m,n)).

public class UniquePaths {

    public static int uniquePaths(int m, int n) {
        // C(m+n-2, m-1)
        int N = m + n - 2, K = Math.min(m - 1, n - 1);
        long result = 1;
        for (int i = 1; i <= K; i++) {
            result = result * (N - K + i) / i;
        }
        return (int) result;
    }

    public static void main(String[] args) {
        System.out.println(uniquePaths(3, 7)); // 28
        System.out.println(uniquePaths(3, 2)); // 3
    }
}
