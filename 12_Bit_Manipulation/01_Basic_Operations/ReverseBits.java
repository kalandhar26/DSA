// Problem: Reverse Bits (LeetCode 190)
// Link: https://leetcode.com/problems/reverse-bits/
// Idea: Swap bit i with bit 31-i for i<16; or shift-and-mask loop 32 times.
// O(1).

public class ReverseBits {

    public static int reverseBits(int n) {
        int result = 0;
        for (int i = 0; i < 32; i++) {
            result <<= 1;
            result |= (n & 1);
            n >>>= 1;
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(reverseBits(0b00000010100101000001111010011100));
        // 964176192
        System.out.println(reverseBits(1)); // 2147483648
    }
}
