// Problem: Insert into a Binary Search Tree (LeetCode 701)
// Link: https://leetcode.com/problems/insert-into-a-binary-search-tree/
// Idea: Walk down: go left if val < node, right if val > node, until a null
// child — attach there. BST stays valid. O(h).

public class InsertIntoBST {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    public static TreeNode insertIntoBST(TreeNode root, int val) {
        if (root == null) return new TreeNode(val);
        if (val < root.val) {
            root.left = insertIntoBST(root.left, val);
        } else {
            root.right = insertIntoBST(root.right, val);
        }
        return root;
    }

    static void inorder(TreeNode n) {
        if (n == null) return;
        inorder(n.left);
        System.out.print(n.val + " ");
        inorder(n.right);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2);
        root.right = new TreeNode(7);
        root.left.left = new TreeNode(3);
        root.left.right = new TreeNode(1);
        insertIntoBST(root, 5);
        inorder(root); // 1 2 3 4 5 7
        System.out.println();
    }
}
