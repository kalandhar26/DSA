// Problem: Maximum Depth Of N-Ary Tree (LeetCode 559)
// Link: https://leetcode.com/problems/maximum-depth-of-n-ary-tree/
// Idea: Same as binary tree but iterate over a LIST of children.
// Depth = 1 + max(child depths). O(n).

import java.util.*;

public class MaximumDepthOfNAryTree {

    static class Node {
        int val;
        List<Node> children;
        Node(int v) { val = v; children = new ArrayList<>(); }
    }

    public static int maxDepth(Node root) {
        if (root == null) return 0;
        int max = 0;
        for (Node child : root.children) {
            max = Math.max(max, maxDepth(child));
        }
        return 1 + max;
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        Node c1 = new Node(2), c2 = new Node(3), c3 = new Node(4), c4 = new Node(5);
        root.children.addAll(Arrays.asList(c1, c2));
        c2.children.addAll(Arrays.asList(c3, c4));
        c4.children.add(new Node(6));
        System.out.println(maxDepth(root)); // 4
    }
}
