// Problem: LCA of Binary Tree (LeetCode 236)
// Link: https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/
// Idea: Post-order: if node is p or q return it; if left and right both
// found targets, node is LCA; else propagate whichever side found one.
// O(n).

public class LowestCommonAncestorBinaryTree {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    public static TreeNode lowestCommonAncestor(TreeNode root,
                                                TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) return root;
        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);
        if (left != null && right != null) return root;
        return left != null ? left : right;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(5);
        root.right = new TreeNode(1);
        root.left.left = new TreeNode(6);
        root.left.right = new TreeNode(2);
        root.right.left = new TreeNode(0);
        root.right.right = new TreeNode(8);
        TreeNode p = root.left.left;   // 6
        TreeNode q = root.left.right;  // 2
        System.out.println(lowestCommonAncestor(root, p, q).val); // 5
    }
}
