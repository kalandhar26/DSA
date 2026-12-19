// Problem: Aggressive Cows (SPOJ AGGRCOW)
// Link: https://www.spoj.com/problems/AGGRCOW/
// Idea: Place c cows in sorted stalls maximizing the minimum distance between
// any two cows. Binary search on the minimum distance D: greedily place cows
// left-to-right keeping >= D apart; feasible if all c placed. O(n log range).

import java.util.Arrays;

public class AggressiveCows {

    public static int aggressiveCows(int[] stalls, int c) {
        Arrays.sort(stalls);
        int lo = 1, hi = stalls[stalls.length - 1] - stalls[0];
        int best = 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (canPlace(stalls, c, mid)) {
                best = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return best;
    }

    static boolean canPlace(int[] stalls, int c, int minDist) {
        int placed = 1, last = stalls[0];
        for (int i = 1; i < stalls.length && placed < c; i++) {
            if (stalls[i] - last >= minDist) {
                placed++;
                last = stalls[i];
            }
        }
        return placed >= c;
    }

    public static void main(String[] args) {
        System.out.println(aggressiveCows(new int[]{1, 2, 4, 8, 9}, 3)); // 3
    }
}
