// Problem: Unique Paths III (LeetCode 980)
// Link: https://leetcode.com/problems/unique-paths-iii/
// Idea: DFS from start to end covering EVERY non-obstacle cell exactly once
// (Hamiltonian path on grid). Count paths where visited count == total cells.
// O(4^(empty cells)).

public class UniquePathsIII {

    private int empty = 0, paths = 0;
    private int[][] grid;
    private int rows, cols;

    public int uniquePathsIII(int[][] grid) {
        this.grid = grid;
        rows = grid.length;
        cols = grid[0].length;
        int sr = 0, sc = 0;
        for (int r = 0; r < rows; r++)
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 0) empty++;
                else if (grid[r][c] == 1) { sr = r; sc = c; }
            }
        dfs(sr, sc, 0);
        return paths;
    }

    private void dfs(int r, int c, int visited) {
        if (r < 0 || c < 0 || r >= rows || c >= cols || grid[r][c] == -1) return;
        if (grid[r][c] == 2) {
            if (visited == empty) paths++;
            return;
        }
        int tmp = grid[r][c];
        grid[r][c] = -1; // mark visited
        dfs(r + 1, c, visited + 1);
        dfs(r - 1, c, visited + 1);
        dfs(r, c + 1, visited + 1);
        dfs(r, c - 1, visited + 1);
        grid[r][c] = tmp;
    }

    public static void main(String[] args) {
        int[][] g = {{1,0,0,0},{0,0,0,0},{0,0,2,-1}};
        System.out.println(new UniquePathsIII().uniquePathsIII(g)); // 2
    }
}
