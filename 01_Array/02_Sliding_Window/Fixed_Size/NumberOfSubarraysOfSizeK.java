// Problem: Number of Sub-arrays of Size K and Avg >= Threshold (LeetCode 1343)
// Link: https://leetcode.com/problems/number-of-sub-arrays-of-size-k-and-average-greater-than-or-equal-to-threshold/
// Idea: avg >= threshold  <=>  sum >= threshold*k. Slide a size-k window,
// keep running sum, count windows meeting the bound. O(n).

public class NumberOfSubarraysOfSizeK {

    public static int numOfSubarrays(int[] arr, int k, int threshold) {
        long target = (long) threshold * k;
        long sum = 0;
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            if (i >= k) sum -= arr[i - k];
            if (i >= k - 1 && sum >= target) count++;
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(numOfSubarrays(new int[]{2, 2, 2, 1, 2, 2, 1, 2, 1, 2}, 4, 2)); // 6
    }
}
