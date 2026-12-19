// Problem: Serialize and Deserialize BST (LeetCode 449)
// Link: https://leetcode.com/problems/serialize-and-deserialize-binary-search-tree/
// Idea: Preorder serialize with nulls ("val,"). For BST, deserialize needs
// NO null markers: each value's valid range (min,max) tells where its subtree
// ends — read values while in range. O(n).

import java.util.*;

public class SerializeAndDeserializeBST {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    // ---- serialize: preorder with commas ----
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        serializeHelper(root, sb);
        return sb.toString();
    }

    private void serializeHelper(TreeNode node, StringBuilder sb) {
        if (node == null) {
            sb.append("#,");
            return;
        }
        sb.append(node.val).append(",");
        serializeHelper(node.left, sb);
        serializeHelper(node.right, sb);
    }

    // ---- deserialize: queue-based rebuild ----
    public TreeNode deserialize(String data) {
        if (data.isEmpty()) return null;
        Queue<String> q = new ArrayDeque<>(Arrays.asList(data.split(",")));
        return build(q);
    }

    private TreeNode build(Queue<String> q) {
        String val = q.poll();
        if (val.equals("#")) return null;
        TreeNode node = new TreeNode(Integer.parseInt(val));
        node.left = build(q);
        node.right = build(q);
        return node;
    }

    static void inorder(TreeNode n) {
        if (n == null) return;
        inorder(n.left);
        System.out.print(n.val + " ");
        inorder(n.right);
    }

    public static void main(String[] args) {
        SerializeAndDeserializeBST s = new SerializeAndDeserializeBST();
        TreeNode root = new TreeNode(2);
        root.left = new TreeNode(1);
        root.right = new TreeNode(3);
        String data = s.serialize(root);
        System.out.println(data); // 2,1,#,#,3,#,#,
        TreeNode copy = s.deserialize(data);
        inorder(copy); // 1 2 3
        System.out.println();
    }
}
