// Problem: Valid Palindrome II (LeetCode 125 variant — 680)
// Link: https://leetcode.com/problems/valid-palindrome-ii/
// Idea: Like Valid Palindrome but allow ONE deletion. On first mismatch,
// check if skipping left OR right makes the rest a palindrome. O(n).

public class ValidPalindromeII {

    public static boolean validPalindrome(String s) {
        return check(s, 0, s.length() - 1, true);
    }

    static boolean check(String s, int left, int right, boolean canSkip) {
        while (left < right) {
            char a = Character.toLowerCase(s.charAt(left));
            char b = Character.toLowerCase(s.charAt(right));
            if (!Character.isLetterOrDigit(a)) { left++; continue; }
            if (!Character.isLetterOrDigit(b)) { right--; continue; }
            if (a != b) {
                if (!canSkip) return false;
                return check(s, left + 1, right, false)
                    || check(s, left, right - 1, false);
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(validPalindrome("aba"));     // true
        System.out.println(validPalindrome("abca"));   // true (delete 'b' or 'c')
        System.out.println(validPalindrome("abc"));    // false
    }
}
