// Problem: Distribute Coins in Binary Tree (LeetCode 979)
// Link: https://leetcode.com/problems/distribute-coins-in-binary-tree/
// Idea: Each node needs exactly 1 coin. Post-order returns the coin BALANCE
// of the subtree (total coins - nodes). Abs(balance) coins cross each edge
// -> sum of abs values = moves. O(n).

public class DistributeCoinsInBinaryTree {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    private int moves = 0;

    public int distributeCoins(TreeNode root) {
        dfs(root);
        return moves;
    }

    // returns net coin balance of subtree rooted at node
    private int dfs(TreeNode node) {
        if (node == null) return 0;
        int left = dfs(node.left);
        int right = dfs(node.right);
        int balance = node.val - 1 + left + right;
        moves += Math.abs(left) + Math.abs(right);
        return balance;
    }

    public static void main(String[] args) {
        DistributeCoinsInBinaryTree d = new DistributeCoinsInBinaryTree();
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(0);
        root.left.right = new TreeNode(0);
        root.right = new TreeNode(0);
        root.right.left = new TreeNode(2);
        System.out.println(d.distributeCoins(root)); // 4
    }
}
