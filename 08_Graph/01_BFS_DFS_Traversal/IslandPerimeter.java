// Problem: Island Perimeter (LeetCode 463)
// Link: https://leetcode.com/problems/island-perimeter/
// Idea: Each land cell contributes 4 edges; subtract 2 for every shared edge
// with a neighbor (count right+down neighbors only to avoid double count).
// O(m*n).

public class IslandPerimeter {

    public static int islandPerimeter(int[][] grid) {
        int rows = grid.length, cols = grid[0].length, perim = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1) {
                    perim += 4;
                    if (r > 0 && grid[r - 1][c] == 1) perim -= 2;
                    if (c > 0 && grid[r][c - 1] == 1) perim -= 2;
                }
            }
        }
        return perim;
    }

    public static void main(String[] args) {
        int[][] g = {{0,1,0,0},{1,1,1,0},{0,1,0,0},{1,1,0,0}};
        System.out.println(islandPerimeter(g)); // 16
    }
}
