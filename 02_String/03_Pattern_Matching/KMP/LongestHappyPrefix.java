// Problem: Longest Happy Prefix (LeetCode 1455)
// Link: https://leetcode.com/problems/longest-happy-prefix/
// Idea: Longest prefix which is also a suffix = KMP lps value of the whole
// string, but only counting proper borders... actually lps[n-1] directly
// gives longest proper prefix-suffix; the "happy" prefix can equal s itself
// only if s is all-same... KMP lps handles it. O(n).

public class LongestHappyPrefix {

    public static String longestPrefix(String s) {
        int[] lps = buildLPS(s);
        int len = lps[s.length() - 1];
        return s.substring(0, len);
    }

    static int[] buildLPS(String s) {
        int[] lps = new int[s.length()];
        int len = 0, i = 1;
        while (i < s.length()) {
            if (s.charAt(i) == s.charAt(len)) lps[i++] = ++len;
            else if (len > 0) len = lps[len - 1];
            else lps[i++] = 0;
        }
        return lps;
    }

    public static void main(String[] args) {
        System.out.println(longestPrefix("level"));    // "l"
        System.out.println(longestPrefix("ababab"));   // "ababab"? proper -> "abab"
        System.out.println(longestPrefix("aaaa"));     // "aaa"
    }
}
