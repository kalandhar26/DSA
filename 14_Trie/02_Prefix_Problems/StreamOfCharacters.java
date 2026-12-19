// Problem: Stream of Characters (LeetCode 703)
// Link: https://leetcode.com/problems/stream-of-characters/
// Idea: Reverse trie — insert words backwards. Keep last inserted char; query
// walks trie following reversed stream; isEnd hit => suffix matches.
// O(L) per query.

public class StreamOfCharacters {

    static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEnd = false;
    }

    private TrieNode root;
    private StringBuilder stream;

    public StreamOfCharacters() {
        root = new TrieNode();
        stream = new StringBuilder();
    }

    public void insert(String[] words) {
        for (String w : words) {
            TrieNode node = root;
            for (int i = w.length() - 1; i >= 0; i--) {
                int idx = w.charAt(i) - 'a';
                if (node.children[idx] == null) node.children[idx] = new TrieNode();
                node = node.children[idx];
            }
            node.isEnd = true;
        }
    }

    public boolean query(char letter) {
        stream.append(letter);
        TrieNode node = root;
        for (int i = stream.length() - 1; i >= 0; i--) {
            node = node.children[stream.charAt(i) - 'a'];
            if (node == null) return false;
            if (node.isEnd) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        StreamOfCharacters s = new StreamOfCharacters();
        s.insert(new String[]{"abc","xyz"});
        System.out.println(s.query('a')); // false
        System.out.println(s.query('b')); // false
        System.out.println(s.query('c')); // true ("abc" suffix)
        System.out.println(s.query('x')); // false
        System.out.println(s.query('y')); // false
        System.out.println(s.query('z')); // true
    }
}
