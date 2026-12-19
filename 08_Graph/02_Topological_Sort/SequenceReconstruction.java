// Problem: Sequence Reconstruction (LeetCode 444)
// Link: https://leetcode.com/problems/sequence-reconstruction/
// Idea: Check if `original` is the ONLY topological order consistent with
// prerequisites. Conditions: (1) topo sort yields exactly `original`;
// (2) consecutive elements in original must have a prerequisite edge —
// i.e., when processing in order, each next node must be the ONLY node with
// in-degree 0 at that step. O(V+E).

import java.util.*;

public class SequenceReconstruction {

    public static boolean sequenceReconstruction(int[] original, int[][] seqs) {
        int n = original.length;
        List<Set<Integer>> adj = new ArrayList<>();
        int[] inDegree = new int[n + 1];
        for (int i = 0; i <= n; i++) adj.add(new HashSet<>());
        for (int[] seq : seqs) {
            for (int i = 0; i < seq.length - 1; i++) {
                if (adj.get(seq[i]).add(seq[i + 1])) inDegree[seq[i + 1]]++;
            }
        }
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 1; i <= n; i++)
            if (inDegree[i] == 0) q.offer(i);
        int idx = 0;
        while (!q.isEmpty()) {
            if (q.size() != 1) return false; // multiple choices -> not unique
            int node = q.poll();
            if (node != original[idx++]) return false;
            for (int next : adj.get(node)) {
                if (--inDegree[next] == 0) q.offer(next);
            }
        }
        return idx == n;
    }

    public static void main(String[] args) {
        int[] orig = {1,2,3};
        int[][] seqs = {{1,2},{1,3},{2,3}};
        System.out.println(sequenceReconstruction(orig, seqs)); // true
        int[][] seqs2 = {{1,2}};
        System.out.println(sequenceReconstruction(orig, seqs2)); // false
    }
}
