// Problem: House Robber II (LeetCode 213)
// Link: https://leetcode.com/problems/house-robber-ii/
// Idea: Circular array — first and last house are adjacent. Solve linear
// robber twice: exclude first house, exclude last house; take max.
// O(n).

public class HouseRobberII {

    public static int rob(int[] nums) {
        int n = nums.length;
        if (n == 1) return nums[0];
        if (n == 2) return Math.max(nums[0], nums[1]);
        return Math.max(robRange(nums, 0, n - 2), robRange(nums, 1, n - 1));
    }

    // linear robber on [lo, hi]
    private static int robRange(int[] nums, int lo, int hi) {
        int prev2 = 0, prev1 = 0;
        for (int i = lo; i <= hi; i++) {
            int cur = Math.max(prev1, nums[i] + prev2);
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }

    public static void main(String[] args) {
        System.out.println(rob(new int[]{2,3,2}));       // 3
        System.out.println(rob(new int[]{1,2,3,1}));     // 4
        System.out.println(rob(new int[]{1,2,3}));       // 3
    }
}
