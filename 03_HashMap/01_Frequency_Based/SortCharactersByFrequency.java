// Problem: Sort Characters By Frequency (LeetCode 451)
// Link: https://leetcode.com/problems/sort-characters-by-frequency/
// Idea: Count char frequencies, sort entries by count descending, emit each
// char count times. O(n + alphabet log alphabet).

import java.util.*;

public class SortCharactersByFrequency {

    public static String frequencySort(String s) {
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : s.toCharArray()) freq.merge(c, 1, Integer::sum);
        List<Map.Entry<Character, Integer>> entries =
            new ArrayList<>(freq.entrySet());
        entries.sort((a, b) -> b.getValue() - a.getValue());
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<Character, Integer> e : entries) {
            for (int i = 0; i < e.getValue(); i++) sb.append(e.getKey());
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(frequencySort("tree"));   // "eetr" or "ttre"? e:2,t:2,r:1 -> eetr/ttre
        System.out.println(frequencySort("cccaaa")); // "cccaaa" or "aaaccc"
    }
}
