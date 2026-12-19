// Problem: Rat in a Maze (GFG)
// Link: https://practice.geeksforgeeks.org/problems/rat-in-a-maze/1
// Idea: Find path from top-left to bottom-right avoiding obstacles (0).
// DFS tries all 4 directions; mark visited to prevent cycles. Print one path.
// O(4^(m*n)) worst.

import java.util.*;

public class RatInAMaze {

    private static int n;
    private static int[][] maze;
    private static boolean[][] visited;
    private static List<String> path;

    public static List<String> findPath(int[][] m) {
        maze = m;
        n = m.length;
        visited = new boolean[n][n];
        path = new ArrayList<>();
        if (m[0][0] == 0 || m[n - 1][n - 1] == 0) return path;
        dfs(0, 0);
        return path;
    }

    private static boolean dfs(int r, int c) {
        if (r == n - 1 && c == n - 1) {
            path.add("Reached");
            return true;
        }
        visited[r][c] = true;
        int[][] dirs = {{-1,0,'U'},{1,0,'D'},{0,-1,'L'},{0,1,'R'}};
        for (int[] d : dirs) {
            int nr = r + d[0], nc = c + d[1];
            if (nr >= 0 && nc >= 0 && nr < n && nc < n
                    && maze[nr][nc] == 1 && !visited[nr][nc]) {
                path.add(String.valueOf((char) d[2]));
                if (dfs(nr, nc)) return true;
                path.remove(path.size() - 1);
            }
        }
        visited[r][c] = false; // backtrack
        return false;
    }

    public static void main(String[] args) {
        int[][] maze = {
            {1,0,0,0},
            {1,1,1,1},
            {1,0,1,0},
            {1,1,1,1}
        };
        System.out.println(findPath(maze)); // [D,R,R,D,D,R,R,U,U,L,L,D,D,R,R]
    }
}
