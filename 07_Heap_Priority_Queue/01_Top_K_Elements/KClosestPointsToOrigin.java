// Problem: K Closest Points to Origin (LeetCode 973)
// Link: https://leetcode.com/problems/k-closest-points-to-origin/
// Idea: Max-heap of size k ordered by distance DESC (so the farthest is at
// top and gets evicted). Distance = x^2 + y^2 (no sqrt needed).
// O(n log k).

import java.util.*;

public class KClosestPointsToOrigin {

    public static int[][] kClosest(int[][] points, int k) {
        // max-heap by distance
        PriorityQueue<int[]> heap = new PriorityQueue<>(
            (a, b) -> dist(b) - dist(a));
        for (int[] p : points) {
            heap.offer(p);
            if (heap.size() > k) heap.poll();
        }
        int[][] res = new int[heap.size()][];
        for (int i = res.length - 1; i >= 0; i--) res[i] = heap.poll();
        return res;
    }

    private static int dist(int[] p) {
        return p[0] * p[0] + p[1] * p[1];
    }

    public static void main(String[] args) {
        int[][] pts = {{1,3},{-2,2},{5,8},{0,1}};
        int[][] res = kClosest(pts, 2);
        for (int[] p : res) System.out.println(Arrays.toString(p)); // [0,1] [-2,2]
    }
}
