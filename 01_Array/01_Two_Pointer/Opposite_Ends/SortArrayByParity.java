// Problem: Sort Array By Parity (LeetCode 905)
// Link: https://leetcode.com/problems/sort-array-by-parity/
// Idea: Two pointers. `even` finds the next even slot, `odd` scans for an
// odd number; when an odd sits in an even slot, swap them forward.
// O(n) time, O(1) space.

public class SortArrayByParity {

    public static int[] sortArrayByParity(int[] nums) {
        int even = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] % 2 == 0) {
                int tmp = nums[even];
                nums[even] = nums[i];
                nums[i] = tmp;
                even++;
            }
        }
        return nums;
    }

    public static void main(String[] args) {
        int[] nums = {3, 1, 2, 4};
        for (int x : sortArrayByParity(nums)) System.out.print(x + " ");
        System.out.println(); // 2 4 3 1  (order inside groups may vary)
    }
}
