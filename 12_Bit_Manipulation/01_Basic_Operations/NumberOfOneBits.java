// Problem: Number of 1 Bits (LeetCode 191)
// Link: https://leetcode.com/problems/number-of-1-bits/
// Idea: Brian Kernighan's — n & (n-1) clears the lowest set bit; count until
// n==0. O(number of 1 bits).

public class NumberOfOneBits {

    public static int hammingWeight(int n) {
        int count = 0;
        while (n != 0) {
            n &= (n - 1);
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(hammingWeight(11));   // 3 (1011)
        System.out.println(hammingWeight(128));  // 1
        System.out.println(hammingWeight(-1));   // 32
    }
}
