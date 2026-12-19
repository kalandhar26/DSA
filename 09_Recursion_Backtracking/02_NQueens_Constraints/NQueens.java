// Problem: N-Queens (LeetCode 51)
// Link: https://leetcode.com/problems/n-queens/
// Idea: Place one queen per row; track attacked columns, and both diagonals
// (r+c and r-c+n-1 as indices). Recurse row by row. O(n!).

import java.util.*;

public class NQueens {

    public static List<List<String>> solveNQueens(int n) {
        List<List<String>> res = new ArrayList<>();
        boolean[] cols = new boolean[n];
        boolean[] diag1 = new boolean[2 * n - 1]; // r + c
        boolean[] diag2 = new boolean[2 * n - 1]; // r - c + n - 1
        int[] queenCol = new int[n];
        backtrack(n, 0, cols, diag1, diag2, queenCol, res);
        return res;
    }

    private static void backtrack(int n, int row, boolean[] cols,
                                  boolean[] d1, boolean[] d2, int[] queenCol,
                                  List<List<String>> res) {
        if (row == n) {
            res.add(buildBoard(queenCol, n));
            return;
        }
        for (int c = 0; c < n; c++) {
            if (cols[c] || d1[row + c] || d2[row - c + n - 1]) continue;
            cols[c] = d1[row + c] = d2[row - c + n - 1] = true;
            queenCol[row] = c;
            backtrack(n, row + 1, cols, d1, d2, queenCol, res);
            cols[c] = d1[row + c] = d2[row - c + n - 1] = false;
        }
    }

    private static List<String> buildBoard(int[] queenCol, int n) {
        List<String> board = new ArrayList<>();
        for (int r = 0; r < n; r++) {
            char[] row = new char[n];
            Arrays.fill(row, '.');
            row[queenCol[r]] = 'Q';
            board.add(new String(row));
        }
        return board;
    }

    public static void main(String[] args) {
        List<List<String>> res = solveNQueens(4);
        System.out.println("solutions: " + res.size()); // 2
        for (String row : res.get(0)) System.out.println(row);
        // .Q..
        // ...Q
        // Q...
        // ..Q.
    }
}
