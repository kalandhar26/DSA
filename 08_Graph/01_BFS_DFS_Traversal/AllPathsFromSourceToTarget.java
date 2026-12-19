// Problem: All Paths From Source to Target (LeetCode 797)
// Link: https://leetcode.com/problems/all-paths-from-source-to-target/
// Idea: DAG given as adjacency list. DFS from source; when reaching target,
// snapshot the current path. Backtrack on return. O(V+E + paths).

import java.util.*;

public class AllPathsFromSourceToTarget {

    public static List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        path.add(0);
        dfs(graph, 0, graph.length - 1, path, res, new boolean[graph.length]);
        return res;
    }

    private static void dfs(int[][] g, int node, int target,
                            List<Integer> path, List<List<Integer>> res,
                            boolean[] visited) {
        if (node == target) {
            res.add(new ArrayList<>(path));
            return;
        }
        visited[node] = true;
        for (int next : g[node]) {
            if (!visited[next]) {
                path.add(next);
                dfs(g, next, target, path, res, visited);
                path.remove(path.size() - 1);
            }
        }
        visited[node] = false;
    }

    public static void main(String[] args) {
        int[][] g = {{1,2},{3},{3},{}};
        System.out.println(allPathsSourceTarget(g)); // [[0,1,3],[0,2,3]]
    }
}
