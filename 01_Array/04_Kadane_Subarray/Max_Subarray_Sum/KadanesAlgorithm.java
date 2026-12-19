// Problem: Kadane's Algorithm (GeeksforGeeks)
// Link: https://www.geeksforgeeks.org/problems/kadanes-algorithm-1587115620/1
// Idea: Same core as Maximum Subarray — running sum restarts when going
// negative. Included here to show the classic GFG formulation plus the
// optional "print the subarray" variant.

public class KadanesAlgorithm {

    public static long maxSubarraySum(int[] arr) {
        long cur = arr[0], best = arr[0];
        for (int i = 1; i < arr.length; i++) {
            cur = Math.max(arr[i], cur + arr[i]);
            best = Math.max(best, cur);
        }
        return best;
    }

    // Variant: also return start/end indices of the best subarray.
    public static int[] maxSubarrayWithIndices(int[] arr) {
        int cur = arr[0], best = arr[0], start = 0, end = 0;
        int curStart = 0;
        for (int i = 1; i < arr.length; i++) {
            if (cur + arr[i] < arr[i]) {
                cur = arr[i];
                curStart = i;
            } else {
                cur += arr[i];
            }
            if (cur > best) {
                best = cur;
                start = curStart;
                end = i;
            }
        }
        return new int[]{start, end, best};
    }

    public static void main(String[] args) {
        System.out.println(maxSubarraySum(new int[]{1, -2, 3, 4, -1, 2})); // 8
        int[] r = maxSubarrayWithIndices(new int[]{1, -2, 3, 4, -1, 2});
        System.out.println("indices " + r[0] + ".." + r[1] + " sum " + r[2]);
    }
}
