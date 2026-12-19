// Problem: Smallest Range Covering Elements from K Lists (LeetCode 632)
// Link: https://leetcode.com/problems/smallest-range-covering-elements-from-k-lists/
// Idea: Min-heap of current heads (one per list). Range = [min head, max
// seen]. Each step: record range, then advance the list that OWNS the min
// head (increases the minimum). Track best range. O(total log k).

import java.util.*;

public class SmallestRangeCoveringElements {

    public static int[] smallestRange(List<List<Integer>> nums) {
        int k = nums.size();
        // heap entries: [value, listIndex, elementIndex]
        PriorityQueue<int[]> heap = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        int maxVal = Integer.MIN_VALUE;
        for (int i = 0; i < k; i++) {
            heap.offer(new int[]{nums.get(i).get(0), i, 0});
            maxVal = Math.max(maxVal, nums.get(i).get(0));
        }
        int[] best = {0, Integer.MAX_VALUE};
        while (heap.size() == k) {
            int[] top = heap.poll();
            int lo = top[0], hi = maxVal;
            if (hi - lo < best[1] - best[0]) best = new int[]{lo, hi};
            int nextIdx = top[2] + 1;
            if (nextIdx < nums.get(top[1]).size()) {
                int v = nums.get(top[1]).get(nextIdx);
                heap.offer(new int[]{v, top[1], nextIdx});
                maxVal = Math.max(maxVal, v);
            } else {
                break; // a list exhausted -> can't cover all k
            }
        }
        return best;
    }

    public static void main(String[] args) {
        List<List<Integer>> nums = Arrays.asList(
            Arrays.asList(4, 10),
            Arrays.asList(6, 8),
            Arrays.asList(2, 3)
        );
        System.out.println(Arrays.toString(smallestRange(nums))); // [6, 8]
    }
}
