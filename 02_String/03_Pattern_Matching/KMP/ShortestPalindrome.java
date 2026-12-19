// Problem: Shortest Palindrome (LeetCode 214)
// Link: https://leetcode.com/problems/shortest-palindrome/
// Idea: Find the longest palindromic PREFIX using KMP on pat + '#' + s.
// Prepend the reverse of the non-palindromic suffix. O(n).

public class ShortestPalindrome {

    public static String shortestPalindrome(String s) {
        String combined = s + "#" + new StringBuilder(s).reverse();
        int[] lps = buildLPS(combined);
        int palPrefix = lps[combined.length() - 1];
        return new StringBuilder(s.substring(palPrefix)).reverse()
               .append(s).toString();
    }

    static int[] buildLPS(String str) {
        int[] lps = new int[str.length()];
        int len = 0, i = 1;
        while (i < str.length()) {
            if (str.charAt(i) == str.charAt(len)) lps[i++] = ++len;
            else if (len > 0) len = lps[len - 1];
            else lps[i++] = 0;
        }
        return lps;
    }

    public static void main(String[] args) {
        System.out.println(shortestPalindrome("aacecaaa")); // "aaacecaaa"
        System.out.println(shortestPalindrome("abcd"));     // "dcbabcd"
    }
}
