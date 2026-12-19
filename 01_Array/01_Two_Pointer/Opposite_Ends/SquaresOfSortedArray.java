// Problem: Squares of a Sorted Array (LeetCode 977)
// Link: https://leetcode.com/problems/squares-of-a-sorted-array/
// Idea: Squaring breaks order because negatives flip. Put one pointer at
// each end of the sorted input; the largest square always comes from one
// of the ends, so fill the result from the back. O(n) time, O(1) extra.

public class SquaresOfSortedArray {

    public static int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        int left = 0, right = n - 1, idx = n - 1;
        while (left <= right) {
            int l = nums[left] * nums[left];
            int r = nums[right] * nums[right];
            if (l >= r) {
                res[idx--] = l;
                left++;
            } else {
                res[idx--] = r;
                right--;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        int[] nums = {-4, -1, 0, 3, 10};
        for (int x : sortedSquares(nums)) System.out.print(x + " ");
        System.out.println(); // 0 1 9 16 100
    }
}
