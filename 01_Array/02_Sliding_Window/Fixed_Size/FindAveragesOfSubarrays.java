// Problem: Find Averages of Subarrays of Size K (LeetCode 643)
// Link: https://leetcode.com/problems/maximum-average-subarray-i/
// Idea: Same fixed window — keep a running sum, emit sum/k for each full
// window. O(n), O(1) extra (output array excluded).

import java.util.Arrays;

public class FindAveragesOfSubarrays {

    public static double[] findMaxAverage(int[] nums, int k) {
        double[] res = new double[nums.length - k + 1];
        double sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            if (i >= k) sum -= nums[i - k];
            if (i >= k - 1) res[i - k + 1] = sum / k;
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(findMaxAverage(new int[]{1, 12, -5, -6, 50, 3}, 4)));
        // [1.0, 2.75, 11.25, 12.75]
    }
}
