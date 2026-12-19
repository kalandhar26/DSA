// Problem: Diameter Of N-Ary Tree (LeetCode 1522)
// Link: https://leetcode.com/problems/diameter-of-n-ary-tree/
// Idea: Same as binary diameter — each node returns its height (longest
// downward path); diameter candidate = sum of TWO largest child heights.
// O(n).

import java.util.*;

public class DiameterOfNAryTree {

    static class Node {
        int val;
        List<Node> children;
        Node(int v) { val = v; children = new ArrayList<>(); }
    }

    private int diameter = 0;

    public int diameter(Node root) {
        height(root);
        return diameter;
    }

    // returns height of subtree (longest path node->leaf)
    private int height(Node node) {
        if (node == null || node.children.isEmpty())
            return node == null ? 0 : 1;
        int best = 0, second = 0;
        for (Node child : node.children) {
            int h = height(child);
            if (h > best) {
                second = best;
                best = h;
            } else if (h > second) {
                second = h;
            }
        }
        diameter = Math.max(diameter, best + second);
        return 1 + best;
    }

    public static void main(String[] args) {
        DiameterOfNAryTree d = new DiameterOfNAryTree();
        Node root = new Node(1);
        Node a = new Node(2), b = new Node(3), c = new Node(4), e = new Node(5);
        root.children.addAll(Arrays.asList(a, b));
        a.children.addAll(Arrays.asList(c, e));
        System.out.println(d.diameter(root)); // 3 (path c-a-root-b = 3 edges)
    }
}
