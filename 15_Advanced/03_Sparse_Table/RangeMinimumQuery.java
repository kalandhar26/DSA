// Problem: Range Minimum Query (Sparse Table)
// Link: https://www.geeksforgeeks.org/range-minimum-query/
// Idea: Precompute st[k][i] = min over [i, i+2^k). Query [l,r]: k=floor(log2(len)),
// answer = min(st[k][l], st[k][r-2^k+1]). O(1) query, O(n log n) build.
// Works because min is idempotent.

public class RangeMinimumQuery {

    private int[][] st;
    private int[] log;

    public RangeMinimumQuery(int[] nums) {
        int n = nums.length;
        int K = 31 - Integer.numberOfLeadingZeros(n);
        st = new int[K + 1][n];
        log = new int[n + 1];
        for (int i = 0; i < n; i++) st[0][i] = nums[i];
        for (int i = 2; i <= n; i++) log[i] = log[i / 2] + 1;
        for (int k = 1; k <= K; k++)
            for (int i = 0; i + (1 << k) <= n; i++)
                st[k][i] = Math.min(st[k - 1][i], st[k - 1][i + (1 << (k - 1))]);
    }

    public int query(int l, int r) {
        int k = log[r - l + 1];
        return Math.min(st[k][l], st[k][r - (1 << k) + 1]);
    }

    public static void main(String[] args) {
        int[] nums = {2, 1, 5, 3, 4, 7, 6, 8};
        RangeMinimumQuery rmq = new RangeMinimumQuery(nums);
        System.out.println(rmq.query(1, 4)); // 1
        System.out.println(rmq.query(0, 7)); // 1
        System.out.println(rmq.query(3, 6)); // 3
    }
}
