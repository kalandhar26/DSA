// Problem: Sort Colors / Dutch National Flag (LeetCode 75)
// Link: https://leetcode.com/problems/sort-colors/
// Idea: Three pointers — `low` for 0s, `mid` scanning, `high` for 2s.
// 0 swaps to low++, 2 swaps to high--, 1 just advances mid. One pass, O(1).

public class SortColors {

    public static void sortColors(int[] nums) {
        int low = 0, mid = 0, high = nums.length - 1;
        while (mid <= high) {
            if (nums[mid] == 0) {
                int tmp = nums[low]; nums[low] = nums[mid]; nums[mid] = tmp;
                low++; mid++;
            } else if (nums[mid] == 2) {
                int tmp = nums[mid]; nums[mid] = nums[high]; nums[high] = tmp;
                high--; // don't advance mid — swapped element is unexamined
            } else {
                mid++;
            }
        }
    }

    public static void main(String[] args) {
        int[] nums = {2, 0, 2, 1, 1, 0};
        sortColors(nums);
        for (int x : nums) System.out.print(x + " ");
        System.out.println(); // 0 0 1 1 2 2
    }
}
