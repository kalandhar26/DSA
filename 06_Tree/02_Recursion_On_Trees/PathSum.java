// Problem: Path Sum (LeetCode 112)
// Link: https://leetcode.com/problems/path-sum/
// Idea: Does a root-to-leaf path sum to target? Recurse subtracting node
// value; at a leaf check sum == 0. O(n).

public class PathSum {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    public static boolean hasPathSum(TreeNode root, int targetSum) {
        if (root == null) return false;
        if (root.left == null && root.right == null)
            return targetSum == root.val;
        return hasPathSum(root.left, targetSum - root.val)
            || hasPathSum(root.right, targetSum - root.val);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(4);
        root.right = new TreeNode(8);
        root.left.left = new TreeNode(11);
        root.left.left.left = new TreeNode(7);
        root.left.left.right = new TreeNode(2);
        root.right.left = new TreeNode(13);
        root.right.right = new TreeNode(4);
        root.right.right.left = new TreeNode(5);
        root.right.right.right = new TreeNode(1);
        System.out.println(hasPathSum(root, 22)); // true
        System.out.println(hasPathSum(root, 26)); // true
        System.out.println(hasPathSum(root, 100)); // false
    }
}
