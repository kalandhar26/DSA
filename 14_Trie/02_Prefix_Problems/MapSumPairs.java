// Problem: Map Sum Pairs (LeetCode 677)
// Link: https://leetcode.com/problems/map-sum-pairs/
// Idea: Trie where each node stores sum of all values whose key passes through.
// insert adds delta along path; sum(prefix) returns node's sum. O(L).

public class MapSumPairs {

    static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        int sum = 0;
    }

    private TrieNode root;
    private java.util.Map<String, Integer> map;

    public MapSumPairs() {
        root = new TrieNode();
        map = new java.util.HashMap<>();
    }

    public void insert(String key, int val) {
        int delta = val - map.getOrDefault(key, 0);
        map.put(key, val);
        TrieNode node = root;
        for (char c : key.toCharArray()) {
            int idx = c - 'a';
            if (node.children[idx] == null) node.children[idx] = new TrieNode();
            node = node.children[idx];
            node.sum += delta;
        }
    }

    public int sum(String prefix) {
        TrieNode node = root;
        for (char c : prefix.toCharArray()) {
            node = node.children[c - 'a'];
            if (node == null) return 0;
        }
        return node.sum;
    }

    public static void main(String[] args) {
        MapSumPairs m = new MapSumPairs();
        m.insert("apple", 3);
        System.out.println(m.sum("ap"));   // 3
        m.insert("app", 2);
        System.out.println(m.sum("ap"));   // 5
        m.insert("apple", 2);
        System.out.println(m.sum("ap"));   // 4
    }
}
