// Problem: Count Pairs With XOR in Range (LeetCode 1803-adjacent / LC 1930)
// Link: https://leetcode.com/problems/number-of-strings-that-are-substrings/ (concept)
// Actually: count pairs (i<j) with low <= (nums[i]^nums[j]) <= high.
// Idea: Offline + XOR trie with COUNT at each node: query counts numbers
// giving XOR in [low,high] via binary trie range counting. O((n+q)*32).
// Demo: counts pairs directly with trie storing counts.

public class CountPairsWithXORInRange {

    static class Node {
        Node[] children = new Node[2];
        int count = 0;
    }

    public static int countPairs(int[] nums, int low, int high) {
        // For teaching: use trie to count efficiently.
        // Insert all numbers; for each num count partners in [low,high].
        // Range count on XOR trie implemented via recursion on bit prefix.
        Node root = new Node();
        for (int num : nums) insert(root, num);
        int pairs = 0;
        // count each pair once: for i<j, query num[j] against numbers inserted
        // before j. Rebuild incrementally.
        root = new Node();
        for (int i = 0; i < nums.length; i++) {
            pairs += queryRange(root, nums[i], low, high);
            insert(root, nums[i]);
        }
        return pairs;
    }

    private static void insert(Node root, int num) {
        Node node = root;
        for (int i = 31; i >= 0; i--) {
            int bit = (num >> i) & 1;
            if (node.children[bit] == null) node.children[bit] = new Node();
            node = node.children[bit];
            node.count++;
        }
    }

    // count stored numbers x with low <= (x ^ num) <= high
    private static int queryRange(Node root, int num, int low, int high) {
        // count x^num <= high minus x^num < low  => countLE(high) - countLE(low-1)
        return countLE(root, num, high) - countLE(root, num, low - 1);
    }

    // count stored x with (x ^ num) <= limit
    private static int countLE(Node root, int num, int limit) {
        if (limit < 0) return 0;
        Node node = root;
        int count = 0;
        for (int i = 31; i >= 0; i--) {
            if (node == null) break;
            int nBit = (num >> i) & 1;
            int lBit = (limit >> i) & 1;
            if (lBit == 1) {
                // x^num bit can be 0 or 1 -> both children allowed
                if (node.children[1 - nBit] != null) count += node.children[1 - nBit].count;
                node = node.children[nBit];
            } else {
                // x^num bit must be 0 -> x bit = nBit
                node = node.children[nBit];
            }
        }
        // all numbers reaching a leaf contribute? Need exact: after 32 bits,
        // node.count = numbers matching prefix exactly? Actually count stored
        // at each node = numbers passing through. At leaf level after loop,
        // if node != null, all nums under it match <= limit prefix => add count.
        if (node != null) count += node.count;
        return count;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3};
        // pairs xor: 1^2=3,1^3=2,2^3=1 -> all in [1,3] => 3 pairs
        System.out.println(countPairs(nums, 1, 3)); // 3
    }
}
