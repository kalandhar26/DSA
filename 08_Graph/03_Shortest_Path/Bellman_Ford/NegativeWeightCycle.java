// Problem: Detect Negative Weight Cycle (Bellman-Ford)
// Link: https://www.geeksforgeeks.org/bellman-ford-algorithm-dp-4/
// Idea: Run n-1 relaxation rounds, then one more — if any edge can still
// relax, a negative cycle is reachable from source. O(V*E).

import java.util.*;

public class NegativeWeightCycle {

    static class Edge {
        int u, v, w;
        Edge(int u, int v, int w) { this.u = u; this.v = v; this.w = w; }
    }

    public static boolean hasNegativeCycle(int n, List<Edge> edges, int src) {
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE / 4);
        dist[src] = 0;
        for (int i = 0; i < n - 1; i++) {
            for (Edge e : edges) {
                if (dist[e.u] + e.w < dist[e.v])
                    dist[e.v] = dist[e.u] + e.w;
            }
        }
        for (Edge e : edges) {
            if (dist[e.u] + e.w < dist[e.v]) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        // no negative cycle
        List<Edge> ok = Arrays.asList(
            new Edge(0,1,1), new Edge(1,2,-1), new Edge(0,2,4)
        );
        System.out.println(hasNegativeCycle(3, ok, 0)); // false
        // negative cycle: 1->2(-2), 2->3(-3), 3->1(6) -> cycle -5? use simpler
        List<Edge> bad = Arrays.asList(
            new Edge(0,1,1), new Edge(1,2,-3), new Edge(2,0,-1)
        );
        System.out.println(hasNegativeCycle(3, bad, 0)); // true (0->1->2->0 = -3)
    }
}
