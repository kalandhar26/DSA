// Problem: Single Number (LeetCode 136)
// Link: https://leetcode.com/problems/single-number/
// Idea: x^x=0, x^0=x. XOR all numbers — pairs cancel, single remains.
// O(n), O(1).

public class SingleNumber {

    public static int singleNumber(int[] nums) {
        int xor = 0;
        for (int num : nums) xor ^= num;
        return xor;
    }

    public static void main(String[] args) {
        System.out.println(singleNumber(new int[]{2,2,1}));       // 1
        System.out.println(singleNumber(new int[]{4,1,2,1,2}));   // 4
    }
}
