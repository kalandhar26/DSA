// Problem: Number of Submatrices That Sum to Target (LeetCode 1074)
// Link: https://leetcode.com/problems/number-of-submatrices-that-sum-to-target/
// Idea: Compress rows: for each pair of rows (top,bottom) build a 1D array
// of column sums, then count subarrays summing to target with the prefix-sum
// hashmap. O(rows^2 * cols). Same trick as "Subarray Sum Equals K" per pair.

import java.util.*;

public class NumberOfSubmatricesThatSumToTarget {

    public static int numSubmatrixSumTarget(int[][] matrix, int target) {
        int m = matrix.length, n = matrix[0].length;
        int count = 0;
        for (int top = 0; top < m; top++) {
            int[] colSum = new int[n];
            for (int bottom = top; bottom < m; bottom++) {
                for (int j = 0; j < n; j++) colSum[j] += matrix[bottom][j];
                count += subarraySumEqualsK(colSum, target);
            }
        }
        return count;
    }

    static int subarraySumEqualsK(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        freq.put(0, 1);
        int prefix = 0, count = 0;
        for (int x : nums) {
            prefix += x;
            count += freq.getOrDefault(prefix - k, 0);
            freq.merge(prefix, 1, Integer::sum);
        }
        return count;
    }

    public static void main(String[] args) {
        int[][] mat = {{0, 1, 0}, {1, 0, 1}, {0, 1, 0}};
        System.out.println(numSubmatrixSumTarget(mat, 0)); // 15
        System.out.println(numSubmatrixSumTarget(mat, 2)); // 3
    }
}
