// Problem: Fruit Into Baskets (LeetCode 904)
// Link: https://leetcode.com/problems/fruit-into-baskets/
// Idea: Longest subarray with at most 2 distinct values. Slide right,
// count fruit types in a map; when >2, shrink left until back to 2.
// O(n) time.

import java.util.*;

public class FruitIntoBaskets {

    public static int totalFruit(int[] fruits) {
        Map<Integer, Integer> count = new HashMap<>();
        int left = 0, best = 0;
        for (int right = 0; right < fruits.length; right++) {
            count.merge(fruits[right], 1, Integer::sum);
            while (count.size() > 2) {
                int f = fruits[left++];
                count.merge(f, -1, Integer::sum);
                if (count.get(f) == 0) count.remove(f);
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(totalFruit(new int[]{1, 2, 1}));                 // 3
        System.out.println(totalFruit(new int[]{0, 1, 2, 2}));             // 3
        System.out.println(totalFruit(new int[]{1, 2, 3, 2, 2}));           // 4
    }
}
