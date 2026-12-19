// Problem: Find the Duplicate Number (LeetCode 287)
// Link: https://leetcode.com/problems/find-the-duplicate-number/
// Idea: Floyd's cycle detection on the "array as linked list" — nums[i]
// points to index nums[i]; the duplicate creates a cycle. Slow/fast pointers
// find entry. O(n), O(1) space, no modification.

public class FindDuplicateNumber {

    public static int findDuplicate(int[] nums) {
        int slow = nums[0], fast = nums[0];
        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);
        // find cycle entry
        slow = nums[0];
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }
        return slow;
    }

    public static void main(String[] args) {
        System.out.println(findDuplicate(new int[]{1,3,4,2,2})); // 2
        System.out.println(findDuplicate(new int[]{3,1,3,4,2})); // 3
    }
}
