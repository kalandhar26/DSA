// Problem: Insert Delete GetRandom O(1) (LeetCode 380)
// Link: https://leetcode.com/problems/insert-delete-getrandom-o1/
// Idea: Keep a list for O(1) random access and a map value->index for O(1)
// removal: on remove, swap the element with the LAST one and pop, updating
// the swapped element's index in the map. All ops O(1).

import java.util.*;

public class InsertDeleteGetRandom {

    static class RandomizedSet {
        private final List<Integer> vals = new ArrayList<>();
        private final Map<Integer, Integer> index = new HashMap<>();
        private final Random rand = new Random();

        boolean insert(int val) {
            if (index.containsKey(val)) return false;
            index.put(val, vals.size());
            vals.add(val);
            return true;
        }

        boolean remove(int val) {
            if (!index.containsKey(val)) return false;
            int i = index.get(val), last = vals.get(vals.size() - 1);
            vals.set(i, last);
            index.put(last, i);
            vals.remove(vals.size() - 1);
            index.remove(val);
            return true;
        }

        int getRandom() {
            return vals.get(rand.nextInt(vals.size()));
        }
    }

    public static void main(String[] args) {
        RandomizedSet rs = new RandomizedSet();
        rs.insert(1); rs.insert(2); rs.insert(3);
        System.out.println(rs.remove(1));      // true
        System.out.println(rs.insert(1));      // true (re-insert allowed)
        System.out.println(rs.getRandom());    // one of {1,2,3}
    }
}
