// Problem: Repeated Substring Pattern (LeetCode 459)
// Link: https://leetcode.com/problems/repeated-substring-pattern/
// Idea: s = pattern repeated k times iff s is a substring of (s+s) starting
// at index 1... actually iff s+s contains s at position p where p = period.
// Simple check: for each divisor period p of n, verify s equals s shifted
// by p. O(n * divisors) ~ O(n sqrt n); KMP gives O(n).

public class RepeatedSubstringPattern {

    public static boolean repeatedSubstring(String s) {
        int n = s.length();
        String doubled = s + s;
        // s occurs in doubled at index p (1 <= p < n) iff period p divides n
        return doubled.indexOf(s, 1) < n;
    }

    public static void main(String[] args) {
        System.out.println(repeatedSubstring("abcabcabcabc")); // true
        System.out.println(repeatedSubstring("abab"));         // true
        System.out.println(repeatedSubstring("aba"));          // false
        System.out.println(repeatedSubstring("aaaa"));         // true
    }
}
