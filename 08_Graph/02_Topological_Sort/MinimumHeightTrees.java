// Problem: Minimum Height Trees (LeetCode 310)
// Link: https://leetcode.com/problems/minimum-height-trees/
// Idea: Leaf-stripping (topological BFS): repeatedly remove all current
// leaves; the last 1-2 nodes remaining are the centers = roots of MSTs.
// O(n).

import java.util.*;

public class MinimumHeightTrees {

    public static List<Integer> findMinHeightTrees(int n, int[][] edges) {
        if (n == 1) return Collections.singletonList(0);
        List<Set<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new HashSet<>());
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        // current leaves
        Set<Integer> leaves = new HashSet<>();
        for (int i = 0; i < n; i++)
            if (adj.get(i).size() == 1) leaves.add(i);
        int remaining = n;
        while (remaining > 2) {
            Set<Integer> nextLeaves = new HashSet<>();
            for (int leaf : leaves) {
                for (int nb : adj.get(leaf)) {
                    adj.get(nb).remove(leaf);
                    if (adj.get(nb).size() == 1) nextLeaves.add(nb);
                }
                adj.get(leaf).clear();
                remaining--;
            }
            leaves = nextLeaves;
        }
        return new ArrayList<>(leaves);
    }

    public static void main(String[] args) {
        int[][] edges = {{1,0},{1,2},{1,3}};
        System.out.println(findMinHeightTrees(4, edges)); // [1]
        int[][] edges2 = {{0,1},{1,2}};
        System.out.println(findMinHeightTrees(3, edges2)); // [1]
    }
}
