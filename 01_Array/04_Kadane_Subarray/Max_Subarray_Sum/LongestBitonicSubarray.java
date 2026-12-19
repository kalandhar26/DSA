// Problem: Longest Bitonic Subarray (GeeksforGeeks)
// Link: https://www.geeksforgeeks.org/dsa/maximum-length-bitonic-subarray/
// Idea: Bitonic = increases then decreases. Compute LIS ending at each i
// (up[i]) and LDS starting at each i (down[i]); answer = max(up[i]+down[i]-1).
// O(n^2) DP acceptable for moderate n.

public class LongestBitonicSubarray {

    public static int longestBitonic(int[] arr) {
        int n = arr.length;
        int[] inc = new int[n], dec = new int[n];
        for (int i = 0; i < n; i++) {
            inc[i] = 1;
            for (int j = 0; j < i; j++)
                if (arr[j] < arr[i]) inc[i] = Math.max(inc[i], inc[j] + 1);
        }
        for (int i = n - 1; i >= 0; i--) {
            dec[i] = 1;
            for (int j = n - 1; j > i; j--)
                if (arr[j] < arr[i]) dec[i] = Math.max(dec[i], dec[j] + 1);
        }
        int best = 1;
        for (int i = 0; i < n; i++) best = Math.max(best, inc[i] + dec[i] - 1);
        return best;
    }

    public static void main(String[] args) {
        System.out.println(longestBitonic(new int[]{1, 15, 51, 45, 33, 100, 99, 67, 35, 33, 62, 56, 70}));
        // e.g. 1,15,51,100,99,67,35,33 is a valid bitonic run of length 8
    }
}
