// Problem: Distinct Values Queries (DQUERY — SPOJ)
// Link: https://www.spoj.com/problems/DQUERY/
// Idea: Mo's algorithm — maintain freq[] of values in current window;
// `distinct` counter increments when freq goes 0->1, decrements 1->0.
// Sort queries by (l/block, r). O((n+q)√n). Classic intro to Mo's.

import java.util.*;

public class DistinctValuesQueries {

    public static int[] dquery(int[] arr, int[][] queries) {
        int n = arr.length, q = queries.length;
        int block = (int) Math.sqrt(n) + 1;
        // compress values to small range for freq array
        int[] sorted = arr.clone();
        Arrays.sort(sorted);
        Map<Integer, Integer> comp = new HashMap<>();
        int m = 0;
        for (int v : sorted) if (!comp.containsKey(v)) comp.put(v, m++);
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = comp.get(arr[i]);

        Integer[] order = new Integer[q];
        for (int i = 0; i < q; i++) order[i] = i;
        Arrays.sort(order, (x, y) -> {
            int bx = queries[x][0] / block, by = queries[y][0] / block;
            if (bx != by) return bx - by;
            return queries[x][1] - queries[y][1];
        });

        int[] freq = new int[m];
        int[] res = new int[q];
        int curL = 0, curR = -1, distinct = 0;

        for (int idx : order) {
            int L = queries[idx][0], R = queries[idx][1];
            while (curR < R) { if (freq[a[++curR]]++ == 0) distinct++; }
            while (curL > L) { if (freq[a[--curL]]++ == 0) distinct++; }
            while (curR > R) { if (--freq[a[curR--]] == 0) distinct--; }
            while (curL < L) { if (--freq[a[curL++]] == 0) distinct--; }
            res[idx] = distinct;
        }
        return res;
    }

    public static void main(String[] args) {
        int[] arr = {1, 1, 3, 1, 2, 1, 4, 2, 5};
        int[][] queries = {{0, 4}, {1, 3}, {2, 7}, {0, 8}};
        System.out.println(Arrays.toString(dquery(arr, queries))); // [3, 2, 4, 5]
    }
}
