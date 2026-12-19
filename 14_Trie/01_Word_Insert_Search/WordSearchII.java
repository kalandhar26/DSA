// Problem: Word Search II (LeetCode 212) — Trie-accelerated
// Link: https://leetcode.com/problems/word-search-ii/
// Idea: Put all words in a trie; DFS the grid pruning paths not in trie.
// O(rows*cols*4^L) worst but trie pruning makes it practical.

import java.util.*;

public class WordSearchII {

    static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word = null;
    }

    private TrieNode root;
    private List<String> result;
    private char[][] board;
    private boolean[][] visited;

    public List<String> findWords(char[][] b, String[] words) {
        board = b;
        result = new ArrayList<>();
        root = new TrieNode();
        for (String w : words) {
            TrieNode node = root;
            for (char c : w.toCharArray()) {
                int idx = c - 'a';
                if (node.children[idx] == null) node.children[idx] = new TrieNode();
                node = node.children[idx];
            }
            node.word = w;
        }
        visited = new boolean[board.length][board[0].length];
        for (int r = 0; r < board.length; r++)
            for (int c = 0; c < board[0].length; c++)
                dfs(root, r, c);
        return result;
    }

    private void dfs(TrieNode node, int r, int c) {
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length || visited[r][c])
            return;
        char ch = board[r][c];
        TrieNode next = node.children[ch - 'a'];
        if (next == null) return;
        visited[r][c] = true;
        if (next.word != null) {
            result.add(next.word);
            next.word = null; // avoid duplicates
        }
        dfs(next, r + 1, c);
        dfs(next, r - 1, c);
        dfs(next, r, c + 1);
        dfs(next, r, c - 1);
        visited[r][c] = false;
    }

    public static void main(String[] args) {
        WordSearchII w = new WordSearchII();
        char[][] board = {{'o','a','a','n'},{'e','t','a','e'},{'i','h','k','r'},{'i','f','l','v'}};
        String[] words = {"oath","pea","eat","rain"};
        System.out.println(w.findWords(board, words)); // [oath, eat]
    }
}
