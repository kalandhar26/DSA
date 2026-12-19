// Problem: Word Pattern (LeetCode 290)
// Link: https://leetcode.com/problems/word-pattern/
// Idea: Same isomorphism idea as Isomorphic Strings, but pattern chars map
// to whole words. Split s on spaces; enforce bijection pattern<->word. O(n).

import java.util.*;

public class WordPattern {

    public static boolean wordPattern(String pattern, String s) {
        String[] words = s.split(" ");
        if (words.length != pattern.length()) return false;
        Map<Character, String> map = new HashMap<>();
        Map<String, Character> rev = new HashMap<>();
        for (int i = 0; i < pattern.length(); i++) {
            char p = pattern.charAt(i);
            String w = words[i];
            if (map.containsKey(p) && !map.get(p).equals(w)) return false;
            if (rev.containsKey(w) && rev.get(w) != p) return false;
            map.put(p, w);
            rev.put(w, p);
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(wordPattern("abba", "dog cat cat dog")); // true
        System.out.println(wordPattern("aba", "cat cat dog"));     // false
    }
}
