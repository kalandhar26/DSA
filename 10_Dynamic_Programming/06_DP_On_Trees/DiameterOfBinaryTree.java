// Problem: Diameter of Binary Tree (DP-on-trees version — post-order returns)
// Link: https://leetcode.com/problems/diameter-of-binary-tree/
// Idea: Same as tree version — post-order returns height, updates global
// diameter = left+right at each node. O(n).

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

    private int height(TreeNode node) {
        if (node == null) return 0;
        int l = height(node.left);
        int r = height(node.right);
        diameter = Math.max(diameter, l + r);
        return 1 + Math.max(l, r);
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
