// Problem: Range Sum Query 2D - Mutable (LeetCode 308)
// Link: https://leetcode.com/problems/range-sum-query-2d-mutable/
// Idea: 2D Fenwick tree — bit[i][j] aggregates a rectangle. Update adds delta
// to all covering nodes; sumRegion uses inclusion-exclusion of 2D prefix sums.
// O(log m * log n) per op.

public class RangeSumQuery2DMutable {

    static class NumMatrix {
        private int rows, cols;
        private int[][] bit;
        private int[][] matrix;

        public NumMatrix(int[][] m) {
            matrix = m;
            rows = m.length;
            cols = m[0].length;
            bit = new int[rows + 1][cols + 1];
            for (int i = 0; i < rows; i++)
                for (int j = 0; j < cols; j++)
                    add(i, j, m[i][j]);
        }

        private void add(int row, int col, int delta) {
            for (int i = row + 1; i <= rows; i += i & -i)
                for (int j = col + 1; j <= cols; j += j & -j)
                    bit[i][j] += delta;
        }

        public void update(int row, int col, int val) {
            add(row, col, val - matrix[row][col]);
            matrix[row][col] = val;
        }

        public int sumRegion(int row1, int col1, int row2, int col2) {
            return prefix(row2 + 1, col2 + 1) - prefix(row1, col2 + 1)
                 - prefix(row2 + 1, col1) + prefix(row1, col1);
        }

        // sum of matrix[0..r-1][0..c-1]
        private int prefix(int r, int c) {
            int sum = 0;
            for (int i = r; i > 0; i -= i & -i)
                for (int j = c; j > 0; j -= j & -j)
                    sum += bit[i][j];
            return sum;
        }
    }

    public static void main(String[] args) {
        int[][] m = {{8,2,4},{0,5,2},{7,2,6}};
        NumMatrix nm = new NumMatrix(m);
        System.out.println(nm.sumRegion(0, 1, 1, 1)); // 2+5=7
        nm.update(1, 1, 3);
        System.out.println(nm.sumRegion(0, 1, 1, 1)); // 2+3=5
        System.out.println(nm.sumRegion(1, 0, 2, 2)); // 0+3+2+7+2+6=20
    }
}
