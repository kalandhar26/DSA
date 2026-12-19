// Problem: Count Distinct Substrings (LeetCode 727 variant / suffix automaton
// via suffix array simplified)
// Link: https://practice.geeksforgeeks.org/problems/count-distinct-substrings/1
// Idea (trie version): Insert every suffix of the string into a trie; each
// NEW node created = a distinct substring. O(n^2) time/space — fine for demo.

public class CountDistinctSubstrings {

    static class TrieNode {
        TrieNode[] children = new TrieNode[26];
    }

    public static int countDistinct(String s) {
        TrieNode root = new TrieNode();
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            TrieNode node = root;
            for (int j = i; j < s.length(); j++) {
                int idx = s.charAt(j) - 'a';
                if (node.children[idx] == null) {
                    node.children[idx] = new TrieNode();
                    count++; // each new node = new distinct substring
                }
                node = node.children[idx];
            }
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(countDistinct("banana")); // 15 distinct substrings
        System.out.println(countDistinct("abcd"));   // 10
    }
}
