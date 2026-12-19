// Problem: Maximum Sum Subarray of Size K (GeeksforGeeks)
// Link: https://www.geeksforgeeks.org/problems/max-sum-subarray-of-size-k5313/1
// Idea: Slide a fixed window of size k. Add the new element, subtract the
// one leaving the window; track the max window sum. O(n), O(1).

public class MaximumSumSubarrayOfSizeK {

    public static int maxSum(int[] arr, int k) {
        int sum = 0, best = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            if (i >= k) sum -= arr[i - k];
            if (i >= k - 1) best = Math.max(best, sum);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(maxSum(new int[]{1, 4, 2, 10, 2, 3, 1, 0, 20}, 4)); // 24
    }
}
