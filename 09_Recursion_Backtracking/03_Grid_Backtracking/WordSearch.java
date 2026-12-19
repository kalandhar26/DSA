// Problem: Word Search (LeetCode 79)
// Link: https://leetcode.com/problems/word-search/
// Idea: DFS from every cell; match word letters along 4 directions, marking
// visited cells to prevent reuse. Backtrack on mismatch. O(mn * 4^L).

public class WordSearch {

    public static boolean exist(char[][] board, String word) {
        int rows = board.length, cols = board[0].length;
        for (int r = 0; r < rows; r++)
            for (int c = 0; c < cols; c++)
                if (board[r][c] == word.charAt(0) && dfs(board, word, r, c, 0))
                    return true;
        return false;
    }

    private static boolean dfs(char[][] b, String word, int r, int c, int idx) {
        if (idx == word.length()) return true;
        if (r < 0 || c < 0 || r >= b.length || c >= b[0].length
                || b[r][c] != word.charAt(idx)) return false;
        char tmp = b[r][c];
        b[r][c] = '#'; // mark visited
        boolean found = dfs(b, word, r + 1, c, idx + 1)
                     || dfs(b, word, r - 1, c, idx + 1)
                     || dfs(b, word, r, c + 1, idx + 1)
                     || dfs(b, word, r, c - 1, idx + 1);
        b[r][c] = tmp; // restore
        return found;
    }

    public static void main(String[] args) {
        char[][] b = {{'A','B','C','E'},{'S','F','C','S'},{'A','D','E','E'}};
        System.out.println(exist(b, "ABCCED")); // true
        System.out.println(exist(b, "SEE"));    // true
        System.out.println(exist(b, "ABCB"));   // false
    }
}
