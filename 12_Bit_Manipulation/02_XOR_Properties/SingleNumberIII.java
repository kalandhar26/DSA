// Problem: Single Number III (LeetCode 260)
// Link: https://leetcode.com/problems/single-number-iii/
// Idea: XOR all -> xor of the two singles. Its lowest set bit separates
// them into two groups; XOR each group to find each single. O(n).

public class SingleNumberIII {

    public static int[] singleNumber(int[] nums) {
        int xor = 0;
        for (int x : nums) xor ^= x;
        // isolate lowest set bit of xor
        int bit = xor & (-xor);
        int a = 0, b = 0;
        for (int x : nums) {
            if ((x & bit) == 0) a ^= x;
            else b ^= x;
        }
        return new int[]{a, b};
    }

    public static void main(String[] args) {
        System.out.println(java.util.Arrays.toString(singleNumber(new int[]{1,2,1,3,2,5}))); // [3,5] or [5,3]
    }
}
