// Problem: Longest Subarray With Sum K (GeeksforGeeks — positives only)
// Link: https://www.geeksforgeeks.org/problems/longest-sub-array-with-sum-k0809/1
// Idea: All elements positive -> classic sliding window: expand right until
// sum >= k, shrink left while sum > k; when sum == k record length.
// O(n). (Hashmap version needed if negatives allowed.)

public class LongestSubarrayWithSumK {

    public static int longestSubarrayWithSumK(int[] arr, int k) {
        int left = 0, sum = 0, best = 0;
        for (int right = 0; right < arr.length; right++) {
            sum += arr[right];
            while (sum > k) sum -= arr[left++];
            if (sum == k) best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(longestSubarrayWithSumK(new int[]{1, 2, 3, 4, 5}, 9)); // 2? [4,5]
        System.out.println(longestSubarrayWithSumK(new int[]{1, -1, 5, -2, 3}, 3)); // hashmap needed
    }
}
