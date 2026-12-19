// Problem: Powerful Array (SPOJ POWERFUL)
// Link: https://www.spoj.com/problems/POWERFUL/
// Idea: Q queries each add +1 to range [l,r] on a zero array. Final answer =
// sum over positions of value^2. Classic difference array: diff[l]++, diff[r+1]--,
// prefix-sum gives each position's coverage count; square and sum. O(n+q).
// (Contrast: Mo's algorithm isn't needed here — it's for many independent
// range QUERIES, not many range UPDATES. See DistinctValuesQueries.java.)

import java.util.*;

public class PowerfulArray {

    public static long powerfulArray(int n, int[][] ranges) {
        long[] diff = new long[n + 2];
        for (int[] r : ranges) {
            diff[r[0]]++;
            diff[r[1] + 1]--;
        }
        long cur = 0, ans = 0;
        for (int i = 0; i < n; i++) {
            cur += diff[i];
            ans += cur * cur;
        }
        return ans;
    }

    public static void main(String[] args) {
        int n = 5;
        int[][] ranges = {{0,1},{1,3},{2,4},{0,4}};
        // coverage: pos0:2 (r1,r4), pos1:3 (r1,r2,r4), pos2:3, pos3:3, pos4:2 (r3,r4)
        // wait compute: r1[0,1],r2[1,3],r3[2,4],r4[0,4]
        // pos0: r1,r4 =2; pos1: r1,r2,r4=3; pos2: r2,r3,r4=3; pos3: r2,r3,r4=3; pos4: r3,r4=2
        // ans = 4+9+9+9+4 = 35
        System.out.println(powerfulArray(n, ranges)); // 35
    }
}
