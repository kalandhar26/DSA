// Problem: Count of Smaller Numbers After Self (LeetCode 315)
// Link: https://leetcode.com/problems/count-of-smaller-numbers-after-self/
// Idea: Process right-to-left; for each nums[i], count how many already-
// seen (to the right) values are smaller via Fenwick over compressed coords.
// Fenwick stores frequencies. O(n log n).

import java.util.*;

public class CountOfSmallerNumbersAfterSelf {

    static class Fenwick {
        int[] bit;
        Fenwick(int n) { bit = new int[n + 1]; }
        void add(int i, int d) { for (i++; i < bit.length; i += i & -i) bit[i] += d; }
        int sum(int i) { int s = 0; for (i++; i > 0; i -= i & -i) s += bit[i]; return s; }
    }

    public static int[] countSmaller(int[] nums) {
        int n = nums.length;
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        // rank = index of first occurrence of value in sorted (1-based, unique ranks per value ok since we count < value)
        Map<Integer, Integer> rankMap = new HashMap<>();
        int r = 0;
        for (int v : sorted) if (!rankMap.containsKey(v)) rankMap.put(v, ++r);
        int[] rank = new int[n];
        for (int i = 0; i < n; i++) rank[i] = rankMap.get(nums[i]);

        Fenwick bit = new Fenwick(r);
        int[] res = new int[n];
        int total = 0;
        for (int i = n - 1; i >= 0; i--) {
            // count seen values (to the right) with rank < rank[i]
            res[i] = bit.sum(rank[i] - 1);
            bit.add(rank[i], 1);
            total++;
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(countSmaller(new int[]{5,2,6,1}))); // [2,1,1,0]
        System.out.println(Arrays.toString(countSmaller(new int[]{-1})));     // [0]
    }
}
