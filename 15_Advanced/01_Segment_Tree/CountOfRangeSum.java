// Problem: Count of Range Sum (LeetCode 327)
// Link: https://leetcode.com/problems/count-of-range-sum/
// Idea: Offline — sort prefix sums; for each prefix sum P[i], count prior
// prefix sums in [P[i]-upper, P[i]-lower] via merge-sort-based "count less
// than" on a Fenwick/segment tree over compressed coordinates. O(n log n).

import java.util.*;

public class CountOfRangeSum {

    public static int countRangeSum(int[] nums, int lower, int upper) {
        int n = nums.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) prefix[i + 1] = prefix[i] + nums[i];
        // compress all prefix sums
        long[] sorted = prefix.clone();
        Arrays.sort(sorted);
        int size = sorted.length;
        // Fenwick tree over compressed indices
        Fenwick bit = new Fenwick(size);
        int count = 0;
        for (int i = 0; i <= n; i++) {
            long hi = prefix[i] - lower, lo = prefix[i] - upper;
            // count prefix[j] (j<i) with lo <= prefix[j] <= hi
            int r = upperBound(sorted, hi) - 1;   // last index with value <= hi
            int l = lowerBound(sorted, lo) - 1;   // last index with value < lo
            if (r >= 0) count += bit.sum(r);
            if (l >= 0) count -= bit.sum(l);
            // insert current prefix
            int idx = Arrays.binarySearch(sorted, prefix[i]);
            bit.add(idx, 1);
        }
        return count;
    }

    private static int lowerBound(long[] a, long v) {
        int lo = 0, hi = a.length;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (a[mid] < v) lo = mid + 1; else hi = mid;
        }
        return lo;
    }

    private static int upperBound(long[] a, long v) {
        int lo = 0, hi = a.length;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (a[mid] <= v) lo = mid + 1; else hi = mid;
        }
        return lo;
    }

    static class Fenwick {
        int[] bit;
        Fenwick(int n) { bit = new int[n + 1]; }
        void add(int i, int d) { for (i++; i < bit.length; i += i & -i) bit[i] += d; }
        int sum(int i) { int s = 0; for (i++; i > 0; i -= i & -i) s += bit[i]; return s; }
    }

    public static void main(String[] args) {
        System.out.println(countRangeSum(new int[]{1,-2,3,-4,5}, -1, 2)); // verify
        System.out.println(countRangeSum(new int[]{-2,5,-1}, -2, 3));     // 3
    }
}
