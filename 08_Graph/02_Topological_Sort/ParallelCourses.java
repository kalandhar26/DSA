// Problem: Parallel Courses (LeetCode 1135 variant / LintCode 616)
// Link: https://www.lintcode.com/problem/616/
// Idea: Min number of SEMESTERS to finish all courses with prerequisites,
// unlimited parallel courses per semester. Kahn's BFS level by level: each
// "wave" of zero-in-degree nodes = one semester. O(V+E).

import java.util.*;

public class ParallelCourses {

    public static int minNumberOfSemesters(int n, int[][] relations) {
        List<List<Integer>> adj = new ArrayList<>();
        int[] inDegree = new int[n + 1];
        for (int i = 0; i <= n; i++) adj.add(new ArrayList<>());
        for (int[] r : relations) {
            adj.get(r[0]).add(r[1]);
            inDegree[r[1]]++;
        }
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 1; i <= n; i++)
            if (inDegree[i] == 0) q.offer(i);
        int semesters = 0, taken = 0;
        while (!q.isEmpty()) {
            int size = q.size();
            semesters++;
            for (int i = 0; i < size; i++) {
                int node = q.poll();
                taken++;
                for (int next : adj.get(node)) {
                    if (--inDegree[next] == 0) q.offer(next);
                }
            }
        }
        return taken == n ? semesters : -1; // -1 if cycle
    }

    public static void main(String[] args) {
        int[][] rel = {{1,2},{2,3},{1,4},{4,3}};
        System.out.println(minNumberOfSemesters(4, rel)); // 3
    }
}
