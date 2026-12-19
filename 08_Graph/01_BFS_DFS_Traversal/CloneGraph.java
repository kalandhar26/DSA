// Problem: Clone Graph (LeetCode 133)
// Link: https://leetcode.com/problems/clone-graph/
// Idea: DFS/BFS with a map from original node -> clone. Copy each node once,
// then wire neighbors through the map. O(V+E).

import java.util.*;

public class CloneGraph {

    static class Node {
        int val;
        List<Node> neighbors;
        Node() { neighbors = new ArrayList<>(); }
        Node(int v) { this(); val = v; }
    }

    public static Node cloneGraph(Node node) {
        if (node == null) return null;
        Map<Node, Node> map = new HashMap<>();
        Queue<Node> q = new ArrayDeque<>();
        map.put(node, new Node(node.val));
        q.offer(node);
        while (!q.isEmpty()) {
            Node cur = q.poll();
            for (Node nb : cur.neighbors) {
                if (!map.containsKey(nb)) {
                    map.put(nb, new Node(nb.val));
                    q.offer(nb);
                }
                map.get(cur).neighbors.add(map.get(nb));
            }
        }
        return map.get(node);
    }

    public static void main(String[] args) {
        // 1 -- 2
        // |    |
        // 4 -- 3
        Node n1 = new Node(1), n2 = new Node(2), n3 = new Node(3), n4 = new Node(4);
        n1.neighbors.addAll(Arrays.asList(n2, n4));
        n2.neighbors.addAll(Arrays.asList(n1, n3));
        n3.neighbors.addAll(Arrays.asList(n2, n4));
        n4.neighbors.addAll(Arrays.asList(n1, n3));
        Node copy = cloneGraph(n1);
        System.out.println(copy.val + " neighbors: " + copy.neighbors.size()); // 1 neighbors: 2
        System.out.println(copy.neighbors.get(0).neighbors.size()); // 2
    }
}
