// Problem: Word Search II (LeetCode 212)
// Link: https://leetcode.com/problems/word-search-ii/
// Idea: Insert all words into a TRIE; DFS grid; at each cell walk the trie —
// prune entire branches when prefix not in trie. Much faster than WordSearch
// per-word. O(mn * 4^L) worst but trie-pruned.

import java.util.*;

public class WordSearchII {

    static class TrieNode {
        Map<Character, TrieNode> children = new HashMap<>();
        String word; // non-null if word ends here
    }

    public static List<String> findWords(char[][] board, String[] words) {
        TrieNode root = new TrieNode();
        for (String w : words) {
            TrieNode cur = root;
            for (char c : w.toCharArray())
                cur = cur.children.computeIfAbsent(c, k -> new TrieNode());
            cur.word = w;
        }
        List<String> res = new ArrayList<>();
        for (int r = 0; r < board.length; r++)
            for (int c = 0; c < board[0].length; c++)
                dfs(board, r, c, root, res);
        return res;
    }

    private static void dfs(char[][] b, int r, int c, TrieNode node, List<String> res) {
        if (r < 0 || c < 0 || r >= b.length || c >= b[0].length) return;
        char ch = b[r][c];
        if (ch == '#') return;
        TrieNode next = node.children.get(ch);
        if (next == null) return;
        b[r][c] = '#';
        if (next.word != null) {
            res.add(next.word);
            next.word = null; // avoid duplicates
        }
        dfs(b, r + 1, c, next, res);
        dfs(b, r - 1, c, next, res);
        dfs(b, r, c + 1, next, res);
        dfs(b, r, c - 1, next, res);
        b[r][c] = ch;
    }

    public static void main(String[] args) {
        char[][] b = {{'o','a','a','n'},{'e','t','a','e'},{'i','h','k','r'},{'i','f','l','v'}};
        String[] words = {"oath","pea","eat","rain"};
        System.out.println(findWords(b, words)); // [eat, oath]
    }
}
