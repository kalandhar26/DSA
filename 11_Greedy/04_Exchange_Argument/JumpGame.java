// Problem: Jump Game (LeetCode 55)
// Link: https://leetcode.com/problems/jump-game/
// Idea: Greedy — track farthest reachable index. If at any i, farthest < i,
// we can't reach i => false. Reach last index => true. O(n).

public class JumpGame {

    public static boolean canJump(int[] nums) {
        int farthest = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > farthest) return false; // can't reach i
            farthest = Math.max(farthest, i + nums[i]);
            if (farthest >= nums.length - 1) return true;
        }
        return farthest >= nums.length - 1;
    }

    public static void main(String[] args) {
        System.out.println(canJump(new int[]{2,3,1,1,4})); // true
        System.out.println(canJump(new int[]{3,2,1,0,4})); // false
    }
}
