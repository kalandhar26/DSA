// Problem: Remove Duplicates from Sorted Array (LeetCode 26)
// Link: https://leetcode.com/problems/remove-duplicates-from-sorted-array/
// Idea: Fast pointer writes, slow pointer tracks the last kept position.
// Since input is sorted, duplicates are adjacent — skip them. O(n), O(1).

public class RemoveDuplicatesFromSortedArray {

    public static int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;
        int slow = 1;
        for (int fast = 1; fast < nums.length; fast++) {
            if (nums[fast] != nums[slow - 1]) {
                nums[slow++] = nums[fast];
            }
        }
        return slow;
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 2, 2, 3};
        int k = removeDuplicates(nums);
        for (int i = 0; i < k; i++) System.out.print(nums[i] + " ");
        System.out.println(); // 1 2 3
    }
}
