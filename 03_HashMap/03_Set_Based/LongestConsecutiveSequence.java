// Problem: Longest Consecutive Sequence (LeetCode 128)
// Link: https://leetcode.com/problems/longest-consecutive-sequence/
// Idea: Put all numbers in a set. Only start counting at numbers whose
// predecessor is absent (sequence starts) — avoids O(n^2). Each number
// visited once. O(n).

import java.util.*;

public class LongestConsecutiveSequence {

    public static int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int x : nums) set.add(x);
        int best = 0;
        for (int x : set) {
            if (!set.contains(x - 1)) { // x is a sequence start
                int len = 1;
                while (set.contains(x + len)) len++;
                best = Math.max(best, len);
            }
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(longestConsecutive(new int[]{100, 4, 200, 1, 3, 2})); // 4
        System.out.println(longestConsecutive(new int[]{0, 3, 7, 2, 5, 8, 4, 6, 0, 1})); // 9
    }
}
