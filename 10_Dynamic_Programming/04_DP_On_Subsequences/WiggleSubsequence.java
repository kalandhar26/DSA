// Problem: Wiggle Subsequence (LeetCode 376)
// Link: https://leetcode.com/problems/wiggle-subsequence/
// Idea: Track up[i] = longest wiggle ending with rise at i, down[i] = ending
// with fall. up[i] = max(up[i-1], down[i-1]+1) if nums[i]>nums[i-1]; etc.
// O(n).

public class WiggleSubsequence {

    public static int wiggleMaxLength(int[] nums) {
        int n = nums.length;
        if (n < 2) return n;
        int up = 1, down = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i] > nums[i - 1]) {
                up = Math.max(up, down + 1);
            } else if (nums[i] < nums[i - 1]) {
                down = Math.max(down, up + 1);
            }
        }
        return Math.max(up, down);
    }

    public static void main(String[] args) {
        System.out.println(wiggleMaxLength(new int[]{1,7,4,9,2,5})); // 6
        System.out.println(wiggleMaxLength(new int[]{1,2,3,4}));    // 2
    }
}
