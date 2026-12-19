// Problem: Course Schedule (LeetCode 207)
// Link: https://leetcode.com/problems/course-schedule/
// Idea: Can all courses be finished = does the prerequisite graph have a
// cycle? Topological sort via Kahn's BFS (in-degree) — if we process fewer
// nodes than courses, a cycle exists. O(V+E).

import java.util.*;

public class CourseSchedule {

    public static boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        int[] inDegree = new int[numCourses];
        for (int i = 0; i < numCourses; i++) graph.add(new ArrayList<>());
        for (int[] pre : prerequisites) {
            graph.get(pre[1]).add(pre[0]); // pre[1] must come before pre[0]
            inDegree[pre[0]]++;
        }
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++)
            if (inDegree[i] == 0) q.offer(i);
        int visited = 0;
        while (!q.isEmpty()) {
            int node = q.poll();
            visited++;
            for (int next : graph.get(node)) {
                if (--inDegree[next] == 0) q.offer(next);
            }
        }
        return visited == numCourses;
    }

    public static void main(String[] args) {
        System.out.println(canFinish(2, new int[][]{{1,0}}));       // true
        System.out.println(canFinish(2, new int[][]{{1,0},{0,1}})); // false (cycle)
    }
}
