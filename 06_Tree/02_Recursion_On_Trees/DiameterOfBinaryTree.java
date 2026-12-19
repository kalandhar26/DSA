// Problem: Diameter of Binary Tree (LeetCode 543)
// Link: https://leetcode.com/problems/diameter-of-binary-tree/
// Idea: Diameter = max over nodes of (height(left) + height(right)). Each
// recursive call returns the subtree HEIGHT while updating a global best
// diameter. O(n).

public class DiameterOfBinaryTree {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    private int diameter = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        height(root);
        return diameter;
    }

    // returns height of subtree rooted at node
    private int height(TreeNode node) {
        if (node == null) return 0;
        int left = height(node.left);
        int right = height(node.right);
        diameter = Math.max(diameter, left + right);
        return 1 + Math.max(left, right);
    }

    public static void main(String[] args) {
        DiameterOfBinaryTree d = new DiameterOfBinaryTree();
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        System.out.println(d.diameterOfBinaryTree(root)); // 3
    }
}
