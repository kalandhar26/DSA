// Problem: Robot Room Cleaner (LeetCode 489)
// Link: https://leetcode.com/problems/robot-room-cleaner/
// Idea: DFS with direction state. Robot API: move(), turnLeft(), turnRight(),
// cleanRoom(). To backtrack we must turn around and move back. Track visited
// cells (relative coords). Abstracted with a mock grid here.
// O(mn).

import java.util.*;

public class RobotRoomCleaner {

    // Mock robot on a grid; -1 = wall
    static class MockRobot {
        int r, c, dir; // dir: 0=up,1=right,2=down,3=left
        int[][] grid;
        MockRobot(int[][] g, int sr, int sc) { grid = g; r = sr; c = sc; }
        boolean move() {
            int nr = r + DR[dir], nc = c + DC[dir];
            if (nr < 0 || nc < 0 || nr >= grid.length || nc >= grid[0].length || grid[nr][nc] == -1)
                return false;
            r = nr; c = nc;
            return true;
        }
        void turnLeft() { dir = (dir + 3) % 4; }
        void turnRight() { dir = (dir + 1) % 4; }
        void cleanRoom() { grid[r][c] = 1; }
    }
    private static final int[] DR = {-1,0,1,0};
    private static final int[] DC = {0,1,0,-1};

    private Set<String> visited = new HashSet<>();

    public void cleanRoom(MockRobot robot) {
        dfs(robot, 0, 0, 0);
    }

    // x,y = logical coords; dir = current facing
    private void dfs(MockRobot robot, int x, int y, int dir) {
        visited.add(x + "," + y);
        robot.cleanRoom();
        // try all 4 directions; dir advances as we turnRight
        for (int i = 0; i < 4; i++) {
            if (robot.move()) {
                int nx = x + DR[dir], ny = y + DC[dir];
                if (!visited.contains(nx + "," + ny)) {
                    dfs(robot, nx, ny, dir);
                }
                // move back: turn around (2 rights) then move, then restore dir
                robot.turnRight();
                robot.turnRight();
                robot.move();
                robot.turnRight();
                robot.turnRight();
            }
            robot.turnRight(); // next direction
            dir = (dir + 1) % 4;
        }
    }

    public static void main(String[] args) {
        RobotRoomCleaner rc = new RobotRoomCleaner();
        int[][] grid = {
            {1,1,-1,1},
            {1,1,1,1},
            {-1,1,1,1},
            {1,1,1,1}
        };
        MockRobot robot = new MockRobot(grid, 0, 0);
        rc.cleanRoom(robot);
        // print cleaned grid
        for (int[] row : grid) System.out.println(Arrays.toString(row));
    }
}
