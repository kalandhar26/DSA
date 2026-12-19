// Problem: Palindrome Partitioning (LeetCode 131)
// Link: https://leetcode.com/problems/palindrome-partitioning/
// Idea: Backtracking — try every cut point; if substring is palindrome,
// recurse on the rest. Prune non-palindromes early with isPalindrome check.
// O(n * 2^n).

import java.util.*;

public class PalindromePartitioning {

    public static List<List<String>> partition(String s) {
        List<List<String>> res = new ArrayList<>();
        backtrack(s, 0, new ArrayList<>(), res);
        return res;
    }

    private static void backtrack(String s, int start, List<String> path,
                                  List<List<String>> res) {
        if (start == s.length()) {
            res.add(new ArrayList<>(path));
            return;
        }
        for (int end = start + 1; end <= s.length(); end++) {
            String sub = s.substring(start, end);
            if (isPalindrome(sub)) {
                path.add(sub);
                backtrack(s, end, path, res);
                path.remove(path.size() - 1);
            }
        }
    }

    private static boolean isPalindrome(String s) {
        int i = 0, j = s.length() - 1;
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) return false;
            i++; j--;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(partition("aab")); // [["a","a","b"],["aa","b"]]
    }
}
