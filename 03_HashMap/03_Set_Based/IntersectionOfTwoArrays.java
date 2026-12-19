// Problem: Intersection of Two Arrays (LeetCode 349)
// Link: https://leetcode.com/problems/intersection-of-two-arrays/
// Idea: Put nums1 in a set; scan nums2 collecting values present in the set,
// dedup via a result set. O(n + m).

import java.util.*;

public class IntersectionOfTwoArrays {

    public static int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set1 = new HashSet<>();
        for (int x : nums1) set1.add(x);
        Set<Integer> res = new LinkedHashSet<>();
        for (int x : nums2) {
            if (set1.contains(x)) res.add(x);
        }
        return res.stream().mapToInt(Integer::intValue).toArray();
    }

    public static void main(String[] args) {
        int[] res = intersection(new int[]{1, 2, 2, 1}, new int[]{2, 2});
        for (int x : res) System.out.print(x + " ");
        System.out.println(); // 2
    }
}
