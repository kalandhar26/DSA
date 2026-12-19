// Problem: Hand of Straights (LeetCode 846)
// Link: https://leetcode.com/problems/hand-of-straights/
// Idea: Group cards into hands of `groupSize` consecutive values. Sort;
// greedily take the smallest card and require the next groupSize-1 cards
// to be exactly consecutive. Use a frequency TreeMap. O(n log n).

import java.util.*;

public class HandOfStraights {

    public static boolean isPossible(int[] hand, int groupSize) {
        if (hand.length % groupSize != 0) return false;
        TreeMap<Integer, Integer> freq = new TreeMap<>();
        for (int card : hand) freq.merge(card, 1, Integer::sum);
        while (!freq.isEmpty()) {
            int start = freq.firstKey();
            for (int i = 0; i < groupSize; i++) {
                int card = start + i;
                Integer cnt = freq.get(card);
                if (cnt == null) return false;
                if (cnt == 1) freq.remove(card);
                else freq.put(card, cnt - 1);
            }
        }
        return true;
    }

    public static void main(String[] args) {
        // groups: [1,2,3] [2,3,4] [6,7,8] -> all consecutive -> true
        System.out.println(isPossible(new int[]{1,2,3,6,2,3,4,7,8}, 3)); // true
        System.out.println(isPossible(new int[]{1,2,3,4,5}, 4));          // false
        // two groups of [1,2,3] -> true
        System.out.println(isPossible(new int[]{1,1,2,2,3,3}, 3));        // true
    }
}
