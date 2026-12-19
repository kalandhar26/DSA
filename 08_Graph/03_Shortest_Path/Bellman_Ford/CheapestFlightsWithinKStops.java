// Problem: Cheapest Flights Within K Stops — Bellman-Ford variant (LC 787)
// Link: https://leetcode.com/problems/cheapest-flights-within-k-stops/
// Idea: BF relaxation limited to k+1 rounds = paths with at most k stops.
// dist[v] = min cost using <= i edges after round i. O(k*E).

public class CheapestFlightsWithinKStops {

    public static int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int[] dist = new int[n];
        java.util.Arrays.fill(dist, Integer.MAX_VALUE / 4);
        dist[src] = 0;
        for (int i = 0; i <= k; i++) {
            int[] snapshot = dist.clone(); // only relax with <=i edges
            for (int[] f : flights) {
                if (snapshot[f[0]] + f[2] < dist[f[1]]) {
                    dist[f[1]] = snapshot[f[0]] + f[2];
                }
            }
        }
        return dist[dst] >= Integer.MAX_VALUE / 4 ? -1 : dist[dst];
    }

    public static void main(String[] args) {
        int[][] flights = {{0,1,100},{1,2,100},{2,0,100},{1,3,600},{2,3,200}};
        System.out.println(findCheapestPrice(4, flights, 0, 3, 1)); // 700
        System.out.println(findCheapestPrice(4, flights, 0, 3, 2)); // 400
    }
}
