// Problem: Longest Palindromic Substring (LeetCode 5)
// Link: https://leetcode.com/problems/longest-palindromic-substring/
// Idea: Expand around center — every palindrome has a center (char or gap).
// For each of 2n-1 centers, expand while chars match. O(n^2).

public class LongestPalindromicSubstring {

    public static String longestPalindrome(String s) {
        int start = 0, len = 1;
        for (int i = 0; i < s.length(); i++) {
            int odd = expand(s, i, i);
            int even = expand(s, i, i + 1);
            int cur = Math.max(odd, even);
            if (cur > len) {
                len = cur;
                start = i - (cur - 1) / 2;
            }
        }
        return s.substring(start, start + len);
    }

    // returns length of palindrome centered between l and r
    static int expand(String s, int l, int r) {
        while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
            l--;
            r++;
        }
        return r - l - 1;
    }

    public static void main(String[] args) {
        System.out.println(longestPalindrome("babad"));  // "bab" or "aba"
        System.out.println(longestPalindrome("cbbd"));   // "bb"
    }
}
