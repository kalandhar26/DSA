// Problem: Search Suggestions System (LeetCode 1268)
// Link: https://leetcode.com/problems/search-suggestions-system/
// Idea: Insert all products into trie (sorted). For each prefix of searchWord,
// DFS collect up to 3 words lexicographically smallest — children iterated in
// order give sorted order. O(products*L + searchWord*26*L).

import java.util.*;

public class SearchSuggestionsSystem {

    static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word = null; // non-null if a word ends here
    }

    private TrieNode root;

    public List<List<String>> suggestedProducts(String[] products, String searchWord) {
        root = new TrieNode();
        Arrays.sort(products);
        for (String p : products) insert(p);
        List<List<String>> res = new ArrayList<>();
        TrieNode node = root;
        for (char c : searchWord.toCharArray()) {
            List<String> suggestions = new ArrayList<>();
            if (node != null) {
                node = node.children[c - 'a'];
                if (node != null) collect(node, suggestions);
            }
            res.add(suggestions);
        }
        return res;
    }

    private void insert(String word) {
        TrieNode node = root;
        for (char c : word.toCharArray()) {
            int idx = c - 'a';
            if (node.children[idx] == null) node.children[idx] = new TrieNode();
            node = node.children[idx];
        }
        node.word = word;
    }

    private void collect(TrieNode node, List<String> out) {
        if (out.size() == 3) return;
        if (node.word != null) out.add(node.word);
        for (TrieNode child : node.children) {
            if (child != null) collect(child, out);
            if (out.size() == 3) return;
        }
    }

    public static void main(String[] args) {
        SearchSuggestionsSystem s = new SearchSuggestionsSystem();
        String[] products = {"mobile","mouse","mousepad","mousepads","moneypot","monitor","monkey","monopoly"};
        System.out.println(s.suggestedProducts(products, "mouse"));
    }
}
