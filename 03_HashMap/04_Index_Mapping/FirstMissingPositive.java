// Problem: First Missing Positive (LeetCode 41)
// Link: https://leetcode.com/problems/first-missing-positive/
// Idea: The answer is in [1, n+1]. Use index mapping: place each value v
// (1<=v<=n) at index v-1 by swapping. Then scan for the first index whose
// value doesn't match index+1. O(n), O(1).

public class FirstMissingPositive {

    public static int firstMissingPositive(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            while (nums[i] >= 1 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                int j = nums[i] - 1;
                int tmp = nums[i];
                nums[i] = nums[j];
                nums[j] = tmp;
            }
        }
        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1) return i + 1;
        }
        return n + 1;
    }

    public static void main(String[] args) {
        System.out.println(firstMissingPositive(new int[]{1, 2, 0}));     // 3
        System.out.println(firstMissingPositive(new int[]{3, 4, -1, 1})); // 2
        System.out.println(firstMissingPositive(new int[]{7, 8, 9, 11, 12})); // 1
    }
}
