// Problem: Implement Trie II — prefix and suffix search (LeetCode 745)
// Link: https://leetcode.com/problems/prefix-and-suffix-search/
// Idea: A word matches iff the SAME word starts with `prefix` and ends with
// `suffix`. Build a trie of REVERSED words; at each node store (in a set) the
// prefix-trie terminal nodes of all words passing through. Query: find node P
// for prefix in normal trie, node S for reversed suffix in reversed trie;
// collect all prefix-terminals under P (DFS) and all suffix-side prefix
// terminals under S (DFS); match iff intersection non-empty.
// O(L + subtree sizes) per query.

import java.util.*;

public class ImplementTrieII {

    static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEnd = false;
        // suffix trie only: prefix-trie terminals of words whose reversed path
        // passes through this node
        Set<TrieNode> prefixTerms = new HashSet<>();
    }

    private TrieNode prefixRoot, suffixRoot;

    public ImplementTrieII() {
        prefixRoot = new TrieNode();
        suffixRoot = new TrieNode();
    }

    public void insert(String word) {
        TrieNode pTerm = insertWord(prefixRoot, word);
        // walk reversed word; at EVERY node add this word's prefix terminal —
        // because a suffix query matching any prefix of the reversed word
        // corresponds to a suffix of the original word
        TrieNode sNode = suffixRoot;
        for (int i = word.length() - 1; i >= 0; i--) {
            int idx = word.charAt(i) - 'a';
            if (sNode.children[idx] == null) sNode.children[idx] = new TrieNode();
            sNode = sNode.children[idx];
            sNode.prefixTerms.add(pTerm);
        }
    }

    private TrieNode insertWord(TrieNode root, String s) {
        TrieNode node = root;
        for (char c : s.toCharArray()) {
            int idx = c - 'a';
            if (node.children[idx] == null) node.children[idx] = new TrieNode();
            node = node.children[idx];
        }
        node.isEnd = true;
        return node;
    }

    public boolean search(String prefix, String suffix) {
        TrieNode pNode = traverse(prefixRoot, prefix);
        if (pNode == null) return false;
        // collect prefix-trie terminals under pNode (words starting with prefix)
        Set<TrieNode> wordsWithPrefix = new HashSet<>();
        collectTerms(pNode, wordsWithPrefix);
        // traverse reversed suffix in suffix trie
        TrieNode sNode = suffixRoot;
        for (int i = suffix.length() - 1; i >= 0; i--) {
            sNode = sNode.children[suffix.charAt(i) - 'a'];
            if (sNode == null) return false;
        }
        // sNode.prefixTerms = prefix-terminals of words ending with `suffix`
        for (TrieNode t : sNode.prefixTerms)
            if (wordsWithPrefix.contains(t)) return true;
        return false;
    }

    private void collectTerms(TrieNode node, Set<TrieNode> out) {
        if (node.isEnd) out.add(node);
        for (TrieNode child : node.children)
            if (child != null) collectTerms(child, out);
    }

    private TrieNode traverse(TrieNode root, String s) {
        TrieNode node = root;
        for (char c : s.toCharArray()) {
            node = node.children[c - 'a'];
            if (node == null) return null;
        }
        return node;
    }

    public static void main(String[] args) {
        ImplementTrieII t = new ImplementTrieII();
        t.insert("apple");
        System.out.println(t.search("a", "e"));   // true
        System.out.println(t.search("ap", "le")); // true
        System.out.println(t.search("a", "p"));   // false
    }
}
