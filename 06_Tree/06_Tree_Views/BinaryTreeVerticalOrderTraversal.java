// Problem: Binary Tree Vertical Order Traversal (LeetCode 314)
// Link: https://leetcode.com/problems/binary-tree-vertical-order-traversal/
// Idea: Group nodes by column (hd). Within a column, order by row (depth);
// ties broken top-to-bottom then left-to-right — BFS naturally gives
// top-to-bottom, and we sort each column by (depth, insertion order).
// O(n log n).

import java.util.*;

public class BinaryTreeVerticalOrderTraversal {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    static class Item {
        TreeNode node;
        int col, row;
        Item(TreeNode n, int c, int r) { node = n; col = c; row = r; }
    }

    public static List<List<Integer>> verticalOrder(TreeNode root) {
        Map<Integer, List<int[]>> cols = new TreeMap<>(); // col -> (row,val) pairs
        // store as list of [row, val]
        Map<Integer, List<int[]>> colMap = new TreeMap<>();
        Queue<Item> q = new ArrayDeque<>();
        q.offer(new Item(root, 0, 0));
        while (!q.isEmpty()) {
            Item it = q.poll();
            colMap.computeIfAbsent(it.col, k -> new ArrayList<>())
                  .add(new int[]{it.row, it.node.val});
            if (it.node.left != null)
                q.offer(new Item(it.node.left, it.col - 1, it.row + 1));
            if (it.node.right != null)
                q.offer(new Item(it.node.right, it.col + 1, it.row + 1));
        }
        List<List<Integer>> res = new ArrayList<>();
        for (List<int[]> list : colMap.values()) {
            list.sort(Comparator.comparingInt(a -> a[0])); // by row
            List<Integer> col = new ArrayList<>();
            for (int[] p : list) col.add(p[1]);
            res.add(col);
        }
        return res;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.left.left = new TreeNode(15);
        root.left.right = new TreeNode(7);
        root.right.left = new TreeNode(8);
        root.right.right = new TreeNode(12);
        System.out.println(verticalOrder(root)); // [[15],[9],[3,7,8],[20],[12]]
    }
}
