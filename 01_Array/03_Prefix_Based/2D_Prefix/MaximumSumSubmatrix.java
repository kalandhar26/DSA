// Problem: Max Sum of Rectangle No Larger Than K (LeetCode 363)
// Link: https://leetcode.com/problems/max-sum-of-rectangle-no-larger-than-k/
// Idea: Fix left/right columns -> column-sum array; every subarray sum is a
// rectangle sum. For each pair (l,r) run the "max subarray sum <= K" sweep
// (prefix sum + TreeMap/binary search). O(cols^2 * rows log rows).

import java.util.*;

public class MaximumSumSubmatrix {

    public static int maxSumRectangle(int[][] mat, int k) {
        int m = mat.length, n = mat[0].length;
        int best = Integer.MIN_VALUE;
        for (int l = 0; l < n; l++) {
            int[] colSum = new int[m];
            for (int r = l; r < n; r++) {
                for (int i = 0; i < m; i++) colSum[i] += mat[i][r];
                best = Math.max(best, maxSubarrayLE(colSum, k));
            }
        }
        return best;
    }

    // Largest subarray sum <= k using prefix sums + TreeMap.
    static int maxSubarrayLE(int[] a, int k) {
        TreeMap<Integer, Integer> prefix = new TreeMap<>();
        prefix.put(0, 1);
        int sum = 0, best = Integer.MIN_VALUE;
        for (int x : a) {
            sum += x;
            // want largest subarray sum <= k  =>  smallest prefix p >= sum - k
            Map.Entry<Integer, Integer> c = prefix.ceilingEntry(sum - k);
            if (c != null)
                best = Math.max(best, sum - c.getKey());
            prefix.put(sum, 1);
        }
        return best;
    }

    public static void main(String[] args) {
        int[][] mat = {{1, 0, 1}, {1, 0, 1}};
        System.out.println(maxSumRectangle(mat, 2)); // 4
    }
}
