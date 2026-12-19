// Problem: Top View of Binary Tree
// Link: https://practice.geeksforgeeks.org/problems/top-view-of-binary-tree/1
// Idea: Top view = first node seen at each horizontal distance (hd) in a
// level-order/BFS traversal. Track hd; keep first value per hd, then print
// sorted by hd. O(n log n).

import java.util.*;

public class TopViewOfBinaryTree {

    static class Node {
        int val;
        Node left, right;
        Node(int v) { val = v; }
    }

    static class Item {
        Node node;
        int hd;
        Item(Node n, int h) { node = n; hd = h; }
    }

    public static List<Integer> topView(Node root) {
        Map<Integer, Integer> map = new TreeMap<>(); // hd -> val, sorted
        Queue<Item> q = new ArrayDeque<>();
        q.offer(new Item(root, 0));
        while (!q.isEmpty()) {
            Item it = q.poll();
            // first visit at this hd wins (BFS order)
            map.putIfAbsent(it.hd, it.node.val);
            if (it.node.left != null) q.offer(new Item(it.node.left, it.hd - 1));
            if (it.node.right != null) q.offer(new Item(it.node.right, it.hd + 1));
        }
        return new ArrayList<>(map.values());
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.right = new Node(4);
        root.right.left = new Node(5);
        System.out.println(topView(root)); // [2, 1, 3] -> hd -1,0,1
    }
}
