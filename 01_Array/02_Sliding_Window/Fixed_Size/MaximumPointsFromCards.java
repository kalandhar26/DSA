// Problem: Maximum Points You Can Obtain from Cards (LeetCode 1423)
// Link: https://leetcode.com/problems/maximum-points-you-can-obtain-from-cards/
// Idea: You take k cards from the ends, so you skip a contiguous block of
// n-k cards in the middle. Maximize taken sum = total - min subarray sum of
// size n-k. Fixed-size sliding window minimum. O(n).

public class MaximumPointsFromCards {

    public static int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;
        int window = n - k;
        int total = 0;
        for (int x : cardPoints) total += x;
        if (window == 0) return total;
        int sum = 0, minWindow = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            sum += cardPoints[i];
            if (i >= window) sum -= cardPoints[i - window];
            if (i >= window - 1) minWindow = Math.min(minWindow, sum);
        }
        return total - minWindow;
    }

    public static void main(String[] args) {
        System.out.println(maxScore(new int[]{1, 2, 3, 4, 5, 6, 1}, 3)); // 12
    }
}
