// Problem: Minimum Window Subsequence (LeetCode 727)
// Link: https://leetcode.com/problems/minimum-window-subsequence/
// Idea: For each occurrence of t[0] in s, greedily match the rest of t
// forward (find t in s starting near that position), then try to shrink by
// matching t backwards. Keep the shortest window. O(n * m) worst.

public class MinimumWindowSubsequence {

    public static String minWindow(String S, String T) {
        int n = S.length(), m = T.length();
        String best = "";
        for (int i = 0; i < n; i++) {
            if (S.charAt(i) != T.charAt(0)) continue;
            // match T forward starting at i
            int j = i, k = 0;
            while (j < n && k < m) {
                if (S.charAt(j) == T.charAt(k)) k++;
                j++;
            }
            if (k < m) break; // no completion from here on
            int end = j - 1;
            // shrink: match T backward ending at `end`
            k = m - 1; j = end;
            while (k >= 0) {
                if (S.charAt(j) == T.charAt(k)) k--;
                j--;
            }
            int start = j + 1;
            if (best.isEmpty() || end - start + 1 < best.length()) {
                best = S.substring(start, end + 1);
            }
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(minWindow("abcdebdde", "bde"));   // "bcde"
        System.out.println(minWindow("abcdebdde", "bd"));    // "bd"
        System.out.println(minWindow("abc", "d"));           // ""
    }
}
