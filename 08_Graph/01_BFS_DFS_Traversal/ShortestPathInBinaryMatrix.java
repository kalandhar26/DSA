// Problem: Shortest Path in Binary Matrix (LeetCode 1091)
// Link: https://leetcode.com/problems/shortest-path-in-binary-matrix/
// Idea: BFS from (0,0) to (n-1,n-1) with 8-directional moves; cells with 1
// are blocked. Return path length in cells (or -1). O(n^2).

import java.util.*;

public class ShortestPathInBinaryMatrix {

    public static int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        if (grid[0][0] == 1 || grid[n - 1][n - 1] == 1) return -1;
        if (n == 1) return 1;
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{0, 0});
        grid[0][0] = 1; // mark visited
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1},{1,1},{1,-1},{-1,1},{-1,-1}};
        int steps = 1;
        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int[] cur = q.poll();
                for (int[] d : dirs) {
                    int nr = cur[0] + d[0], nc = cur[1] + d[1];
                    if (nr < 0 || nc < 0 || nr >= n || nc >= n || grid[nr][nc] == 1)
                        continue;
                    if (nr == n - 1 && nc == n - 1) return steps + 1;
                    grid[nr][nc] = 1;
                    q.offer(new int[]{nr, nc});
                }
            }
            steps++;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[][] g = {{0,1},{1,0}};
        System.out.println(shortestPathBinaryMatrix(g)); // 2
        int[][] g2 = {{0,0,0},{1,1,0},{1,1,0}};
        System.out.println(shortestPathBinaryMatrix(g2)); // -1
    }
}
