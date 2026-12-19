// Problem: Maximum XOR of Two Numbers in an Array — XOR Trie version
// Link: https://leetcode.com/problems/maximum-xor-of-two-numbers/
// Idea: Insert each number into binary trie (MSB first). For each number,
// greedily walk: prefer opposite bit (gives 1 in XOR). Track max. O(32n).

public class MaximumXOROfTwoNumbers {

    static class Node {
        Node[] children = new Node[2];
    }

    private Node root;

    private void insert(int num) {
        Node node = root;
        for (int i = 31; i >= 0; i--) {
            int bit = (num >> i) & 1;
            if (node.children[bit] == null) node.children[bit] = new Node();
            node = node.children[bit];
        }
    }

    private int queryMaxXor(int num) {
        Node node = root;
        int max = 0;
        for (int i = 31; i >= 0; i--) {
            int bit = (num >> i) & 1;
            int want = 1 - bit; // opposite bit -> XOR bit = 1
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

    public static int findMaximumXOR(int[] nums) {
        MaximumXOROfTwoNumbers t = new MaximumXOROfTwoNumbers();
        t.root = new Node();
        int max = 0;
        // insert first, then query each against previously inserted
        for (int num : nums) {
            if (t.root.children[0] != null || t.root.children[1] != null)
                max = Math.max(max, t.queryMaxXor(num));
            t.insert(num);
        }
        return max;
    }

    public static void main(String[] args) {
        System.out.println(findMaximumXOR(new int[]{3,10,5,25,2,8})); // 28
    }
}
