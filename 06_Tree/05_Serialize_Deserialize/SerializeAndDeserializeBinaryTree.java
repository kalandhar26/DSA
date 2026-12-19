// Problem: Serialize and Deserialize Binary Tree (LeetCode 297)
// Link: https://leetcode.com/problems/serialize-and-deserialize-binary-tree/
// Idea: Level-order (BFS) serialize with "N" for nulls. Deserialize by
// polling nodes level by level, attaching children from the queue. O(n).

import java.util.*;

public class SerializeAndDeserializeBinaryTree {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        // LinkedList allows nulls — ArrayDeque rejects them
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while (!q.isEmpty()) {
            TreeNode node = q.poll();
            if (node == null) {
                sb.append("N,");
            } else {
                sb.append(node.val).append(",");
                q.offer(node.left);
                q.offer(node.right);
            }
        }
        return sb.toString();
    }

    public TreeNode deserialize(String data) {
        if (data.isEmpty()) return null;
        Queue<String> vals = new ArrayDeque<>(Arrays.asList(data.split(",")));
        Queue<TreeNode> nodes = new ArrayDeque<>();
        TreeNode root = createNode(vals.poll());
        if (root == null) return null;
        nodes.offer(root);
        while (!nodes.isEmpty()) {
            TreeNode node = nodes.poll();
            node.left = createNode(vals.poll());
            node.right = createNode(vals.poll());
            if (node.left != null) nodes.offer(node.left);
            if (node.right != null) nodes.offer(node.right);
        }
        return root;
    }

    private TreeNode createNode(String s) {
        return (s == null || s.equals("N")) ? null : new TreeNode(Integer.parseInt(s));
    }

    static void inorder(TreeNode n) {
        if (n == null) return;
        inorder(n.left);
        System.out.print(n.val + " ");
        inorder(n.right);
    }

    public static void main(String[] args) {
        SerializeAndDeserializeBinaryTree s = new SerializeAndDeserializeBinaryTree();
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        String data = s.serialize(root);
        System.out.println(data); // 1,2,3,4,5,N,N,N,N,
        TreeNode copy = s.deserialize(data);
        inorder(copy); // 4 2 5 1 3
        System.out.println();
    }
}
