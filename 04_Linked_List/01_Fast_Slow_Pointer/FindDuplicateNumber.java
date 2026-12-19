// Problem: Find the Duplicate Number — Floyd's view (LeetCode 287)
// Link: https://leetcode.com/problems/find-the-duplicate-number/
// Idea: nums[i] defines a "next" pointer -> a functional graph with exactly
// one cycle whose entry is the duplicate. Tortoise/hare finds it in O(1)
// space. (Same math as FindDuplicateNumber.java in HashMap/Index_Mapping.)

public class FindDuplicateNumber {

    public static int findDuplicate(int[] nums) {
        int slow = nums[0], fast = nums[0];
        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);
        slow = nums[0];
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }
        return slow;
    }

    public static void main(String[] args) {
        System.out.println(findDuplicate(new int[]{1, 3, 4, 2, 2})); // 2
        System.out.println(findDuplicate(new int[]{3, 1, 3, 4, 2})); // 3
    }
}
