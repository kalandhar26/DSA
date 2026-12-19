// Problem: Top K Frequent Elements (LeetCode 347)
// Link: https://leetcode.com/problems/top-k-frequent-elements/
// Idea: Count frequencies, then bucket elements by frequency (freq -> list).
// Read buckets from highest frequency down until k collected. O(n).

import java.util.*;

public class TopKFrequentElements {

    public static int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int x : nums) freq.merge(x, 1, Integer::sum);
        // bucket[f] = list of elements with frequency f
        List<Integer>[] bucket = new List[nums.length + 1];
        for (Map.Entry<Integer, Integer> e : freq.entrySet()) {
            int f = e.getValue();
            if (bucket[f] == null) bucket[f] = new ArrayList<>();
            bucket[f].add(e.getKey());
        }
        int[] res = new int[k];
        int idx = 0;
        for (int f = nums.length; f >= 1 && idx < k; f--) {
            if (bucket[f] != null) {
                for (int x : bucket[f]) {
                    if (idx < k) res[idx++] = x;
                }
            }
        }
        return res;
    }

    public static void main(String[] args) {
        int[] res = topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2);
        for (int x : res) System.out.print(x + " ");
        System.out.println(); // 1 2
    }
}
