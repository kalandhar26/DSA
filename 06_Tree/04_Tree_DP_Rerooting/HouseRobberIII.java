// Problem: House Robber III (LeetCode 337)
// Link: https://leetcode.com/problems/house-robber-iii/
// Idea: Tree version of House Robber. For each node return two values:
// rob = node.val + sum of children's "don't rob" values;
// skip = sum of children's max(rob, skip). O(n).

public class HouseRobberIII {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    public static int rob(TreeNode root) {
        int[] res = dfs(root);
        return Math.max(res[0], res[1]);
    }

    // returns [robThisNode, skipThisNode]
    static int[] dfs(TreeNode node) {
        if (node == null) return new int[]{0, 0};
        int[] l = dfs(node.left);
        int[] r = dfs(node.right);
        int rob = node.val + l[1] + r[1];
        int skip = Math.max(l[0], l[1]) + Math.max(r[0], r[1]);
        return new int[]{rob, skip};
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(3);
        root.left.right = new TreeNode(1);
        root.right.right = new TreeNode(1);
        System.out.println(rob(root)); // 7
    }
}
