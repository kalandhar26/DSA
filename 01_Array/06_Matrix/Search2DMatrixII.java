// Problem: Search a 2D Matrix II (LeetCode 240)
// Link: https://leetcode.com/problems/search-a-2d-matrix-ii/
// Idea: Rows sorted left->right, columns sorted top->bottom. Start at
// top-right: if value == target found; if value > target move left (smaller
// values are left); else move down. O(m + n).

public class Search2DMatrixII {

    public static boolean searchMatrix(int[][] matrix, int target) {
        int row = 0, col = matrix[0].length - 1;
        while (row < matrix.length && col >= 0) {
            int val = matrix[row][col];
            if (val == target) return true;
            if (val > target) col--;
            else row++;
        }
        return false;
    }

    public static void main(String[] args) {
        int[][] mat = {{1, 4, 7, 11, 15}, {2, 5, 8, 12, 19},
                       {3, 6, 9, 16, 22}, {10, 13, 18, 21, 23}};
        System.out.println(searchMatrix(mat, 5));  // true
        System.out.println(searchMatrix(mat, 20)); // false
    }
}
