// Problem: Binary Tree Postorder Traversal (LeetCode 145)
// Link: https://leetcode.com/problems/binary-tree-postorder-traversal/
// Idea: Left, right, root. Trick: do a "reverse preorder" (root, right,
// left) then reverse the result — equivalent to postorder. O(n).

import java.util.*;

public class BinaryTreePostorderTraversal {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    public static List<Integer> postorder(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        if (root == null) return res;
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            res.add(node.val);
            if (node.left != null) stack.push(node.left);
            if (node.right != null) stack.push(node.right);
        }
        Collections.reverse(res);
        return res;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        System.out.println(postorder(root)); // [4, 5, 2, 3, 1]
    }
}
