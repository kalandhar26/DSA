// Problem: Shortest Bridge (LeetCode 934)
// Link: https://leetcode.com/problems/shortest-bridge/
// Idea: Two islands of 1s in a sea of 0s. Find the island with fewer cells,
// BFS from it over water to reach the OTHER island — distance = flips needed.
// Mark first island via DFS, then multi-source... here single-source BFS.
// O(m*n).

import java.util.*;

public class ShortestBridge {

    public static int shortestBridge(int[][] grid) {
        int n = grid.length;
        // find one cell of an island and flood it (mark as 2)
        outer:
        for (int r = 0; r < n; r++)
            for (int c = 0; c < n; c++)
                if (grid[r][c] == 1) {
                    dfsMark(grid, r, c);
                    break outer;
                }
        // BFS from all cells of marked island over 0s to any 1
        Queue<int[]> q = new ArrayDeque<>();
        for (int r = 0; r < n; r++)
            for (int c = 0; c < n; c++)
                if (grid[r][c] == 2) q.offer(new int[]{r, c});
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};
        int steps = 0;
        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int[] cur = q.poll();
                for (int[] d : dirs) {
                    int nr = cur[0] + d[0], nc = cur[1] + d[1];
                    if (nr < 0 || nc < 0 || nr >= n || nc >= n || grid[nr][nc] == 2)
                        continue;
                    if (grid[nr][nc] == 1) return steps;
                    grid[nr][nc] = 2;
                    q.offer(new int[]{nr, nc});
                }
            }
            steps++;
        }
        return -1;
    }

    private static void dfsMark(int[][] g, int r, int c) {
        if (r < 0 || c < 0 || r >= g.length || c >= g[0].length || g[r][c] != 1)
            return;
        g[r][c] = 2;
        dfsMark(g, r + 1, c);
        dfsMark(g, r - 1, c);
        dfsMark(g, r, c + 1);
        dfsMark(g, r, c - 1);
    }

    public static void main(String[] args) {
        int[][] g = {{0,1},{1,0}};
        System.out.println(shortestBridge(g)); // 1
        int[][] g2 = {{1,0,0,0,0},{1,0,0,0,0},{0,0,0,0,0},{0,0,0,0,1},{0,0,0,1,1}};
        System.out.println(shortestBridge(g2)); // 3
    }
}
