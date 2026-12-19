// Problem: Implement strStr() / Find Index of First Occurrence (LeetCode 28)
// Link: https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/
// Idea: KMP — build the failure (lps) array for the pattern, then scan the
// text without re-checking matched characters. O(n + m).

public class ImplementStrStr {

    public static int strStr(String haystack, String needle) {
        if (needle.isEmpty()) return 0;
        int[] lps = buildLPS(needle);
        int i = 0, j = 0; // i: text, j: pattern
        while (i < haystack.length()) {
            if (haystack.charAt(i) == needle.charAt(j)) {
                i++;
                j++;
                if (j == needle.length()) return i - j;
            } else if (j > 0) {
                j = lps[j - 1]; // fall back, don't reset i
            } else {
                i++;
            }
        }
        return -1;
    }

    static int[] buildLPS(String pat) {
        int[] lps = new int[pat.length()];
        int len = 0, i = 1;
        while (i < pat.length()) {
            if (pat.charAt(i) == pat.charAt(len)) {
                lps[i++] = ++len;
            } else if (len > 0) {
                len = lps[len - 1];
            } else {
                lps[i++] = 0;
            }
        }
        return lps;
    }

    public static void main(String[] args) {
        System.out.println(strStr("sadbutsad", "sad"));  // 0
        System.out.println(strStr("leetcode", "leeto")); // -1
    }
}
