// Problem: Next Greater Element I (LeetCode 496)
// Link: https://leetcode.com/problems/next-greater-element-i/
// Idea: Monotonic decreasing stack over nums2 gives each element's NGE;
// store in a map, then answer queries for nums1. O(n + m).

import java.util.*;

public class NextGreaterElementI {

    public static int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Map<Integer, Integer> nge = new HashMap<>();
        Deque<Integer> stack = new ArrayDeque<>();
        for (int x : nums2) {
            while (!stack.isEmpty() && stack.peek() < x) {
                nge.put(stack.pop(), x);
            }
            stack.push(x);
        }
        int[] res = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            res[i] = nge.getOrDefault(nums1[i], -1);
        }
        return res;
    }

    public static void main(String[] args) {
        int[] res = nextGreaterElement(new int[]{4, 1, 2}, new int[]{1, 3, 4, 2});
        for (int x : res) System.out.print(x + " ");
        System.out.println(); // -1 3 -1
    }
}
