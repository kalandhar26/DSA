// Problem: Serialize and Deserialize N-Ary Tree (LeetCode 428)
// Link: https://leetcode.com/problems/serialize-and-deserialize-n-ary-tree/
// Idea: Encode level-order; each node line = "val numChildren child1 child2...".
// Lines are in BFS order. Decode: queue holds nodes in the same BFS order;
// each line's tail values become that node's children (enqueued for later).
// O(n).

import java.util.*;

public class SerializeAndDeserializeNAryTree {

    static class Node {
        int val;
        List<Node> children;
        Node(int v) { val = v; children = new ArrayList<>(); }
    }

    public String serialize(Node root) {
        if (root == null) return "";
        StringBuilder sb = new StringBuilder();
        Queue<Node> q = new ArrayDeque<>();
        q.offer(root);
        while (!q.isEmpty()) {
            Node node = q.poll();
            sb.append(node.val).append(' ').append(node.children.size());
            for (Node c : node.children) {
                sb.append(' ').append(c.val);
                q.offer(c);
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    public Node deserialize(String data) {
        if (data.isEmpty()) return null;
        String[] lines = data.split("\n");
        Queue<Node> queue = new ArrayDeque<>();
        Node root = new Node(Integer.parseInt(lines[0].split(" ")[0]));
        queue.offer(root);
        for (String line : lines) {
            String[] parts = line.split(" ");
            Node node = queue.poll();           // node for this line, BFS order
            node.children = new ArrayList<>();
            for (int j = 2; j < parts.length; j++) {
                Node child = new Node(Integer.parseInt(parts[j]));
                node.children.add(child);
                queue.offer(child);
            }
        }
        return root;
    }

    static void printNAry(Node n, String indent) {
        if (n == null) return;
        System.out.println(indent + n.val);
        for (Node c : n.children) printNAry(c, indent + "  ");
    }

    public static void main(String[] args) {
        SerializeAndDeserializeNAryTree s = new SerializeAndDeserializeNAryTree();
        Node root = new Node(1);
        Node a = new Node(2), b = new Node(3);
        root.children.addAll(Arrays.asList(a, b));
        a.children.addAll(Arrays.asList(new Node(4), new Node(5)));
        b.children.add(new Node(6));
        String data = s.serialize(root);
        System.out.print(data);
        // 1 2 2 3
        // 2 2 4 5
        // 3 1 6
        // 4 0
        // 5 0
        // 6 0
        Node copy = s.deserialize(data);
        printNAry(copy, "");
        // 1
        //   2
        //     4
        //     5
        //   3
        //     6
    }
}
