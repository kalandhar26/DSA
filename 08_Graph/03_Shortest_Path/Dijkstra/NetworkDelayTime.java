// Problem: Network Delay Time (LeetCode 743)
// Link: https://leetcode.com/problems/network-delay-time/
// Idea: Dijkstra from source over weighted directed graph. Answer = max
// distance to any node; -1 if unreachable. O(E log V).

import java.util.*;

public class NetworkDelayTime {

    public static int networkDelayTime(int[][] times, int n, int k) {
        List<int[]>[] adj = new List[n + 1];
        for (int i = 0; i <= n; i++) adj[i] = new ArrayList<>();
        for (int[] t : times) adj[t[0]].add(new int[]{t[1], t[2]});

        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;
        // min-heap by distance: [dist, node]
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.offer(new int[]{0, k});
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            if (cur[0] > dist[cur[1]]) continue; // stale entry
            for (int[] e : adj[cur[1]]) {
                int nd = cur[0] + e[1];
                if (nd < dist[e[0]]) {
                    dist[e[0]] = nd;
                    pq.offer(new int[]{nd, e[0]});
                }
            }
        }
        int max = 0;
        for (int i = 1; i <= n; i++) {
            if (dist[i] == Integer.MAX_VALUE) return -1;
            max = Math.max(max, dist[i]);
        }
        return max;
    }

    public static void main(String[] args) {
        int[][] times = {{2,1,1},{2,3,1},{3,4,1}};
        System.out.println(networkDelayTime(times, 4, 2)); // 2
        int[][] t2 = {{1,2,1}};
        System.out.println(networkDelayTime(t2, 2, 1)); // 1
        int[][] t3 = {{1,2,1}};
        System.out.println(networkDelayTime(t3, 3, 2)); // -1
    }
}
