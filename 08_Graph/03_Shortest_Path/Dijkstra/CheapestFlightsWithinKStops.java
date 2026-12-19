// Problem: Cheapest Flights Within K Stops (LeetCode 787)
// Link: https://leetcode.com/problems/cheapest-flights-within-k-stops/
// Idea: "Shortest path with at most K edges" — Dijkstra state must include
// stops used: dist[node][stops]. Min-heap by cost. O(K * E log V).

import java.util.*;

public class CheapestFlightsWithinKStops {

    static class State {
        int cost, node, stops;
        State(int c, int n, int s) { cost = c; node = n; stops = s; }
    }

    public static int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        List<int[]>[] adj = new List[n];
        for (int i = 0; i < n; i++) adj[i] = new ArrayList<>();
        for (int[] f : flights) adj[f[0]].add(new int[]{f[1], f[2]});

        // dist[node][stops] = min cost reaching node with exactly<=stops used
        int[][] dist = new int[n][k + 2];
        for (int[] row : dist) Arrays.fill(row, Integer.MAX_VALUE);
        dist[src][0] = 0;

        PriorityQueue<State> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a.cost));
        pq.offer(new State(0, src, 0));
        while (!pq.isEmpty()) {
            State cur = pq.poll();
            if (cur.node == dst) return cur.cost;
            if (cur.cost > dist[cur.node][cur.stops]) continue;
            if (cur.stops > k) continue;
            for (int[] e : adj[cur.node]) {
                int ncost = cur.cost + e[1];
                int ns = cur.stops + 1;
                if (ncost < dist[e[0]][ns]) {
                    dist[e[0]][ns] = ncost;
                    pq.offer(new State(ncost, e[0], ns));
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[][] flights = {{0,1,100},{1,2,100},{2,0,100},{1,3,600},{2,3,200}};
        System.out.println(findCheapestPrice(4, flights, 0, 3, 1)); // 700
        int[][] f2 = {{0,1,100},{1,2,100},{2,0,100},{1,3,600},{2,3,200}};
        System.out.println(findCheapestPrice(4, f2, 0, 3, 2)); // 400
    }
}
