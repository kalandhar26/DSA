// Problem: 01 Matrix (LeetCode 542)
// Link: https://leetcode.com/problems/01-matrix/
// Idea: Multi-source BFS — all 0 cells start in queue; each 1 gets distance
// = BFS level to nearest 0. O(m*n).

import java.util.*;

public class ZeroOneMatrix {

    public static int[][] updateMatrix(int[][] mat) {
        int rows = mat.length, cols = mat[0].length;
        Queue<int[]> q = new ArrayDeque<>();
        for (int r = 0; r < rows; r++)
            for (int c = 0; c < cols; c++)
                if (mat[r][c] == 0) q.offer(new int[]{r, c});
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            for (int[] d : dirs) {
                int nr = cur[0] + d[0], nc = cur[1] + d[1];
                if (nr < 0 || nc < 0 || nr >= rows || nc >= cols) continue;
                if (mat[nr][nc] == 1) {
                    mat[nr][nc] = mat[cur[0]][cur[1]] + 1;
                    q.offer(new int[]{nr, nc});
                }
            }
        }
        return mat;
    }

    public static void main(String[] args) {
        int[][] m = {{0,0,0},{0,1,0},{1,1,1}};
        int[][] res = updateMatrix(m);
        for (int[] row : res) System.out.println(Arrays.toString(row));
        // [[0,0,0],[0,1,0],[1,2,1]]
    }
}
