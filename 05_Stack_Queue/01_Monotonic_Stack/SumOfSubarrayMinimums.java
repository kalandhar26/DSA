// Problem: Sum of Subarray Minimums (LeetCode 907)
// Link: https://leetcode.com/problems/sum-of-subarray-minimums/
// Idea: For each element, find distance to previous smaller (left) and next
// smaller (right) via monotonic stack. It is the minimum of left*(right-left-1)
// subarrays; contribution = value * count. Sum mod 1e9+7. O(n).

import java.util.*;

public class SumOfSubarrayMinimums {

    public static int sumSubarrayMins(int[] arr) {
        int n = arr.length;
        int[] left = new int[n], right = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();
        // previous smaller element (strictly)
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && arr[stack.peek()] >= arr[i]) stack.pop();
            left[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }
        stack.clear();
        // next smaller element
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && arr[stack.peek()] > arr[i]) stack.pop();
            right[i] = stack.isEmpty() ? n : stack.peek();
            stack.push(i);
        }
        long sum = 0;
        int mod = 1_000_000_007;
        for (int i = 0; i < n; i++) {
            long count = (long) (i - left[i]) * (right[i] - i);
            sum = (sum + arr[i] * count) % mod;
        }
        return (int) sum;
    }

    public static void main(String[] args) {
        System.out.println(sumSubarrayMins(new int[]{3, 1, 2, 4})); // 17
        System.out.println(sumSubarrayMins(new int[]{11, 81, 94, 43, 3})); // 444
    }
}
