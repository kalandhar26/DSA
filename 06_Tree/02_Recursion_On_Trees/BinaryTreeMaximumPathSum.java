// Problem: Binary Tree Maximum Path Sum (LeetCode 124)
// Link: https://leetcode.com/problems/binary-tree-maximum-path-sum/
// Idea: Each node returns the best DOWNWARD path sum (node + max(0,left)
// + max(0,right)); the best path THROUGH the node = node + max(0,left) +
// max(0,right) also updates global answer. O(n).

public class BinaryTreeMaximumPathSum {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    private int maxSum;

    public int maxPathSum(TreeNode root) {
        maxSum = Integer.MIN_VALUE;
        dfs(root);
        return maxSum;
    }

    // returns best downward path sum starting at node
    private int dfs(TreeNode node) {
        if (node == null) return 0;
        int left = Math.max(0, dfs(node.left));
        int right = Math.max(0, dfs(node.right));
        maxSum = Math.max(maxSum, node.val + left + right);
        return node.val + Math.max(left, right);
    }

    public static void main(String[] args) {
        BinaryTreeMaximumPathSum m = new BinaryTreeMaximumPathSum();
        TreeNode root = new TreeNode(-10);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);
        System.out.println(m.maxPathSum(root)); // 42 (15+20+7)
    }
}
