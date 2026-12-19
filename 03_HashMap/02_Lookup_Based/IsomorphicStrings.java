// Problem: Isomorphic Strings (LeetCode 205)
// Link: https://leetcode.com/problems/isomorphic-strings/
// Idea: s and t must have a consistent char->char mapping both ways.
// Two maps (or one map + reverse check) enforce bijection. O(n).

import java.util.*;

public class IsomorphicStrings {

    public static boolean isIsomorphic(String s, String t) {
        if (s.length() != t.length()) return false;
        Map<Character, Character> map = new HashMap<>();
        Map<Character, Character> rev = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char a = s.charAt(i), b = t.charAt(i);
            if (map.containsKey(a) && map.get(a) != b) return false;
            if (rev.containsKey(b) && rev.get(b) != a) return false;
            map.put(a, b);
            rev.put(b, a);
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isIsomorphic("egg", "add"));     // true
        System.out.println(isIsomorphic("foo", "bar"));     // false
        System.out.println(isIsomorphic("paper", "title")); // true
    }
}
