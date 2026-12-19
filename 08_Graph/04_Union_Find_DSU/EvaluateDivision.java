// Problem: Evaluate Division (LeetCode 399)
// Link: https://leetcode.com/problems/evaluate-division/
// Idea: equations a/b=k become weighted directed edges a->b (k) and b->a (1/k).
// Each query a/b is a path-product problem — BFS/DFS multiplying weights along
// path. O(E + Q*(V+E)).

import java.util.*;

public class EvaluateDivision {

    static class Edge {
        String to;
        double weight;
        Edge(String to, double w) { this.to = to; weight = w; }
    }

    public static double[] calcEquation(List<List<String>> equations,
                                        List<Double> values,
                                        List<List<String>> queries) {
        Map<String, List<Edge>> graph = new HashMap<>();
        for (int i = 0; i < equations.size(); i++) {
            String a = equations.get(i).get(0), b = equations.get(i).get(1);
            double k = values.get(i);
            graph.computeIfAbsent(a, x -> new ArrayList<>()).add(new Edge(b, k));
            graph.computeIfAbsent(b, x -> new ArrayList<>()).add(new Edge(a, 1.0 / k));
        }
        double[] res = new double[queries.size()];
        for (int i = 0; i < queries.size(); i++) {
            res[i] = query(graph, queries.get(i).get(0), queries.get(i).get(1));
        }
        return res;
    }

    // BFS from start to target multiplying edge weights
    private static double query(Map<String, List<Edge>> graph, String start, String target) {
        if (!graph.containsKey(start) || !graph.containsKey(target)) return -1.0;
        Queue<String> q = new ArrayDeque<>();
        Map<String, Double> dist = new HashMap<>();
        q.offer(start);
        dist.put(start, 1.0);
        while (!q.isEmpty()) {
            String u = q.poll();
            if (u.equals(target)) return dist.get(u);
            for (Edge e : graph.getOrDefault(u, Collections.emptyList())) {
                if (!dist.containsKey(e.to)) {
                    dist.put(e.to, dist.get(u) * e.weight);
                    q.offer(e.to);
                }
            }
        }
        return -1.0;
    }

    public static void main(String[] args) {
        List<List<String>> eq = Arrays.asList(
            Arrays.asList("a","b"), Arrays.asList("b","c"));
        List<Double> vals = Arrays.asList(2.0, 3.0);
        List<List<String>> queries = Arrays.asList(
            Arrays.asList("a","c"), Arrays.asList("c","a"),
            Arrays.asList("a","e"), Arrays.asList("x","x"));
        double[] res = calcEquation(eq, vals, queries);
        for (double d : res) System.out.print(d + " ");
        System.out.println(); // 6.0 0.1666 -1.0 -1.0
    }
}
