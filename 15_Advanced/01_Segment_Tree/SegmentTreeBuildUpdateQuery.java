// Problem: Segment Tree — build, point update, range query (generic demo)
// Link: https://www.geeksforgeeks.org/segment-tree-set-1-sum-of-given-range/
// Idea: Recursive segment tree storing SUM; demonstrates build O(n),
// update O(log n), query O(log n) with annotated recursion.

import java.util.*;

public class SegmentTreeBuildUpdateQuery {

    private int[] tree;
    private int n;

    public SegmentTreeBuildUpdateQuery(int[] arr) {
        n = arr.length;
        tree = new int[4 * n];
        build(arr, 0, 0, n - 1);
    }

    private void build(int[] arr, int node, int start, int end) {
        if (start == end) {
            tree[node] = arr[start];
            return;
        }
        int mid = (start + end) / 2;
        build(arr, 2 * node + 1, start, mid);
        build(arr, 2 * node + 2, mid + 1, end);
        tree[node] = tree[2 * node + 1] + tree[2 * node + 2];
    }

    public void update(int idx, int val) {
        update(0, 0, n - 1, idx, val);
    }

    private void update(int node, int start, int end, int idx, int val) {
        if (start == end) {
            tree[node] = val;
            return;
        }
        int mid = (start + end) / 2;
        if (idx <= mid) update(2 * node + 1, start, mid, idx, val);
        else update(2 * node + 2, mid + 1, end, idx, val);
        tree[node] = tree[2 * node + 1] + tree[2 * node + 2];
    }

    public int query(int l, int r) {
        return query(0, 0, n - 1, l, r);
    }

    private int query(int node, int start, int end, int l, int r) {
        if (r < start || l > end) return 0;
        if (l <= start && end <= r) return tree[node];
        int mid = (start + end) / 2;
        return query(2 * node + 1, start, mid, l, r)
             + query(2 * node + 2, mid + 1, end, l, r);
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7, 9, 11};
        SegmentTreeBuildUpdateQuery st = new SegmentTreeBuildUpdateQuery(arr);
        System.out.println("Sum [0..5]: " + st.query(0, 5)); // 36
        System.out.println("Sum [1..3]: " + st.query(1, 3)); // 15
        st.update(4, 0); // 9 -> 0
        System.out.println("After update sum [0..5]: " + st.query(0, 5)); // 27
        System.out.println("Sum [3..5]: " + st.query(3, 5)); // 18
    }
}
