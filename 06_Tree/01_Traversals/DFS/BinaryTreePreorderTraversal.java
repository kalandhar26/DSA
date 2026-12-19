// Problem: Binary Tree Preorder Traversal (LeetCode 144)
// Link: https://leetcode.com/problems/binary-tree-preorder-traversal/
// Idea: Visit root, then left, then right. Recursive is simplest; iterative
// version uses an explicit stack pushing right-then-left so left pops first.

import java.util.*;

public class BinaryTreePreorderTraversal {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    public static List<Integer> preorder(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        if (root != null) stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            res.add(node.val);
            if (node.right != null) stack.push(node.right);
            if (node.left != null) stack.push(node.left);
        }
        return res;
    }

    public static void main(String[] args) {
        //      1
        //     / \
        //    2   3
        //   / \
        //  4   5
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        System.out.println(preorder(root)); // [1, 2, 4, 5, 3]
    }
}
