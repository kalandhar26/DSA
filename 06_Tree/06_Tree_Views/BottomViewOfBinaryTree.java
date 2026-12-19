// Problem: Bottom View of Binary Tree
// Link: https://practice.geeksforgeeks.org/problems/bottom-view-of-binary-tree/1
// Idea: Same as top view but LAST node at each hd wins — BFS overwrites the
// map entry each time. Print sorted by hd. O(n log n).

import java.util.*;

public class BottomViewOfBinaryTree {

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

    public static List<Integer> bottomView(Node root) {
        Map<Integer, Integer> map = new TreeMap<>();
        Queue<Item> q = new ArrayDeque<>();
        q.offer(new Item(root, 0));
        while (!q.isEmpty()) {
            Item it = q.poll();
            map.put(it.hd, it.node.val); // overwrite -> deepest wins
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
        System.out.println(bottomView(root)); // [2, 4, 5] at hd -1,0,1
    }
}
