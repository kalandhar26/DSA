// Problem: Copy List with Random Pointer (LeetCode 138)
// Link: https://leetcode.com/problems/copy-list-with-random-pointer/
// Idea: Interleave copies — node, its copy, node.next, its copy... Then
// wire the random pointers by reading copy.next relationships. O(n).

import java.util.*;

public class CopyListWithRandomPointer {

    static class Node {
        int val;
        Node next, random;
        Node(int v) { val = v; }
    }

    public static Node copyRandomList(Node head) {
        if (head == null) return null;
        // step 1: insert copy after each node
        Map<Node, Node> map = new HashMap<>();
        for (Node cur = head; cur != null; cur = cur.next.next) {
            Node copy = new Node(cur.val);
            copy.next = cur.next;
            cur.next = copy;
            map.put(cur, copy);
        }
        // step 2: fix random pointers (copy.random = map.get(cur.random))
        for (Node cur = head; cur != null; cur = cur.next.next) {
            Node copy = cur.next;
            copy.random = cur.random == null ? null : map.get(cur.random);
        }
        // step 3: separate the two lists
        Node newHead = head.next;
        for (Node cur = head; cur != null; ) {
            Node copy = cur.next;
            cur.next = copy.next;
            copy.next = cur.next == null ? null : cur.next.next;
            cur = cur.next;
        }
        return newHead;
    }

    public static void main(String[] args) {
        Node a = new Node(1), b = new Node(2), c = new Node(3);
        a.next = b; b.next = c;
        a.random = c; b.random = a; c.random = b;
        Node copy = copyRandomList(a);
        // verify: copy.val sequence 1 2 3, randoms point to copies
        Node cur = copy;
        while (cur != null) {
            System.out.print(cur.val + "(r=" + (cur.random == null ? "null" : cur.random.val) + ") ");
            cur = cur.next;
        }
        System.out.println();
    }
}
