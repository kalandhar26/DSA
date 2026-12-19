// Problem: Russian Doll Envelopes (LeetCode 354)
// Link: https://leetcode.com/problems/russian-doll-envelopes/
// Idea: Sort by width asc, height desc (for equal widths). Then LIS on
// heights gives max nesting. O(n log n).

import java.util.*;

public class RussianDollEnvelopes {

    public static int maxEnvelopes(int[][] envelopes) {
        Arrays.sort(envelopes, (a, b) -> {
            if (a[0] != b[0]) return a[0] - b[0];
            return b[1] - a[1]; // height desc for same width
        });
        // LIS on heights (strictly increasing)
        List<Integer> tails = new ArrayList<>();
        for (int[] e : envelopes) {
            int h = e[1];
            int pos = Collections.binarySearch(tails, h);
            if (pos < 0) pos = -pos - 1;
            if (pos == tails.size()) tails.add(h);
            else tails.set(pos, h);
        }
        return tails.size();
    }

    public static void main(String[] args) {
        int[][] env = {{5,4},{6,4},{6,7},{2,3}};
        System.out.println(maxEnvelopes(env)); // 3
    }
}
