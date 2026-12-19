// Problem: Add and Search Word (LeetCode 211)
// Link: https://leetcode.com/problems/add-and-search-word-data-structure-design/
// Idea: Trie + wildcard '.' matches any single char — search branches on '.'.
// O(26^dots * L) worst but fine for typical inputs.

public class AddAndSearchWord {

    static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEnd = false;
    }

    private TrieNode root;

    public AddAndSearchWord() { root = new TrieNode(); }

    public void addWord(String word) {
        TrieNode node = root;
        for (char c : word.toCharArray()) {
            int idx = c - 'a';
            if (node.children[idx] == null) node.children[idx] = new TrieNode();
            node = node.children[idx];
        }
        node.isEnd = true;
    }

    public boolean search(String word) {
        return dfs(root, word, 0);
    }

    private boolean dfs(TrieNode node, String word, int i) {
        if (i == word.length()) return node.isEnd;
        char c = word.charAt(i);
        if (c == '.') {
            for (TrieNode child : node.children) {
                if (child != null && dfs(child, word, i + 1)) return true;
            }
            return false;
        }
        TrieNode next = node.children[c - 'a'];
        return next != null && dfs(next, word, i + 1);
    }

    public static void main(String[] args) {
        AddAndSearchWord t = new AddAndSearchWord();
        t.addWord("bad");
        t.addWord("dad");
        t.addWord("mad");
        System.out.println(t.search("pad"));   // false
        System.out.println(t.search("bad"));   // true
        System.out.println(t.search(".ad"));   // true
        System.out.println(t.search("b.."));   // true
    }
}
