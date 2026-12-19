// Problem: Closest Leaf in Binary Tree (LeetCode 742)
// Link: https://leetcode.com/problems/closest-leaf-in-binary-tree/
// Idea: BFS from target; first leaf reached is the answer. Track parent
// pointers (or visited set) so we can walk back up. O(n).

import java.util.*;

public class ClosestLeafInBinaryTree {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    public static int findClosestLeaf(TreeNode root, TreeNode k) {
        if (k.left == null && k.right == null) return k.val;
        // parent map for upward moves
        Map<TreeNode, TreeNode> parent = new HashMap<>();
        Queue<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        while (!q.isEmpty()) {
            TreeNode node = q.poll();
            if (node.left != null) {
                parent.put(node.left, node);
                q.offer(node.left);
            }
            if (node.right != null) {
                parent.put(node.right, node);
                q.offer(node.right);
            }
        }
        // BFS from k over tree edges (up via parent, down via children)
        Set<TreeNode> visited = new HashSet<>();
        Queue<TreeNode> bfs = new ArrayDeque<>();
        bfs.offer(k);
        visited.add(k);
        while (!bfs.isEmpty()) {
            TreeNode node = bfs.poll();
            if (node.left == null && node.right == null) return node.val;
            TreeNode[] next = {node.left, node.right, parent.get(node)};
            for (TreeNode nb : next) {
                if (nb != null && visited.add(nb)) bfs.offer(nb);
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.left = new TreeNode(6);
        System.out.println(findClosestLeaf(root, root.left.right)); // 4 or 6 -> dist: 5->2->4 =2, 5->2->1->3->6=4 -> 4
    }
}
