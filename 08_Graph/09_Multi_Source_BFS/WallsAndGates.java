// Problem: Walls and Gates (LeetCode 286)
// Link: https://leetcode.com/problems/walls-and-gates/
// Idea: Multi-source BFS — all gates (0) start in queue; INF cells get
// distance = BFS level. O(m*n).

import java.util.*;

public class WallsAndGates {

    private static final int EMPTY = Integer.MAX_VALUE;
    private static final int WALL = -1;
    private static final int GATE = 0;

    public static void wallsAndGates(int[][] rooms) {
        int rows = rooms.length, cols = rooms[0].length;
        Queue<int[]> q = new ArrayDeque<>();
        for (int r = 0; r < rows; r++)
            for (int c = 0; c < cols; c++)
                if (rooms[r][c] == GATE) q.offer(new int[]{r, c});
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            for (int[] d : dirs) {
                int nr = cur[0] + d[0], nc = cur[1] + d[1];
                if (nr < 0 || nc < 0 || nr >= rows || nc >= cols) continue;
                if (rooms[nr][nc] == EMPTY) {
                    rooms[nr][nc] = rooms[cur[0]][cur[1]] + 1;
                    q.offer(new int[]{nr, nc});
                }
            }
        }
    }

    public static void main(String[] args) {
        int INF = Integer.MAX_VALUE;
        int[][] rooms = {
            {INF, -1, 0, INF},
            {INF, INF, INF, -1},
            {INF, -1, INF, -1},
            {0, -1, INF, INF}
        };
        wallsAndGates(rooms);
        for (int[] row : rooms) System.out.println(Arrays.toString(row));
        // each INF becomes distance to nearest gate
    }
}
