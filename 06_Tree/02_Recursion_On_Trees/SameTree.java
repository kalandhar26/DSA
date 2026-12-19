// Problem: Same Tree (LeetCode 100)
// Link: https://leetcode.com/problems/same-tree/
// Idea: Two trees identical iff roots equal AND left subtrees identical AND
// right subtrees identical. O(n).

public class SameTree {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    public static boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null || q == null) return p == q;
        return p.val == q.val
            && isSameTree(p.left, q.left)
            && isSameTree(p.right, q.right);
    }

    public static void main(String[] args) {
        TreeNode a = new TreeNode(1);
        a.left = new TreeNode(2);
        a.right = new TreeNode(3);
        TreeNode b = new TreeNode(1);
        b.left = new TreeNode(2);
        b.right = new TreeNode(3);
        TreeNode c = new TreeNode(1);
        c.left = new TreeNode(2);
        c.right = new TreeNode(4);
        System.out.println(isSameTree(a, b)); // true
        System.out.println(isSameTree(a, c)); // false
    }
}
