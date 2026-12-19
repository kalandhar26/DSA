// Problem: Valid Sudoku (LeetCode 36)
// Link: https://leetcode.com/problems/valid-sudoku/
// Idea: Check each row, column, and 3x3 box has no duplicates (ignore '.').
// O(1) — fixed 9x9. Can also be solved via backtracking; here we validate.

public class ValidSudoku {

    public static boolean isValidSudoku(char[][] board) {
        for (int i = 0; i < 9; i++) {
            boolean[] row = new boolean[9];
            boolean[] col = new boolean[9];
            boolean[] box = new boolean[9];
            for (int j = 0; j < 9; j++) {
                char r = board[i][j];
                char c = board[j][i];
                char b = board[i / 3 * 3 + j / 3][i % 3 * 3 + j % 3];
                if (r != '.' && !check(row, r)) return false;
                if (c != '.' && !check(col, c)) return false;
                if (b != '.' && !check(box, b)) return false;
            }
        }
        return true;
    }

    private static boolean check(boolean[] seen, char c) {
        int idx = c - '1';
        if (seen[idx]) return false;
        seen[idx] = true;
        return true;
    }

    public static void main(String[] args) {
        char[][] valid = {
            {'5','3','.','.','7','.','.','.','.'},
            {'6','.','.','1','9','5','.','.','.'},
            {'.','.','.','.','.','.','.','.','8'},
            {'.','.','.','.','6','.','.','.','3'},
            {'4','.','.','8','.','.','3','.','1'},
            {'7','.','.','.','2','.','.','.','6'},
            {'.','6','.','.','.','.','2','8','.'},
            {'.','.','.','4','1','9','.','.','5'},
            {'.','.','.','.','8','.','.','7','9'}
        };
        System.out.println(isValidSudoku(valid)); // true
    }
}
