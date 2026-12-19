// Problem: Course Schedule (cycle detection view)
// Link: https://leetcode.com/problems/course-schedule/
// Idea: Same problem as in Topological_Sort, approached as CYCLE DETECTION:
// a valid course order exists iff the directed prerequisite graph is
// acyclic. 3-color DFS detects back edges = cycles. O(V+E).

import java.util.*;

public class CourseSchedule {

    private List<List<Integer>> adj;
    private int[] state;

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) adj.add(new ArrayList<>());
        for (int[] pre : prerequisites) adj.get(pre[1]).add(pre[0]);
        state = new int[numCourses];
        for (int i = 0; i < numCourses; i++)
            if (state[i] == 0 && dfs(i)) return false; // cycle -> cannot finish
        return true;
    }

    private boolean dfs(int u) {
        state[u] = 1;
        for (int v : adj.get(u)) {
            if (state[v] == 1) return true;
            if (state[v] == 0 && dfs(v)) return true;
        }
        state[u] = 2;
        return false;
    }

    public static void main(String[] args) {
        CourseSchedule c = new CourseSchedule();
        System.out.println(c.canFinish(2, new int[][]{{1,0}}));       // true
        System.out.println(c.canFinish(2, new int[][]{{1,0},{0,1}})); // false
        System.out.println(c.canFinish(3, new int[][]{{1,0},{2,1}})); // true
    }
}
