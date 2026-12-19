// Problem: Number Complement (LeetCode 476)
// Link: https://leetcode.com/problems/number-complement/
// Idea: Complement flips all bits EXCEPT leading zeros. Find mask of same
// bit-length, XOR with it. O(32).

public class NumberComplement {

    public static int findComplement(int num) {
        int mask = 0;
        while (mask < num) mask = (mask << 1) | 1;
        return num ^ mask;
    }

    public static void main(String[] args) {
        System.out.println(findComplement(5));   // 2 (101 -> 010)
        System.out.println(findComplement(1));   // 0
    }
}
