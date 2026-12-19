// Problem: Kth Smallest Element in BST (LeetCode 230)
// Link: https://leetcode.com/problems/kth-smallest-element-in-a-bst/
// Idea: Inorder traversal of BST yields sorted order — count nodes visited;
// the k-th visited is the answer. Early exit. O(h + k).

public class KthSmallestElementInBST {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    private int count = 0, result = -1, k;

    public int kthSmallest(TreeNode root, int k) {
        this.k = k;
        inorder(root);
        return result;
    }

    private void inorder(TreeNode node) {
        if (node == null || result != -1) return;
        inorder(node.left);
        if (++count == k) {
            result = node.val;
            return;
        }
        inorder(node.right);
    }

    public static void main(String[] args) {
        KthSmallestElementInBST sol = new KthSmallestElementInBST();
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(3);
        root.right = new TreeNode(6);
        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(4);
        root.right.right = new TreeNode(7);
        root.right.right.left = new TreeNode(9);
        System.out.println(sol.kthSmallest(root, 3)); // 4
    }
}
