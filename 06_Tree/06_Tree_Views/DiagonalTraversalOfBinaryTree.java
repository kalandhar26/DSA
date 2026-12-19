// Problem: Diagonal Traversal of Binary Tree
// Link: https://practice.geeksforgeeks.org/problems/diagonal-traversal-of-binary-tree/1
// Idea: Nodes on the same diagonal share (row - col). Traverse top-to-bottom,
// left-to-right; each node prints itself then its right child on the same
// diagonal, while left child starts a new diagonal. Collect per diagonal.
// O(n).

import java.util.*;

public class DiagonalTraversalOfBinaryTree {

    static class Node {
        int val;
        Node left, right;
        Node(int v) { val = v; }
    }

    public static List<List<Integer>> diagonal(Node root) {
        List<List<Integer>> res = new ArrayList<>();
        if (root == null) return res;
        Queue<Node> q = new ArrayDeque<>();
        q.offer(root);
        while (!q.isEmpty()) {
            int size = q.size();
            List<Integer> diag = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                Node node = q.poll();
                // walk the whole diagonal from this node via right children
                Node cur = node;
                while (cur != null) {
                    diag.add(cur.val);
                    if (cur.left != null) q.offer(cur.left);
                    cur = cur.right;
                }
            }
            res.add(diag);
        }
        return res;
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.right = new Node(6);
        root.left.right.right = new Node(7);
        System.out.println(diagonal(root)); // [[1,3,6],[2,5,7],[4]]
    }
}
