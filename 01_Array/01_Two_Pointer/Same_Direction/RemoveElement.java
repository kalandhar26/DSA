// Problem: Remove Element (LeetCode 27)
// Link: https://leetcode.com/problems/remove-element/
// Idea: Same fast/slow idea as remove-duplicates: slow counts kept elements.
// Copy every element != val to position `slow`. O(n), O(1).

public class RemoveElement {

    public static int removeElement(int[] nums, int val) {
        int slow = 0;
        for (int fast = 0; fast < nums.length; fast++) {
            if (nums[fast] != val) {
                nums[slow++] = nums[fast];
            }
        }
        return slow;
    }

    public static void main(String[] args) {
        int[] nums = {3, 2, 2, 3, 1};
        int k = removeElement(nums, 3);
        for (int i = 0; i < k; i++) System.out.print(nums[i] + " ");
        System.out.println(); // 2 2 1
    }
}
