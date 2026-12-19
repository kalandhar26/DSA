// Problem: Queue Reconstruction By Height (LeetCode 406)
// Link: https://leetcode.com/problems/queue-reconstruction-by-height/
// Idea: Each person says "k people taller-or-equal before me". Insert in
// order of DESCENDING height; within same height, DESCENDING k. Each insert
// at position k guarantees exactly k taller people precede (already placed).
// O(n^2) with list inserts.

import java.util.*;

public class QueueReconstructionByHeight {

    public static int[][] reconstructQueue(int[][] people) {
        Arrays.sort(people, (a, b) -> {
            if (a[0] != b[0]) return b[0] - a[0];
            return a[1] - b[1]; // same height: smaller k first
        });
        List<int[]> res = new ArrayList<>();
        for (int[] p : people) res.add(p[1], p);
        return res.toArray(new int[0][]);
    }

    public static void main(String[] args) {
        int[][] people = {{7,0},{4,4},{7,1},{5,0},{6,1},{5,2}};
        int[][] res = reconstructQueue(people);
        for (int[] p : res) System.out.println(Arrays.toString(p));
        // [[5,0],[7,0],[5,2],[6,1],[4,4],[7,1]]
    }
}
