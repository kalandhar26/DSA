// Problem: Sudoku Solver (LeetCode 37)
// Link: https://leetcode.com/problems/sudoku-solver/
// Idea: Backtracking — find first empty cell, try digits 1-9 that don't
// violate row/col/box. Recurse; on dead-end undo and try next digit.
// O(9^(empty cells)) worst, fast in practice with pruning.

public class SudokuSolver {

    public void solveSudoku(char[][] board) {
        backtrack(board);
    }

    private boolean backtrack(char[][] board) {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] == '.') {
                    for (char d = '1'; d <= '9'; d++) {
                        if (isValid(board, r, c, d)) {
                            board[r][c] = d;
                            if (backtrack(board)) return true;
                            board[r][c] = '.';
                        }
                    }
                    return false; // no digit works -> dead end
                }
            }
        }
        return true; // no empty cell -> solved
    }

    private boolean isValid(char[][] board, int r, int c, char d) {
        for (int i = 0; i < 9; i++) {
            if (board[r][i] == d || board[i][c] == d) return false;
            int br = r / 3 * 3 + i / 3, bc = c / 3 * 3 + i % 3;
            if (board[br][bc] == d) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        SudokuSolver s = new SudokuSolver();
        char[][] board = {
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
        s.solveSudoku(board);
        for (char[] row : board) System.out.println(new String(row));
    }
}
