// Problem: Partition Labels (LeetCode 763)
// Link: https://leetcode.com/problems/partition-labels/
// Idea: A partition is valid iff every letter appears in only one part —
// i.e., each part ends at max(last occurrence) of letters seen so far.
// Track last[] per char; scan, extend end; cut when i == end. O(n).

import java.util.*;

public class PartitionLabels {

    public static List<Integer> partitionLabels(String s) {
        int[] last = new int[26];
        for (int i = 0; i < s.length(); i++) last[s.charAt(i) - 'a'] = i;
        List<Integer> res = new ArrayList<>();
        int start = 0, end = 0;
        for (int i = 0; i < s.length(); i++) {
            end = Math.max(end, last[s.charAt(i) - 'a']);
            if (i == end) {
                res.add(end - start + 1);
                start = i + 1;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(partitionLabels("ababcbacadefegdehijhklij")); // [9,7,8]
        System.out.println(partitionLabels("eccbbbbdec"));               // [10]
    }
}
