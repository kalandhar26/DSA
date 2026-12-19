// Problem: Longest Palindromic Substring (LeetCode 5)
// Link: https://leetcode.com/problems/longest-palindromic-substring/
// Idea: Expand around center — palindrome mirrors around a center (odd) or
// between chars (even). Check 2n-1 centers, expand while chars match.
// O(n^2).

public class LongestPalindromicSubstring {

    public static String longestPalindrome(String s) {
        if (s.length() < 2) return s;
        int start = 0, maxLen = 1;
        for (int i = 0; i < s.length(); i++) {
            int odd = expand(s, i, i);       // odd-length center
            int even = expand(s, i, i + 1);  // even-length center
            int len = Math.max(odd, even);
            if (len > maxLen) {
                maxLen = len;
                start = i - (len - 1) / 2;
            }
        }
        return s.substring(start, start + maxLen);
    }

    private static int expand(String s, int l, int r) {
        while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
            l--;
            r++;
        }
        return r - l - 1;
    }

    public static void main(String[] args) {
        System.out.println(longestPalindrome("babad")); // "bab" or "aba"
        System.out.println(longestPalindrome("cbbd"));  // "bb"
    }
}
