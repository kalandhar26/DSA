// Problem: Single Number II (LeetCode 137)
// Link: https://leetcode.com/problems/single-number-ii/
// Idea: Every number appears 3 times except one. Track bits that appear
// "once" and "twice": once = (once ^ x) & ~twice; twice = (twice ^ x) & ~once.
// Bits set in `once` belong to the single number. O(n).

public class SingleNumberII {

    public static int singleNumber(int[] nums) {
        int once = 0, twice = 0;
        for (int x : nums) {
            once = (once ^ x) & ~twice;
            twice = (twice ^ x) & ~once;
        }
        return once;
    }

    public static void main(String[] args) {
        System.out.println(singleNumber(new int[]{2,2,3,2}));       // 3
        System.out.println(singleNumber(new int[]{0,1,0,1,0,1,99})); // 99
    }
}
