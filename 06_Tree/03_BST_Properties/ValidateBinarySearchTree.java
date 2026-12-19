// Problem: Validate Binary Search Tree (LeetCode 98)
// Link: https://leetcode.com/problems/validate-binary-search-tree/
// Idea: BST property is about RANGES not just parent-child: every node must
// lie in (minBound, maxBound) inherited from ancestors. Pass bounds down.
// O(n).

public class ValidateBinarySearchTree {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    public static boolean isValidBST(TreeNode root) {
        return validate(root, null, null);
    }

    // bounds are exclusive; null = unbounded
    static boolean validate(TreeNode node, Integer min, Integer max) {
        if (node == null) return true;
        if ((min != null && node.val <= min) || (max != null && node.val >= max))
            return false;
        return validate(node.left, min, node.val)
            && validate(node.right, node.val, max);
    }

    public static void main(String[] args) {
        TreeNode good = new TreeNode(5);
        good.left = new TreeNode(1);
        good.right = new TreeNode(4);
        good.right.left = new TreeNode(3);
        good.right.right = new TreeNode(6);
        System.out.println(isValidBST(good)); // true

        TreeNode bad = new TreeNode(5);
        bad.left = new TreeNode(1);
        bad.right = new TreeNode(4);
        bad.right.left = new TreeNode(6); // 6 > 5 violates right subtree bound
        bad.right.right = new TreeNode(3);
        System.out.println(isValidBST(bad)); // false
    }
}
