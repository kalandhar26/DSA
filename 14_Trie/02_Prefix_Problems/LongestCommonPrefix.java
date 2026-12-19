// Problem: Longest Common Prefix (Trie version, LeetCode 14)
// Link: https://leetcode.com/problems/longest-common-prefix/
// Idea: Insert all words into trie; walk down while exactly one child exists
// and current node is not a word-end. O(total chars).

public class LongestCommonPrefix {

    static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEnd = false;
    }

    public static String longestCommonPrefix(String[] strs) {
        TrieNode root = new TrieNode();
        for (String s : strs) {
            TrieNode node = root;
            for (char c : s.toCharArray()) {
                int idx = c - 'a';
                if (node.children[idx] == null) node.children[idx] = new TrieNode();
                node = node.children[idx];
            }
            node.isEnd = true;
        }
        StringBuilder sb = new StringBuilder();
        TrieNode node = root;
        while (!node.isEnd) {
            TrieNode next = null;
            int count = 0;
            for (TrieNode child : node.children) {
                if (child != null) { next = child; count++; }
            }
            if (count != 1) break;
            // find which char this child represents
            for (int i = 0; i < 26; i++) {
                if (node.children[i] != null) { sb.append((char) ('a' + i)); break; }
            }
            node = next;
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(longestCommonPrefix(new String[]{"flower","flow","flight"})); // "fl"
        System.out.println(longestCommonPrefix(new String[]{"dog","racecar","car"}));     // ""
    }
}
