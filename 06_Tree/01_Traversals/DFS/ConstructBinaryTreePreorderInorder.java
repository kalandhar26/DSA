// Problem: Construct Binary Tree from Preorder & Inorder (LeetCode 105)
// Link: https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/
// Idea: Preorder's first element is the root; find it in inorder to split
// left/right subtrees. Recurse with index pointers. O(n) with map+pointer.

import java.util.*;

public class ConstructBinaryTreePreorderInorder {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    private Map<Integer, Integer> inorderIndex;
    private int[] preorder;
    private int preIdx;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        this.preorder = preorder;
        inorderIndex = new HashMap<>();
        for (int i = 0; i < inorder.length; i++)
            inorderIndex.put(inorder[i], i);
        preIdx = 0;
        return build(0, inorder.length - 1);
    }

    private TreeNode build(int inLeft, int inRight) {
        if (inLeft > inRight) return null;
        TreeNode root = new TreeNode(preorder[preIdx++]);
        int mid = inorderIndex.get(root.val);
        root.left = build(inLeft, mid - 1);
        root.right = build(mid + 1, inRight);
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
        ConstructBinaryTreePreorderInorder c =
            new ConstructBinaryTreePreorderInorder();
        TreeNode root = c.buildTree(new int[]{3, 9, 20, 15, 7},
                                    new int[]{9, 3, 15, 20, 7});
        print(root); // 3 9 20 15 7 null null null null null null null
    }
}
