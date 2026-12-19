// Problem: Count Negative Numbers in a Sorted Matrix (LeetCode 1351)
// Link: https://leetcode.com/problems/count-negative-numbers-in-a-sorted-matrix/
// Idea: Rows and columns both sorted. Start at top-right corner: if value < 0,
// everything below in that column is negative -> add (rows - row) and move
// left; else move down. O(m + n).

public class CountNegativeNumbers {

    public static int countNegatives(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int row = 0, col = n - 1, count = 0;
        while (row < m && col >= 0) {
            if (grid[row][col] < 0) {
                count += m - row;
                col--;
            } else {
                row++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[][] grid = {{4, 3, 2, -1}, {3, 2, 1, -1}, {1, 1, 1, -1}, {-1, -1, -1, -1}};
        System.out.println(countNegatives(grid)); // 8
    }
}
