// Problem: Missing Number (LeetCode 268)
// Link: https://leetcode.com/problems/missing-number/
// Idea: XOR all indices 0..n with all array values — pairs cancel, missing
// remains. O(n), O(1).

public class MissingNumber {

    public static int missingNumber(int[] nums) {
        int xor = 0;
        for (int i = 0; i < nums.length; i++) xor ^= i ^ nums[i];
        return xor ^ nums.length;
    }

    public static void main(String[] args) {
        System.out.println(missingNumber(new int[]{3,0,1})); // 2
        System.out.println(missingNumber(new int[]{0,1}));   // 2
        System.out.println(missingNumber(new int[]{9,6,4,2,3,5,7,0,1})); // 8
    }
}
