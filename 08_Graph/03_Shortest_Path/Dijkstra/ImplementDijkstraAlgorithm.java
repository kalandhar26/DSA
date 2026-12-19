// Problem: Implement Dijkstra's Algorithm (generic weighted graph)
// Link: https://en.wikipedia.org/wiki/Dijkstra%27s_algorithm
// Idea: Classic demo — adjacency list of (neighbor, weight), dist array,
// lazy min-heap. Prints shortest distances from source. O(E log V).

import java.util.*;

public class ImplementDijkstraAlgorithm {

    static class Edge {
        int to, weight;
        Edge(int t, int w) { to = t; weight = w; }
    }

    // returns dist[] from source; graph is 0-indexed adjacency
    public static int[] dijkstra(List<List<Edge>> graph, int source) {
        int n = graph.size();
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[source] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.offer(new int[]{0, source});
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int d = cur[0], u = cur[1];
            if (d > dist[u]) continue;
            for (Edge e : graph.get(u)) {
                int nd = d + e.weight;
                if (nd < dist[e.to]) {
                    dist[e.to] = nd;
                    pq.offer(new int[]{nd, e.to});
                }
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        // graph: 0->1(4), 0->2(1), 1->3(1), 2->1(2), 2->3(5)
        List<List<Edge>> g = new ArrayList<>();
        for (int i = 0; i < 4; i++) g.add(new ArrayList<>());
        g.get(0).add(new Edge(1, 4));
        g.get(0).add(new Edge(2, 1));
        g.get(1).add(new Edge(3, 1));
        g.get(2).add(new Edge(1, 2));
        g.get(2).add(new Edge(3, 5));
        int[] dist = dijkstra(g, 0);
        System.out.println(Arrays.toString(dist)); // [0, 3, 1, 4]
    }
}
