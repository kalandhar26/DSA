// Problem: Move Zeroes (LeetCode 283)
// Link: https://leetcode.com/problems/move-zeroes/
// Idea: Slow pointer = next slot for a non-zero. Scan with fast pointer;
// whenever a non-zero appears, swap/place it at slow. Zeros bubble to end.
// O(n), O(1).

public class MoveZeroes {

    public static void moveZeroes(int[] nums) {
        int slow = 0;
        for (int fast = 0; fast < nums.length; fast++) {
            if (nums[fast] != 0) {
                int tmp = nums[slow];
                nums[slow] = nums[fast];
                nums[fast] = tmp;
                slow++;
            }
        }
    }

    public static void main(String[] args) {
        int[] nums = {0, 1, 0, 3, 12};
        moveZeroes(nums);
        for (int x : nums) System.out.print(x + " ");
        System.out.println(); // 1 3 12 0 0
    }
}
