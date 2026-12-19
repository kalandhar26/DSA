// Problem: Bitwise AND of Numbers Range (LeetCode 201)
// Link: https://leetcode.com/problems/bitwise-and-of-numbers-range/
// Idea: AND of range keeps only bits common to ALL numbers — i.e., bits
// where left and right share the same prefix. Shift both right until equal,
// count shifts; answer = left << shifts. O(32).

public class BitwiseANDOfNumbersRange {

    public static int rangeBitwiseAnd(int left, int right) {
        int shift = 0;
        while (left != right) {
            left >>= 1;
            right >>= 1;
            shift++;
        }
        return left << shift;
    }

    public static void main(String[] args) {
        System.out.println(rangeBitwiseAnd(5, 7));   // 4
        System.out.println(rangeBitwiseAnd(0, 2147483647)); // 0
        System.out.println(rangeBitwiseAnd(1, 2));   // 0
    }
}
