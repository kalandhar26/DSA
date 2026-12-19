// Problem: Next Greater Element II (LeetCode 503)
// Link: https://leetcode.com/problems/next-greater-element-ii/
// Idea: Circular array — scan nums twice (conceptually), monotonic stack.
// Elements popped in the second pass wrap around. Answer -1 if none. O(n).

import java.util.*;

public class NextGreaterElementII {

    public static int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        Arrays.fill(res, -1);
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < 2 * n; i++) {
            int x = nums[i % n];
            while (!stack.isEmpty() && nums[stack.peek()] < x) {
                res[stack.pop()] = x;
            }
            if (i < n) stack.push(i);
        }
        return res;
    }

    public static void main(String[] args) {
        int[] res = nextGreaterElements(new int[]{1, 2, 1});
        for (int x : res) System.out.print(x + " ");
        System.out.println(); // 2 -1 2
    }
}
