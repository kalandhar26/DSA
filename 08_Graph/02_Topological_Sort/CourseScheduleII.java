// Problem: Course Schedule II (LeetCode 210)
// Link: https://leetcode.com/problems/course-schedule-ii/
// Idea: Same as Course Schedule but return the actual order (one valid
// topological sort) or empty array if a cycle exists. Kahn's algorithm;
// the order nodes leave the queue IS a valid sequence. O(V+E).

import java.util.*;

public class CourseScheduleII {

    public static int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        int[] inDegree = new int[numCourses];
        for (int i = 0; i < numCourses; i++) graph.add(new ArrayList<>());
        for (int[] pre : prerequisites) {
            graph.get(pre[1]).add(pre[0]);
            inDegree[pre[0]]++;
        }
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++)
            if (inDegree[i] == 0) q.offer(i);
        int[] order = new int[numCourses];
        int idx = 0;
        while (!q.isEmpty()) {
            int node = q.poll();
            order[idx++] = node;
            for (int next : graph.get(node)) {
                if (--inDegree[next] == 0) q.offer(next);
            }
        }
        return idx == numCourses ? order : new int[0];
    }

    public static void main(String[] args) {
        int[] order = findOrder(4, new int[][]{{1,0},{2,0},{3,1},{3,2}});
        System.out.println(Arrays.toString(order)); // e.g. [0,1,2,3] in some valid order
    }
}
