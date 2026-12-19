// Problem: Maximum XOR With Element From Array (LeetCode 1803)
// Link: https://leetcode.com/problems/maximum-xor-with-element-from-array/
// Idea: Offline queries sorted by value; insert numbers <= query.xi into XOR
// trie as we sweep; each query finds max XOR with inserted set. O((n+q)*32).

import java.util.*;

public class MaximumXORWithElementFromArray {

    static class Node {
        Node[] children = new Node[2];
    }

    static class Query {
        int xi, ai, index;
        Query(int xi, int ai, int index) { this.xi = xi; this.ai = ai; this.index = index; }
    }

    public static int[] getMaximumXor(int[] nums, int[] queries) {
        int q = queries.length / 2;
        List<Query> qs = new ArrayList<>();
        for (int i = 0; i < q; i++) qs.add(new Query(queries[2 * i], queries[2 * i + 1], i));
        qs.sort(Comparator.comparingInt(x -> x.xi));
        int[] sortedNums = nums.clone();
        Arrays.sort(sortedNums);
        int[] ans = new int[q];
        Node root = new Node();
        int ptr = 0;
        for (Query query : qs) {
            while (ptr < sortedNums.length && sortedNums[ptr] <= query.xi) {
                insert(root, sortedNums[ptr++]);
            }
            ans[query.index] = queryMax(root, query.ai);
        }
        return ans;
    }

    private static void insert(Node root, int num) {
        Node node = root;
        for (int i = 31; i >= 0; i--) {
            int bit = (num >> i) & 1;
            if (node.children[bit] == null) node.children[bit] = new Node();
            node = node.children[bit];
        }
    }

    private static int queryMax(Node root, int num) {
        Node node = root;
        int max = 0;
        for (int i = 31; i >= 0; i--) {
            int bit = (num >> i) & 1;
            int want = 1 - bit;
            if (node.children[want] != null) {
                max |= (1 << i);
                node = node.children[want];
            } else {
                node = node.children[bit];
            }
            if (node == null) break;
        }
        return max;
    }

    public static void main(String[] args) {
        int[] nums = {3, 7};
        int[] queries = {2, 3, 9, 6, 1, 7}; // pairs: (2,3),(9,6),(1,7)
        System.out.println(Arrays.toString(getMaximumXor(nums, queries))); // [3,14,7] verify
    }
}
