// Problem: Replace Words (LeetCode 648)
// Link: https://leetcode.com/problems/replace-words/
// Idea: Insert dictionary into trie; for each word in sentence, walk trie as
// far as possible — if a word-end is hit, replace with that root.
// O(sentence length + total trie depth).

import java.util.*;

public class ReplaceWords {

    static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word = null; // root word ending here
    }

    public static String replaceWords(List<String> dictionary, String sentence) {
        TrieNode root = new TrieNode();
        for (String d : dictionary) {
            TrieNode node = root;
            for (char c : d.toCharArray()) {
                int idx = c - 'a';
                if (node.children[idx] == null) node.children[idx] = new TrieNode();
                node = node.children[idx];
            }
            node.word = d;
        }
        StringBuilder res = new StringBuilder();
        for (String w : sentence.split(" ")) {
            if (res.length() > 0) res.append(' ');
            res.append(replace(root, w));
        }
        return res.toString();
    }

    private static String replace(TrieNode root, String word) {
        TrieNode node = root;
        String replacement = null;
        for (int i = 0; i < word.length(); i++) {
            node = node.children[word.charAt(i) - 'a'];
            if (node == null) break;
            if (node.word != null) { replacement = node.word; break; }
        }
        return replacement != null ? replacement : word;
    }

    public static void main(String[] args) {
        List<String> dict = Arrays.asList("cat","bat","rat");
        System.out.println(replaceWords(dict, "the cattle was rattled by the battery"));
        // "the cat was rat by the bat"
    }
}
