// Problem: Z Function Prefix Matching (Codeforces 126B — "Word" / Z-function
// application: count prefix-function style matches)
// Link: https://codeforces.com/problemset/problem/126/B
// Idea: Build Z-array of the pattern; positions where Z[i] reaches near the
// end indicate occurrences/suffix-prefix overlaps. Here we demonstrate the
// core Z-function and use it to find all border lengths of a string.
// O(n).

import java.util.*;

public class ZFunctionPrefixMatching {

    public static int[] zFunction(String s) {
        int n = s.length(), l = 0, r = 0;
        int[] z = new int[n];
        for (int i = 1; i < n; i++) {
            if (i <= r) z[i] = Math.min(r - i + 1, z[i - l]);
            while (i + z[i] < n && s.charAt(z[i]) == s.charAt(i + z[i])) z[i]++;
            if (i + z[i] - 1 > r) { l = i; r = i + z[i] - 1; }
        }
        return z;
    }

    // All border lengths (proper prefix == suffix) of s via Z-array.
    public static List<Integer> borders(String s) {
        int[] z = zFunction(s);
        List<Integer> res = new ArrayList<>();
        for (int i = 1; i < s.length(); i++) {
            if (i + z[i] == s.length()) res.add(z[i]);
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(zFunction("aaabaab"))); // Z array demo
        System.out.println(borders("abacaba")); // [1, 3]
    }
}
