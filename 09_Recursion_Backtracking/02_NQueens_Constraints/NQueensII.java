// Problem: N-Queens II (LeetCode 52)
// Link: https://leetcode.com/problems/n-queens-ii/
// Idea: Same as N-Queens but only COUNT solutions — no board building.
// O(n!).

public class NQueensII {

    private int count = 0;

    public int totalNQueens(int n) {
        boolean[] cols = new boolean[n];
        boolean[] d1 = new boolean[2 * n - 1];
        boolean[] d2 = new boolean[2 * n - 1];
        backtrack(n, 0, cols, d1, d2);
        return count;
    }

    private void backtrack(int n, int row, boolean[] cols,
                           boolean[] d1, boolean[] d2) {
        if (row == n) {
            count++;
            return;
        }
        for (int c = 0; c < n; c++) {
            if (cols[c] || d1[row + c] || d2[row - c + n - 1]) continue;
            cols[c] = d1[row + c] = d2[row - c + n - 1] = true;
            backtrack(n, row + 1, cols, d1, d2);
            cols[c] = d1[row + c] = d2[row - c + n - 1] = false;
        }
    }

    public static void main(String[] args) {
        NQueensII q = new NQueensII();
        System.out.println(q.totalNQueens(4)); // 2
        NQueensII q8 = new NQueensII();
        System.out.println(q8.totalNQueens(8)); // 92
    }
}
