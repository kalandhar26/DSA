// Problem: Top K Frequent Words (LeetCode 692)
// Link: https://leetcode.com/problems/top-k-frequent-words/
// Idea: Count word frequencies, then sort by (freq desc, word asc) and take
// top k. O(n log n).

import java.util.*;

public class TopKFrequentWords {

    public static List<String> topKFrequent(String[] words, int k) {
        Map<String, Integer> freq = new HashMap<>();
        for (String w : words) freq.merge(w, 1, Integer::sum);
        List<String> list = new ArrayList<>(freq.keySet());
        list.sort((a, b) -> {
            int cmp = freq.get(b) - freq.get(a);
            return cmp != 0 ? cmp : a.compareTo(b);
        });
        return list.subList(0, k);
    }

    public static void main(String[] args) {
        String[] words = {"i","love","leetcode","i","love","coding"};
        System.out.println(topKFrequent(words, 2)); // [i, love]
    }
}
