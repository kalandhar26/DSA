// Problem: Balanced Binary Tree (LeetCode 110)
// Link: https://leetcode.com/problems/balanced-binary-tree/
// Idea: A tree is balanced if heights of left/right subtrees differ by <=1
// at EVERY node. Return -1 to signal "unbalanced" up the recursion.
// O(n).

public class BalancedBinaryTree {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    public static boolean isBalanced(TreeNode root) {
        return height(root) != -1;
    }

    // returns height, or -1 if subtree unbalanced
    static int height(TreeNode node) {
        if (node == null) return 0;
        int left = height(node.left);
        if (left == -1) return -1;
        int right = height(node.right);
        if (right == -1) return -1;
        if (Math.abs(left - right) > 1) return -1;
        return 1 + Math.max(left, right);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);
        System.out.println(isBalanced(root)); // true

        TreeNode bad = new TreeNode(1);
        bad.left = new TreeNode(2);
        bad.left.left = new TreeNode(3);
        bad.left.left.left = new TreeNode(4);
        System.out.println(isBalanced(bad)); // false
    }
}
