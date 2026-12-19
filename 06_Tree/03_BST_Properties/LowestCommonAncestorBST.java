// Problem: LCA of Binary Search Tree (LeetCode 235)
// Link: https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/
// Idea: BST makes it O(h): if both targets < node go left, both > go right,
// else node IS the LCA. No need to search both subtrees.

public class LowestCommonAncestorBST {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    public static TreeNode lowestCommonAncestor(TreeNode root,
                                                TreeNode p, TreeNode q) {
        while (root != null) {
            if (p.val < root.val && q.val < root.val) {
                root = root.left;
            } else if (p.val > root.val && q.val > root.val) {
                root = root.right;
            } else {
                return root;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(6);
        root.left = new TreeNode(2);
        root.right = new TreeNode(8);
        root.left.left = new TreeNode(0);
        root.left.right = new TreeNode(4);
        root.left.right.left = new TreeNode(3);
        root.left.right.right = new TreeNode(5);
        TreeNode p = root.left.right.left;  // 3
        TreeNode q = root.left.right.right; // 5
        System.out.println(lowestCommonAncestor(root, p, q).val); // 4
    }
}
