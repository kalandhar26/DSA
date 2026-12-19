// Problem: Longest Bitonic Subsequence (GFG)
// Link: https://www.geeksforgeeks.org/longest-bitonic-subsequence-dp-15/
// Idea: Bitonic = increasing then decreasing. Compute LIS ending at i
// (left[i]) and LDS starting at i (right[i]); answer = max(left[i]+right[i]-1).
// O(n^2).

public class LongestBitonicSubsequence {

    public static int longestBitonic(int[] arr) {
        int n = arr.length;
        int[] inc = new int[n], dec = new int[n];
        java.util.Arrays.fill(inc, 1);
        java.util.Arrays.fill(dec, 1);
        // inc[i] = LIS ending at i
        for (int i = 0; i < n; i++)
            for (int j = 0; j < i; j++)
                if (arr[j] < arr[i]) inc[i] = Math.max(inc[i], inc[j] + 1);
        // dec[i] = longest decreasing starting at i (scan from right)
        for (int i = n - 1; i >= 0; i--)
            for (int j = i + 1; j < n; j++)
                if (arr[j] < arr[i]) dec[i] = Math.max(dec[i], dec[j] + 1);
        int best = 0;
        for (int i = 0; i < n; i++) best = Math.max(best, inc[i] + dec[i] - 1);
        return best;
    }

    public static void main(String[] args) {
        System.out.println(longestBitonic(new int[]{1,2,3,4,5,6,7,8,9})); // 9 (all increasing counts as bitonic)
        System.out.println(longestBitonic(new int[]{3,1,4,2,5,6}));       // 5? verify
    }
}
