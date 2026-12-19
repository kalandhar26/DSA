// Problem: Range Module (LeetCode 715)
// Link: https://leetcode.com/problems/range-module/
// Idea: Maintain sorted set of disjoint [start,end) intervals. addRange
// merges overlapping/adjacent intervals; removeRange splits/erases;
// query checks coverage. TreeMap gives O(log n) neighbor lookup.

import java.util.*;

public class RangeModule {

    // map start -> end, disjoint sorted intervals
    private TreeMap<Integer, Integer> intervals;

    public RangeModule() { intervals = new TreeMap<>(); }

    public void addRange(int left, int right) {
        // find interval that may overlap or be adjacent
        Map.Entry<Integer, Integer> floor = intervals.floorEntry(left);
        if (floor != null && floor.getValue() >= left) {
            left = floor.getKey();
            right = Math.max(right, floor.getValue());
            intervals.remove(floor.getKey());
        }
        // remove all intervals fully inside [left,right)
        while (true) {
            Map.Entry<Integer, Integer> next = intervals.ceilingEntry(left);
            if (next == null || next.getKey() >= right) break;
            right = Math.max(right, next.getValue());
            intervals.remove(next.getKey());
        }
        // merge with following interval if adjacent
        Map.Entry<Integer, Integer> next = intervals.ceilingEntry(left);
        if (next != null && next.getKey() == right) {
            right = next.getValue();
            intervals.remove(next.getKey());
        }
        intervals.put(left, right);
    }

    public boolean queryRange(int left, int right) {
        Map.Entry<Integer, Integer> e = intervals.floorEntry(left);
        return e != null && e.getValue() >= right;
    }

    public void removeRange(int left, int right) {
        // split/trim intervals overlapping [left,right)
        List<int[]> toRemove = new ArrayList<>();
        List<int[]> toAdd = new ArrayList<>();
        for (Map.Entry<Integer, Integer> e : intervals.subMap(left, true, right, true).entrySet()) {
            int s = e.getKey(), en = e.getValue();
            toRemove.add(new int[]{s, en});
            if (s < left) toAdd.add(new int[]{s, left});
            if (en > right) toAdd.add(new int[]{right, en});
        }
        // also check interval starting before left that extends into range
        Map.Entry<Integer, Integer> floor = intervals.floorEntry(left - 1);
        if (floor != null && floor.getValue() > left) {
            int s = floor.getKey(), en = floor.getValue();
            toRemove.add(new int[]{s, en});
            if (s < left) toAdd.add(new int[]{s, left});
            if (en > right) toAdd.add(new int[]{right, en});
        }
        for (int[] iv : toRemove) intervals.remove(iv[0]);
        for (int[] iv : toAdd) intervals.put(iv[0], iv[1]);
    }

    public static void main(String[] args) {
        RangeModule rm = new RangeModule();
        rm.addRange(1, 5);
        System.out.println(rm.queryRange(1, 4));  // true
        System.out.println(rm.queryRange(2, 6));  // false
        rm.addRange(3, 8);
        System.out.println(rm.queryRange(2, 6));  // true
        rm.removeRange(4, 6);
        System.out.println(rm.queryRange(2, 4));  // true
        System.out.println(rm.queryRange(4, 6));  // false
        System.out.println(rm.queryRange(5, 6));  // false? 5-6 partially removed
    }
}
