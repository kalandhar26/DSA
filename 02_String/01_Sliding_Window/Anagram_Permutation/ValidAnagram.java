// Problem: Valid Anagram (LeetCode 242)
// Link: https://leetcode.com/problems/valid-anagram/
// Idea: Two strings are anagrams iff sorted chars match. Compare via a
// 26-letter frequency count. O(n).

public class ValidAnagram {

    public static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }
        for (int c : count) if (c != 0) return false;
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isAnagram("anagram", "nagaram")); // true
        System.out.println(isAnagram("rat", "car"));        // false
    }
}
