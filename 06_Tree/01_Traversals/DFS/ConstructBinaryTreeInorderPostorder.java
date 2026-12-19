// Problem: Construct Binary Tree from Inorder & Postorder (LeetCode 106)
// Link: https://leetcode.com/problems/construct-binary-tree-from-inorder-and-postorder-traversal/
// Idea: Postorder's LAST element is the root; find it in inorder to split
// subtrees. Recurse right-then-left consuming postorder from the end.
// O(n).

import java.util.*;

public class ConstructBinaryTreeInorderPostorder {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    private Map<Integer, Integer> inorderIndex;
    private int[] postorder;
    private int postIdx;

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        this.postorder = postorder;
        inorderIndex = new HashMap<>();
        for (int i = 0; i < inorder.length; i++)
            inorderIndex.put(inorder[i], i);
        postIdx = postorder.length - 1;
        return build(0, inorder.length - 1);
    }

    private TreeNode build(int inLeft, int inRight) {
        if (inLeft > inRight) return null;
        TreeNode root = new TreeNode(postorder[postIdx--]);
        int mid = inorderIndex.get(root.val);
        root.right = build(mid + 1, inRight);
        root.left = build(inLeft, mid - 1);
        return root;
    }

    static void print(TreeNode node) {
        if (node == null) {
            System.out.print("null ");
            return;
        }
        System.out.print(node.val + " ");
        print(node.left);
        print(node.right);
    }

    public static void main(String[] args) {
        ConstructBinaryTreeInorderPostorder c =
            new ConstructBinaryTreeInorderPostorder();
        TreeNode root = c.buildTree(new int[]{9, 3, 15, 20, 7},
                                    new int[]{9, 15, 7, 20, 3});
        print(root); // 3 9 20 null null 15 7
    }
}
