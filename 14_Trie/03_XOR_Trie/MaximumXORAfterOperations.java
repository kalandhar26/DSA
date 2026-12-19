// Problem: Maximum XOR After Operations (LeetCode 1871 variant)
// Link: https://leetcode.com/problems/maximum-xor-after-operations/ (concept)
// Idea: nums[i] = nums[i] ^ nums[i+1] repeatedly until stable, then find max
// XOR pair. XOR-trie finds max pair in final array. O(n*32).

public class MaximumXORAfterOperations {

    static class Node {
        Node[] children = new Node[2];
    }

    private static int maxXorPair(int[] nums) {
        Node root = new Node();
        int max = 0;
        for (int num : nums) {
            // query before insert
            Node node = root;
            int cur = 0;
            for (int i = 31; i >= 0; i--) {
                int bit = (num >> i) & 1;
                int want = 1 - bit;
                if (node.children[want] != null) {
                    cur |= (1 << i);
                    node = node.children[want];
                } else {
                    node = node.children[bit];
                }
                if (node == null) break;
            }
            max = Math.max(max, cur);
            // insert
            node = root;
            for (int i = 31; i >= 0; i--) {
                int bit = (num >> i) & 1;
                if (node.children[bit] == null) node.children[bit] = new Node();
                node = node.children[bit];
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[] nums = {8,1,2,12};
        // reduce: nums[i] ^= nums[i+1] repeatedly until nums[last]=0
        int[] a = nums.clone();
        for (int i = 0; i < a.length - 1; i++) {
            int x = a[i];
            for (int j = i + 1; j < a.length; j++) x ^= a[j];
            a[i] = x;
        }
        System.out.println(maxXorPair(a)); // verify
    }
}
