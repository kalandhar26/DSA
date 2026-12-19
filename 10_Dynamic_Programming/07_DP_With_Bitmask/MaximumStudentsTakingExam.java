// Problem: Maximum Students Taking Exam (LeetCode 1713)
// Link: https://leetcode.com/problems/maximum-students-taking-exam/
// Idea: Each row's seating = bitmask with no adjacent 1s and no 1 on broken
// (-1) seats. Rows must not conflict: no student directly above/below or
// diagonally. DP: dp[mask] = max students up to current row ending with
// that row's mask. Transition keeps compatible prev masks.
// O(rows * 4^cols).

import java.util.*;

public class MaximumStudentsTakingExam {

    public static int maxStudentsBitmask(int[][] seats) {
        int rows = seats.length, cols = seats[0].length;
        // dp maps row-mask -> max students so far
        Map<Integer, Integer> dp = new HashMap<>();
        dp.put(0, 0); // before row 0: empty mask
        for (int r = 0; r < rows; r++) {
            Map<Integer, Integer> next = new HashMap<>();
            for (int mask = 0; mask < (1 << cols); mask++) {
                if (!validMask(seats[r], mask, cols)) continue;
                int bits = Integer.bitCount(mask);
                for (Map.Entry<Integer, Integer> e : dp.entrySet()) {
                    int pm = e.getKey();
                    // no conflict: mask, pm, pm<<1, pm>>1 must be disjoint
                    if ((mask & pm) == 0 && (mask & (pm << 1)) == 0
                            && (mask & (pm >> 1)) == 0) {
                        next.merge(mask, e.getValue() + bits, Math::max);
                    }
                }
            }
            dp = next;
        }
        int best = 0;
        for (int v : dp.values()) best = Math.max(best, v);
        return best;
    }

    private static boolean validMask(int[] row, int mask, int cols) {
        if ((mask & (mask << 1)) != 0) return false; // adjacent seats
        for (int c = 0; c < cols; c++)
            if (row[c] == -1 && (mask & (1 << c)) != 0) return false;
        return true;
    }

    public static void main(String[] args) {
        int[][] seats = {{1,0,1,0},{0,1,0,1},{1,1,1,1},{1,0,0,0},{0,1,1,1}};
        System.out.println(maxStudentsBitmask(seats)); // 10
        int[][] s2 = {{1,-1,1},{1,1,1},{1,-1,1}};
        System.out.println(maxStudentsBitmask(s2)); // 4
    }
}
