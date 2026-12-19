// Problem: Range Sum Query 2D - Immutable (LeetCode 304)
// Link: https://leetcode.com/problems/range-sum-query-2d-immutable/
// Idea: 2D prefix sum P[i][j] = sum of rect (0,0)-(i-1,j-1). Any rectangle
// sum = P[r+1][c+1] - P[i][c+1] - P[r+1][j] + P[i][j]. O(1) per query.

public class RangeSumQuery2DImmutable {

    static class NumMatrix {
        private final int[][] P;

        NumMatrix(int[][] matrix) {
            int rows = matrix.length, cols = matrix[0].length;
            P = new int[rows + 1][cols + 1];
            for (int i = 0; i < rows; i++)
                for (int j = 0; j < cols; j++)
                    P[i + 1][j + 1] = matrix[i][j] + P[i][j + 1]
                                    + P[i + 1][j] - P[i][j];
        }

        int sumRegion(int row1, int col1, int row2, int col2) {
            return P[row2 + 1][col2 + 1] - P[row1][col2 + 1]
                 - P[row2 + 1][col1] + P[row1][col1];
        }
    }

    public static void main(String[] args) {
        NumMatrix nm = new NumMatrix(new int[][]{
            {3, 0, 1, 4, 2},
            {5, 6, 3, 2, 1},
            {1, 2, 0, 1, 5},
            {4, 1, 0, 1, 7},
            {1, 0, 3, 0, 5}});
        System.out.println(nm.sumRegion(0, 0, 4, 4)); // 52
        System.out.println(nm.sumRegion(1, 1, 3, 3)); // 22
    }
}
