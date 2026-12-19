// Problem: Boundary Traversal of Binary Tree (LeetCode 545)
// Link: https://leetcode.com/problems/binary-tree-boundary-traversal/
// Idea: Result = root + left boundary (top-down, no leaves) + leaves
// (left-to-right) + right boundary (bottom-up, no leaves). Helper checks
// if a node has any child (non-leaf).
// O(n).

import java.util.*;

public class BoundaryTraversalOfBinaryTree {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    public static List<Integer> boundaryOfBinaryTree(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        if (root == null) return res;
        res.add(root.val);
        // left boundary: go left, print non-leaf nodes top-down
        TreeNode cur = root.left;
        while (cur != null) {
            if (!isLeaf(cur)) res.add(cur.val);
            cur = (cur.left != null) ? cur.left : cur.right;
        }
        // leaves left-to-right (skip root if it's a leaf)
        collectLeaves(root.left, res);
        collectLeaves(root.right, res);
        // right boundary: go right, collect then reverse (bottom-up)
        List<Integer> right = new ArrayList<>();
        cur = root.right;
        while (cur != null) {
            if (!isLeaf(cur)) right.add(cur.val);
            cur = (cur.right != null) ? cur.right : cur.left;
        }
        for (int i = right.size() - 1; i >= 0; i--) res.add(right.get(i));
        return res;
    }

    static boolean isLeaf(TreeNode n) {
        return n.left == null && n.right == null;
    }

    static void collectLeaves(TreeNode node, List<Integer> res) {
        if (node == null) return;
        if (isLeaf(node)) {
            res.add(node.val);
            return;
        }
        collectLeaves(node.left, res);
        collectLeaves(node.right, res);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);
        System.out.println(boundaryOfBinaryTree(root)); // [1,2,4,5,6,7,3]
    }
}
