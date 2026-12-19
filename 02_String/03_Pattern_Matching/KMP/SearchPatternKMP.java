// Problem: Search Pattern (KMP) — GeeksforGeeks
// Link: https://www.geeksforgeeks.org/problems/search-pattern0205/1
// Idea: Classic KMP pattern search returning ALL match indices.
// Build lps array once, then scan text reporting every full match. O(n+m).

import java.util.*;

public class SearchPatternKMP {

    public static List<Integer> search(String txt, String pat) {
        List<Integer> res = new ArrayList<>();
        int[] lps = buildLPS(pat);
        int i = 0, j = 0;
        while (i < txt.length()) {
            if (txt.charAt(i) == pat.charAt(j)) {
                i++;
                j++;
                if (j == pat.length()) {
                    res.add(i - j);
                    j = lps[j - 1]; // continue searching for overlaps
                }
            } else if (j > 0) {
                j = lps[j - 1];
            } else {
                i++;
            }
        }
        return res;
    }

    static int[] buildLPS(String pat) {
        int[] lps = new int[pat.length()];
        int len = 0, i = 1;
        while (i < pat.length()) {
            if (pat.charAt(i) == pat.charAt(len)) lps[i++] = ++len;
            else if (len > 0) len = lps[len - 1];
            else lps[i++] = 0;
        }
        return lps;
    }

    public static void main(String[] args) {
        System.out.println(search("AABAACAADAABAABA", "AABA")); // [0, 9, 12]
    }
}
