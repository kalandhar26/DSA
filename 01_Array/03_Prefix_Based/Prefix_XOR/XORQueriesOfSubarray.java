// Problem: XOR Queries of a Subarray (LeetCode 1310)
// Link: https://leetcode.com/problems/xor-queries-of-a-subarray/
// Idea: Prefix XOR array: pre[i+1] = pre[i] ^ arr[i]. Query (l,r) answer =
// pre[r+1] ^ pre[l]. O(n + q) — much faster than per-query XOR.

public class XORQueriesOfSubarray {

    static class TreeXorQuery {
        private final int[] prefix;

        TreeXorQuery(int[] arr) {
            prefix = new int[arr.length + 1];
            for (int i = 0; i < arr.length; i++)
                prefix[i + 1] = prefix[i] ^ arr[i];
        }

        int[] xorQueries(int[][] queries) {
            int[] res = new int[queries.length];
            for (int i = 0; i < queries.length; i++) {
                int l = queries[i][0], r = queries[i][1];
                res[i] = prefix[r + 1] ^ prefix[l];
            }
            return res;
        }
    }

    public static void main(String[] args) {
        TreeXorQuery tq = new TreeXorQuery(new int[]{1, 3, 4, 8});
        int[][] queries = {{0, 1}, {1, 2}, {0, 3}, {3, 3}};
        for (int x : tq.xorQueries(queries)) System.out.print(x + " ");
        System.out.println(); // 2 7 14 8
    }
}
