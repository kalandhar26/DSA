// Problem: Encode N-Ary Tree to Binary Tree (LeetCode 431 variant)
// Link: https://leetcode.com/problems/encode-n-ary-tree-to-binary-tree/
// Idea: Represent N-ary node as binary node: left = firstChild,
// right = nextSibling. Encode/decode are mirror images. O(n).

import java.util.*;

public class EncodeNAryTreeToBinaryTree {

    static class Node {
        int val;
        List<Node> children;
        Node(int v) { val = v; children = new ArrayList<>(); }
    }

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    // ---- Encode: left=firstChild, right=nextSibling ----
    public TreeNode encode(Node root) {
        if (root == null) return null;
        TreeNode node = new TreeNode(root.val);
        node.left = encode(root.children.isEmpty() ? null : root.children.get(0));
        node.right = encodeSiblings(root.children, 1);
        return node;
    }

    private TreeNode encodeSiblings(List<Node> children, int i) {
        if (i >= children.size()) return null;
        Node sib = children.get(i);
        TreeNode node = new TreeNode(sib.val);
        node.left = encode(sib.children.isEmpty() ? null : sib.children.get(0));
        node.right = encodeSiblings(children, i + 1);
        return node;
    }

    // ---- Decode: left child list, right sibling chain ----
    public Node decode(TreeNode root) {
        if (root == null) return null;
        Node node = new Node(root.val);
        node.children = decodeChildren(root.left);
        return node;
    }

    private List<Node> decodeChildren(TreeNode firstChild) {
        List<Node> res = new ArrayList<>();
        for (TreeNode cur = firstChild; cur != null; cur = cur.right) {
            Node n = new Node(cur.val);
            n.children = decodeChildren(cur.left);
            res.add(n);
        }
        return res;
    }

    static void printNAry(Node n, String indent) {
        if (n == null) return;
        System.out.println(indent + n.val);
        for (Node c : n.children) printNAry(c, indent + "  ");
    }

    public static void main(String[] args) {
        EncodeNAryTreeToBinaryTree e = new EncodeNAryTreeToBinaryTree();
        Node root = new Node(1);
        Node a = new Node(2), b = new Node(3);
        root.children.addAll(Arrays.asList(a, b));
        a.children.addAll(Arrays.asList(new Node(4), new Node(5)));
        b.children.add(new Node(6));
        TreeNode enc = e.encode(root);
        Node dec = e.decode(enc);
        printNAry(dec, "");
        // 1
        //   2
        //     4
        //     5
        //   3
        //     6
    }
}
