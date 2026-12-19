// Problem: Count Good Nodes in Binary Tree (LeetCode 1448)
// Link: https://leetcode.com/problems/count-good-nodes-in-binary-tree/
// Idea: DFS carrying the max value seen on the path from root. A node is
// "good" if its value >= that max; then it becomes the new max for children.
// O(n).

public class CountGoodNodesInBinaryTree {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    public static int goodNodes(TreeNode root) {
        return dfs(root, Integer.MIN_VALUE);
    }

    private static int dfs(TreeNode node, int maxSoFar) {
        if (node == null) return 0;
        int count = node.val >= maxSoFar ? 1 : 0;
        int newMax = Math.max(maxSoFar, node.val);
        return count + dfs(node.left, newMax) + dfs(node.right, newMax);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(1);
        root.left.right = new TreeNode(4);
        root.right = new TreeNode(4);
        root.right.left = new TreeNode(2);
        // good nodes: 3, right-4, its-right-4 -> 3 (1 and 2 are below path max)
        System.out.println(goodNodes(root)); // 3
    }
}
