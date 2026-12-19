// Problem: Find Bottom Left Tree Value (LeetCode 513)
// Link: https://leetcode.com/problems/find-bottom-left-tree-value/
// Idea: BFS level by level — the FIRST node of the LAST level is the answer.
// Track depth; update result whenever a new deeper level starts. O(n).

import java.util.*;

public class FindBottomLeftTreeValue {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    public static int findValue(TreeNode root) {
        Queue<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        int result = root.val, depth = 0, curDepth = 0;
        while (!q.isEmpty()) {
            int size = q.size();
            curDepth++;
            for (int i = 0; i < size; i++) {
                TreeNode node = q.poll();
                if (i == 0 && curDepth > depth) {
                    depth = curDepth;
                    result = node.val;
                }
                if (node.left != null) q.offer(node.left);
                if (node.right != null) q.offer(node.right);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(2);
        root.left = new TreeNode(1);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.right.right = new TreeNode(5);
        System.out.println(findValue(root)); // 4
    }
}
