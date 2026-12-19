// Problem: Squares of Sorted Array (LeetCode 977)
// Link: https://leetcode.com/problems/squares-of-a-sorted-array/
// Idea: Squaring flips the order of negatives, so sort the squares after
// mapping. Simpler alternative to the two-pointer version in Opposite_Ends.
// O(n log n) time.

import java.util.Arrays;

public class SquaresOfSortedArray {

    public static int[] sortedSquares(int[] nums) {
        int[] res = new int[nums.length];
        for (int i = 0; i < nums.length; i++) res[i] = nums[i] * nums[i];
        Arrays.sort(res);
        return res;
    }

    public static void main(String[] args) {
        for (int x : sortedSquares(new int[]{-4, -1, 0, 3, 10}))
            System.out.print(x + " ");
        System.out.println(); // 0 1 9 16 100
    }
}
