// Problem: Maximum Sum Circular Subarray (LeetCode 918)
// Link: https://leetcode.com/problems/maximum-sum-circular-subarray/
// Idea: Answer = max( normal max subarray, total - min subarray ).
// The circular case wraps around = everything except the minimum subarray.
// Edge: if all negative, min subarray == whole array -> use normal result.
// O(n), O(1).

public class MaximumSumCircularSubarray {

    public static int maxSubarraySumCircular(int[] nums) {
        int total = 0, maxSum = Integer.MIN_VALUE, minSum = Integer.MAX_VALUE;
        int curMax = 0, curMin = 0;
        for (int x : nums) {
            total += x;
            curMax = Math.max(x, curMax + x);
            maxSum = Math.max(maxSum, curMax);
            curMin = Math.min(x, curMin + x);
            minSum = Math.min(minSum, curMin);
        }
        return maxSum > 0 ? Math.max(maxSum, total - minSum) : maxSum;
    }

    public static void main(String[] args) {
        System.out.println(maxSubarraySumCircular(new int[]{1, -2, 3, -1})); // 4
        System.out.println(maxSubarraySumCircular(new int[]{5, -3, 5}));    // 10
        System.out.println(maxSubarraySumCircular(new int[]{-3, -1, -2}));  // -1
    }
}
