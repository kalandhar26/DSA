// Problem: Falling Squares (LeetCode 699)
// Link: https://leetcode.com/problems/falling-squares/
// Idea: Squares fall one at a time; each lands on the highest top among
// squares overlapping its x-interval. Track placed intervals; query max top
// in [left, right) via segment tree over compressed x-coordinates.
// O(n log n).

import java.util.*;

public class FallingSquares {

    public static List<Integer> fallingSquares(int[][] positions) {
        int n = positions.length;
        // compress x coordinates
        TreeSet<Integer> xs = new TreeSet<>();
        for (int[] p : positions) {
            xs.add(p[0]);
            xs.add(p[0] + p[1]);
        }
        List<Integer> coords = new ArrayList<>(xs);
        int m = coords.size();
        int[] x = coords.stream().mapToInt(Integer::intValue).toArray();

        // segment tree storing max height over coordinate intervals
        int[] seg = new int[4 * m];
        List<Integer> result = new ArrayList<>();
        int maxHeight = 0;

        for (int[] pos : positions) {
            int left = pos[0], size = pos[1];
            int right = left + size;
            int l = Arrays.binarySearch(x, left);
            int r = Arrays.binarySearch(x, right) - 1; // inclusive coord index
            // query max in [l, r]
            int base = query(seg, 1, 0, m - 1, l, r);
            int newTop = base + size;
            update(seg, 1, 0, m - 1, l, r, newTop);
            maxHeight = Math.max(maxHeight, newTop);
            result.add(maxHeight);
        }
        return result;
    }

    private static int query(int[] seg, int node, int l, int r, int ql, int qr) {
        if (qr < l || r < ql) return 0;
        if (ql <= l && r <= qr) return seg[node];
        int mid = (l + r) / 2;
        return Math.max(query(seg, 2 * node + 1, l, mid, ql, qr),
                        query(seg, 2 * node + 2, mid + 1, r, ql, qr));
    }

    private static void update(int[] seg, int node, int l, int r, int ql, int qr, int val) {
        if (qr < l || r < ql) return;
        if (ql <= l && r <= qr) { seg[node] = val; return; }
        int mid = (l + r) / 2;
        update(seg, 2 * node + 1, l, mid, ql, qr, val);
        update(seg, 2 * node + 2, mid + 1, r, ql, qr, val);
        seg[node] = Math.max(seg[2 * node + 1], seg[2 * node + 2]);
    }

    public static void main(String[] args) {
        int[][] pos = {{1,2},{4,2},{6,3}};
        System.out.println(fallingSquares(pos)); // [2,4,7]
    }
}
