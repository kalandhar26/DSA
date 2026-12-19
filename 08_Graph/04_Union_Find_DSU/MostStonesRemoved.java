// Problem: Most Stones Removed (LeetCode 947)
// Link: https://leetcode.com/problems/most-stones-removed/
// Idea: Two stones can be merged if they share a row or column. Stones in the
// same connected component (via shared rows/cols) can be reduced to ONE.
// Answer = n - number_of_components. Union-Find over row/col nodes.
// O(n a).

import java.util.*;

public class MostStonesRemoved {

    public static int removeStones(int[][] stones) {
        // DSU keyed by "rX" / "cY" strings so row and col nodes connect
        Map<String, String> parent = new HashMap<>();
        for (int[] s : stones) {
            union(parent, "r" + s[0], "c" + s[1]);
        }
        // count distinct roots among stone row-nodes
        Set<String> roots = new HashSet<>();
        for (int[] s : stones) roots.add(find(parent, "r" + s[0]));
        return stones.length - roots.size();
    }

    private static String find(Map<String, String> p, String x) {
        p.putIfAbsent(x, x);
        while (!p.get(x).equals(x)) {
            p.put(x, p.get(p.get(x)));
            x = p.get(x);
        }
        return x;
    }

    private static void union(Map<String, String> p, String a, String b) {
        String ra = find(p, a), rb = find(p, b);
        if (!ra.equals(rb)) p.put(ra, rb);
    }

    public static void main(String[] args) {
        int[][] stones = {{0,0},{0,1},{1,0},{1,2},{2,1},{2,2}};
        System.out.println(removeStones(stones)); // 5
        int[][] s2 = {{0,0},{0,2},{1,1}};
        System.out.println(removeStones(s2)); // 2? verify: comp{0,0;0,2}=2stones->1, {1,1}=1 -> total removed 2
    }
}
