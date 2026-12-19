// Problem: Surrounded Regions (LeetCode 130)
// Link: https://leetcode.com/problems/surrounded-regions/
// Idea: 'O' regions connected to the BORDER can never be captured — mark
// them safe via DFS from all border 'O's (e.g. flip to 'S'). Then flip every
// remaining 'O' to 'X' and 'S' back to 'O'. O(m*n).

import java.util.*;

public class SurroundedRegions {

    public static void solve(char[][] board) {
        int rows = board.length, cols = board[0].length;
        if (rows == 0) return;
        // DFS from every border 'O', mark as 'S' (safe)
        for (int c = 0; c < cols; c++) {
            if (board[0][c] == 'O') dfs(board, 0, c);
            if (board[rows - 1][c] == 'O') dfs(board, rows - 1, c);
        }
        for (int r = 0; r < rows; r++) {
            if (board[r][0] == 'O') dfs(board, r, 0);
            if (board[r][cols - 1] == 'O') dfs(board, r, cols - 1);
        }
        // flip: surrounded 'O' -> 'X', safe 'S' -> 'O'
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (board[r][c] == 'O') board[r][c] = 'X';
                else if (board[r][c] == 'S') board[r][c] = 'O';
            }
        }
    }

    private static void dfs(char[][] b, int r, int c) {
        if (r < 0 || c < 0 || r >= b.length || c >= b[0].length || b[r][c] != 'O')
            return;
        b[r][c] = 'S';
        dfs(b, r + 1, c);
        dfs(b, r - 1, c);
        dfs(b, r, c + 1);
        dfs(b, r, c - 1);
    }

    public static void main(String[] args) {
        char[][] b = {
            {'X','O','O','X','X','O','X'},
            {'O','X','X','X','X','X','O'},
            {'X','O','X','O','O','X','X'},
            {'O','X','X','X','X','X','O'},
            {'X','O','X','O','O','X','X'},
            {'O','X','X','O','O','X','O'},
            {'X','O','O','X','X','O','X'}
        };
        solve(b);
        for (char[] row : b) System.out.println(new String(row));
    }
}
