// Problem: Implement Trie (LeetCode 208)
// Link: https://leetcode.com/problems/implement-trie-prefix-tree/
// Idea: Tree of characters; each node has children[26] and isEnd flag.
// insert/search/startsWith traverse char by char. O(L) per op.

public class ImplementTrie {

    static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEnd = false;
    }

    private TrieNode root;

    public ImplementTrie() { root = new TrieNode(); }

    public void insert(String word) {
        TrieNode node = root;
        for (char c : word.toCharArray()) {
            int idx = c - 'a';
            if (node.children[idx] == null) node.children[idx] = new TrieNode();
            node = node.children[idx];
        }
        node.isEnd = true;
    }

    public boolean search(String word) {
        TrieNode node = traverse(word);
        return node != null && node.isEnd;
    }

    public boolean startsWith(String prefix) {
        return traverse(prefix) != null;
    }

    private TrieNode traverse(String s) {
        TrieNode node = root;
        for (char c : s.toCharArray()) {
            node = node.children[c - 'a'];
            if (node == null) return null;
        }
        return node;
    }

    public static void main(String[] args) {
        ImplementTrie trie = new ImplementTrie();
        trie.insert("apple");
        System.out.println(trie.search("apple"));     // true
        System.out.println(trie.search("app"));       // false
        System.out.println(trie.startsWith("app"));   // true
    }
}
