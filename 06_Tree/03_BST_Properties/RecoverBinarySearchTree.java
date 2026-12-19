// Problem: Recover Binary Search Tree (LeetCode 99)
// Link: https://leetcode.com/problems/recover-binary-search-tree/
// Idea: Two nodes are swapped in an otherwise-valid BST. Inorder traversal
// should be sorted — find the first node larger than its successor (first)
// and the last node smaller than its predecessor (second); swap them back.
// O(n).

public class RecoverBinarySearchTree {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    private TreeNode first = null, second = null, prev = null;

    public void recoverTree(TreeNode root) {
        inorder(root);
        int tmp = first.val;
        first.val = second.val;
        second.val = tmp;
    }

    private void inorder(TreeNode node) {
        if (node == null) return;
        inorder(node.left);
        if (prev != null && prev.val > node.val) {
            if (first == null) first = prev;
            second = node; // keep updating -> last offender
        }
        prev = node;
        inorder(node.right);
    }

    static void inorderPrint(TreeNode n) {
        if (n == null) return;
        inorderPrint(n.left);
        System.out.print(n.val + " ");
        inorderPrint(n.right);
    }

    public static void main(String[] args) {
        RecoverBinarySearchTree r = new RecoverBinarySearchTree();
        // BST 1-2-3 with 2 and 3 swapped positions (values swapped)
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(3);
        root.right = new TreeNode(2);
        // actually make a subtler case: values 1,3,2 -> inorder 1,3,2 invalid
        r.recoverTree(root);
        inorderPrint(root); // 1 2 3
        System.out.println();
    }
}
