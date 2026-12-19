// Problem: Subtree Of Another Tree (LeetCode 572)
// Link: https://leetcode.com/problems/subtree-of-another-tree/
// Idea: subRoot is a subtree of root if ANY node in root has a subtree equal
// to subRoot (SameTree check at each node). O(m*n) worst.

public class SubtreeOfAnotherTree {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    public static boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if (root == null) return subRoot == null;
        return isSameTree(root, subRoot)
            || isSubtree(root.left, subRoot)
            || isSubtree(root.right, subRoot);
    }

    static boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null || q == null) return p == q;
        return p.val == q.val
            && isSameTree(p.left, q.left)
            && isSameTree(p.right, q.right);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(4);
        root.right = new TreeNode(5);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(2);
        root.left.right.left = new TreeNode(0);

        TreeNode sub = new TreeNode(4);
        sub.left = new TreeNode(1);
        sub.right = new TreeNode(2);
        sub.right.left = new TreeNode(0);
        System.out.println(isSubtree(root, sub)); // true (or false? 4->1,2->0 vs root 4->1,2->0 yes)

        TreeNode sub2 = new TreeNode(4);
        sub2.left = new TreeNode(1);
        sub2.right = new TreeNode(2);
        System.out.println(isSubtree(root, sub2)); // false
    }
}
