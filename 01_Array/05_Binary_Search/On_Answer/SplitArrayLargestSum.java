// Problem: Split Array Largest Sum (LeetCode 410)
// Link: https://leetcode.com/problems/split-array-largest-sum/
// Idea: Binary search on the largest subarray sum. For limit L, count how
// many subarrays needed (greedy accumulate); feasible if count <= m.
// Answer = smallest feasible L. O(n log sum).

public class SplitArrayLargestSum {

    public static int splitArray(int[] nums, int m) {
        int lo = 0, hi = 0;
        for (int x : nums) {
            lo = Math.max(lo, x);
            hi += x;
        }
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (countSubarrays(nums, mid) <= m) hi = mid;
            else lo = mid + 1;
        }
        return lo;
    }

    static int countSubarrays(int[] nums, int limit) {
        int count = 1, sum = 0;
        for (int x : nums) {
            if (sum + x > limit) {
                count++;
                sum = 0;
            }
            sum += x;
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(splitArray(new int[]{7, 2, 5, 10, 8}, 2)); // 18
    }
}
