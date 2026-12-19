// Problem: Palindromic Substrings (LeetCode 647)
// Link: https://leetcode.com/problems/palindromic-substrings/
// Idea: Count ALL palindromic substrings (not just longest). Expand around
// every center (2n-1 centers); each successful expansion = one palindrome.
// O(n^2).

public class PalindromicSubstrings {

    public static int countSubstrings(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            count += expand(s, i, i);       // odd centers
            count += expand(s, i, i + 1);   // even centers
        }
        return count;
    }

    private static int expand(String s, int l, int r) {
        int count = 0;
        while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
            count++;
            l--;
            r++;
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(countSubstrings("abc"));   // 3 (a,b,c)
        System.out.println(countSubstrings("aaa"));   // 6
    }
}
