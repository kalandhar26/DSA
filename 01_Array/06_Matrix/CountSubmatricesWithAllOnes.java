// Problem: Count Submatrices With All Ones (LeetCode 1504)
// Link: https://leetcode.com/problems/count-submatrices-with-all-ones/
// Idea: For each cell compute height[i][j] = consecutive 1s ending there.
// All-ones submatrices with bottom edge at row i correspond to, for each
// column, the number of contiguous heights >= h. Use a monotonic stack per
// row to count rectangles of ones in O(mn).

import java.util.*;

public class CountSubmatricesWithAllOnes {

    public static int numSubmatrices(int[][] mat) {
        int m = mat.length, n = mat[0].length;
        int[] height = new int[n];
        int count = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++)
                height[j] = mat[i][j] == 1 ? height[j] + 1 : 0;
            // count submatrices whose bottom row is i, via histogram method
            Deque<Integer> stack = new ArrayDeque<>();
            for (int j = 0; j <= n; j++) {
                int h = j == n ? 0 : height[j];
                int start = j;
                while (!stack.isEmpty() && height[stack.peek()] > h) {
                    int idx = stack.pop();
                    int left = stack.isEmpty() ? 0 : stack.peek() + 1;
                    int width = j - left;
                    int ht = height[idx];
                    // rectangles of height 1..ht over this width
                    count += width * ht * (ht + 1) / 2;
                }
                if (j < n) stack.push(j);
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[][] mat = {{1, 0, 1}, {1, 1, 1}, {1, 1, 1}};
        System.out.println(numSubmatrices(mat)); // 24
    }
}
