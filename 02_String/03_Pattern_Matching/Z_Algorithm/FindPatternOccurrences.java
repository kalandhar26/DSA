// Problem: Find Pattern Occurrences — Z Algorithm (GeeksforGeeks)
// Link: https://www.geeksforgeeks.org/problems/search-pattern-z-algorithm--141631/1
// Idea: Z-array of pat + '#' + txt gives, at each position, the length of
// the longest prefix of pat matching there. Where Z[i] == pat.length(),
// a match starts. O(n + m).

import java.util.*;

public class FindPatternOccurrences {

    public static List<Integer> zAlgorithm(String txt, String pat) {
        String s = pat + '#' + txt;
        int[] z = buildZ(s);
        List<Integer> res = new ArrayList<>();
        int offset = pat.length() + 1;
        for (int i = offset; i < s.length(); i++) {
            if (z[i] == pat.length()) res.add(i - offset);
        }
        return res;
    }

    static int[] buildZ(String s) {
        int n = s.length(), l = 0, r = 0;
        int[] z = new int[n];
        for (int i = 1; i < n; i++) {
            if (i <= r) z[i] = Math.min(r - i + 1, z[i - l]);
            while (i + z[i] < n && s.charAt(z[i]) == s.charAt(i + z[i])) z[i]++;
            if (i + z[i] - 1 > r) {
                l = i;
                r = i + z[i] - 1;
            }
        }
        return z;
    }

    public static void main(String[] args) {
        System.out.println(zAlgorithm("GEEKS FOR GEEKS", "GEEK")); // [0, 10]
    }
}
