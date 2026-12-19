// Problem: Palindrome Partitioning (LeetCode 131)
// Link: https://leetcode.com/problems/palindrome-partitioning/
// Idea: Backtracking — try every cut point; recurse only if the left part
// is a palindrome. Collect all valid partitions. O(n * 2^n) worst.

import java.util.*;

public class PalindromePartitioning {

    public static List<List<String>> partition(String s) {
        List<List<String>> res = new ArrayList<>();
        backtrack(s, 0, new ArrayList<>(), res);
        return res;
    }

    static void backtrack(String s, int start, List<String> path,
                          List<List<String>> res) {
        if (start == s.length()) {
            res.add(new ArrayList<>(path));
            return;
        }
        for (int end = start; end < s.length(); end++) {
            if (isPalindrome(s, start, end)) {
                path.add(s.substring(start, end + 1));
                backtrack(s, end + 1, path, res);
                path.remove(path.size() - 1);
            }
        }
    }

    static boolean isPalindrome(String s, int l, int r) {
        while (l < r) {
            if (s.charAt(l) != s.charAt(r)) return false;
            l++;
            r--;
        }
        return true;
    }

    public static void main(String[] args) {
        for (List<String> p : partition("aab")) System.out.println(p);
        // [a, a, b] [aa, b]
    }
}
