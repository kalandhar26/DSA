// Problem: Huffman Encoding (build codes from frequencies)
// Link: https://www.geeksforgeeks.org/huffman-coding-greedy-algorithm/
// Idea: Build Huffman tree via min-heap of (freq, node); repeatedly merge
// two smallest. Then traverse to assign 0/1 codes; print freq table.
// O(n log n).

import java.util.*;

public class HuffmanEncoding {

    static class Node {
        int freq;
        char ch; // '\0' for internal
        Node left, right;
        Node(int f, char c) { freq = f; ch = c; }
        Node(int f, Node l, Node r) { freq = f; left = l; right = r; ch = '\0'; }
    }

    public static void huffman(char[] chars, int[] freq) {
        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a.freq));
        for (int i = 0; i < chars.length; i++) pq.offer(new Node(freq[i], chars[i]));
        while (pq.size() > 1) {
            Node a = pq.poll(), b = pq.poll();
            pq.offer(new Node(a.freq + b.freq, a, b));
        }
        Node root = pq.poll();
        printCodes(root, "");
    }

    private static void printCodes(Node node, String code) {
        if (node == null) return;
        if (node.ch != '\0') {
            System.out.println(node.ch + " : " + code);
            return;
        }
        printCodes(node.left, code + "0");
        printCodes(node.right, code + "1");
    }

    public static void main(String[] args) {
        char[] chars = {'a', 'b', 'c', 'd', 'e', 'f'};
        int[] freq = {5, 9, 12, 13, 16, 45};
        huffman(chars, freq);
        // f gets shortest code (highest freq)
    }
}
