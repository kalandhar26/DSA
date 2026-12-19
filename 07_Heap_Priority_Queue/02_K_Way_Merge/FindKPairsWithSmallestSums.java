// Problem: Find K Pairs with Smallest Sums (LeetCode 373)
// Link: https://leetcode.com/problems/find-k-pairs-with-smallest-sums/
// Idea: Min-heap of (sum, i, j) seeded with (0,0); pop min, push (i+1,j)
// and (i,j+1) — with a visited set to avoid duplicates. O(k log k).

import java.util.*;

public class FindKPairsWithSmallestSums {

    static class Item {
        int sum, i, j;
        Item(int s, int i, int j) { sum = s; this.i = i; this.j = j; }
    }

    public static List<int[]> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        PriorityQueue<Item> heap = new PriorityQueue<>(Comparator.comparingInt(a -> a.sum));
        Set<Long> visited = new HashSet<>();
        heap.offer(new Item(nums1[0] + nums2[0], 0, 0));
        visited.add(0L);
        List<int[]> res = new ArrayList<>();
        while (!heap.isEmpty() && res.size() < k) {
            Item it = heap.poll();
            res.add(new int[]{nums1[it.i], nums2[it.j]});
            // push neighbors
            long key;
            if (it.i + 1 < nums1.length) {
                key = (long) (it.i + 1) * nums2.length + it.j;
                if (visited.add(key)) heap.offer(new Item(nums1[it.i + 1] + nums2[it.j], it.i + 1, it.j));
            }
            if (it.j + 1 < nums2.length) {
                key = (long) it.i * nums2.length + (it.j + 1);
                if (visited.add(key)) heap.offer(new Item(nums1[it.i] + nums2[it.j + 1], it.i, it.j + 1));
            }
        }
        return res;
    }

    public static void main(String[] args) {
        List<int[]> res = kSmallestPairs(new int[]{1,7,11}, new int[]{2,4,6}, 3);
        for (int[] p : res) System.out.println(Arrays.toString(p)); // [1,2] [1,4] [1,6]
    }
}
