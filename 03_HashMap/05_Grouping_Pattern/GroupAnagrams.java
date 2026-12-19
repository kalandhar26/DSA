// Problem: Group Anagrams — HashMap grouping pattern (LeetCode 49)
// Link: https://leetcode.com/problems/group-anagrams/
// Idea: Canonical key = sorted chars (or char-count signature). Group words
// by key in a LinkedHashMap. O(n * k log k).

import java.util.*;

public class GroupAnagrams {

    public static List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> groups = new LinkedHashMap<>();
        for (String s : strs) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            groups.computeIfAbsent(new String(chars), k -> new ArrayList<>())
                  .add(s);
        }
        return new ArrayList<>(groups.values());
    }

    public static void main(String[] args) {
        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};
        for (List<String> g : groupAnagrams(strs)) System.out.println(g);
        // [eat, tea, ate] [tan, nat] [bat]
    }
}
