// Problem: Find Pivot Index (LeetCode 724)
// Link: https://leetcode.com/problems/find-pivot-index/
// Idea: Pivot = left sum equals right sum. Total sum S; walk once keeping
// running left sum — pivot exists where leftSum == S - leftSum - nums[i].
// O(n), O(1).

public class FindPivotIndex {

    public static int pivotIndex(int[] nums) {
        int total = 0;
        for (int x : nums) total += x;
        int left = 0;
        for (int i = 0; i < nums.length; i++) {
            if (left == total - left - nums[i]) return i;
            left += nums[i];
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(pivotIndex(new int[]{1, 7, 3, 6, 5, 6})); // 3
        System.out.println(pivotIndex(new int[]{1, 2, 3}));          // -1
    }
}
