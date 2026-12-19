// Problem: Distance From Source (Bellman-Ford / DAG shortest paths)
// Link: https://www.geeksforgeeks.org/bellman-ford-algorithm-dp-4/
// Idea: Classic BF: relax ALL edges n-1 times; nth pass detects negative
// cycles. Works on graphs with NEGATIVE weights (unlike Dijkstra).
// O(V*E).

import java.util.*;

public class DistanceFromSource {

    static class Edge {
        int from, to, weight;
        Edge(int f, int t, int w) { from = f; to = t; weight = w; }
    }

    // returns dist[] or throws if negative cycle reachable
    public static int[] bellmanFord(int n, List<Edge> edges, int src) {
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE / 4);
        dist[src] = 0;
        for (int i = 0; i < n - 1; i++) {
            boolean updated = false;
            for (Edge e : edges) {
                if (dist[e.from] + e.weight < dist[e.to]) {
                    dist[e.to] = dist[e.from] + e.weight;
                    updated = true;
                }
            }
            if (!updated) break;
        }
        // nth relaxation -> negative cycle
        for (Edge e : edges) {
            if (dist[e.from] + e.weight < dist[e.to])
                throw new IllegalStateException("Negative cycle detected");
        }
        return dist;
    }

    public static void main(String[] args) {
        List<Edge> edges = Arrays.asList(
            new Edge(0, 1, 4),
            new Edge(0, 2, -1),
            new Edge(1, 2, 3),
            new Edge(1, 3, 8),
            new Edge(2, 3, 7),
            new Edge(2, 4, 5),
            new Edge(3, 4, -3),
            new Edge(4, 1, 2)
        );
        int[] dist = bellmanFord(5, edges, 0);
        System.out.println(Arrays.toString(dist)); // [0, 1, -1, 2, -1]? verify
    }
}
