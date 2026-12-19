// Problem: Group Shifted Strings (LeetCode 249)
// Link: https://leetcode.com/problems/group-shifted-strings/
// Idea: Two strings are "shifted" if one can be rotated to the other.
// Canonical key = differences between consecutive chars (mod 26) — invariant
// under shifting. Group by that key. O(n * L).

import java.util.*;

public class GroupShiftedStrings {

    public static List<List<String>> groupStrings(String[] strings) {
        Map<String, List<String>> groups = new LinkedHashMap<>();
        for (String s : strings) {
            groups.computeIfAbsent(key(s), k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(groups.values());
    }

    static String key(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length() - 1; i++) {
            int diff = (s.charAt(i + 1) - s.charAt(i) + 26) % 26;
            sb.append(diff).append(',');
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        String[] strs = {"abc", "bcd", "xyz", "bde", "acef"};
        for (List<String> g : groupStrings(strs)) System.out.println(g);
        // [abc, bcd, xyz] [bde, acef]
    }
}
